package fr.univ_amu.iut.character.creature.lycanthrope.colony;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import fr.univ_amu.iut.building.occupiable.OccupiableBuilding;
import fr.univ_amu.iut.character.Sex;
import fr.univ_amu.iut.character.creature.lycanthrope.AgeCategory;
import fr.univ_amu.iut.character.creature.lycanthrope.Lycanthrope;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

/**
 * Tests des invariants de {@link Pack}.
 * <p>
 * Les tests supposent {@code DOMINANCE_THRESHOLD = 5} et {@code OMEGA_RATIO = 0.5}.
 *
 * @see Pack
 *
 * @author Manal BARTAL
 */
class PackTest {

    /**
     * Bâtiment concret de test : {@code OccupiableBuilding} est abstraite.
     */
    private static final class TestBuilding extends OccupiableBuilding<Lycanthrope> {
        TestBuilding() {
            super(true, 100.0, 10);
        }

        @Override
        public void welcome(Lycanthrope character) {
            // rien à faire dans les tests
        }
    }

    private static Pack pack(boolean loveSeason) {
        return new Pack(new TestBuilding(), () -> loveSeason);
    }

    private static Lycanthrope lycanthrope(Sex sex, AgeCategory category, int force) {
        Lycanthrope lycanthrope = new Lycanthrope("L", sex, 5);
        lycanthrope.setAgeCategory(category);
        lycanthrope.setForce(force);
        return lycanthrope;
    }

    private static Lycanthrope adult(Sex sex, int force) {
        return lycanthrope(sex, AgeCategory.ADULT, force);
    }

    private static Lycanthrope ranked(Sex sex, int factor, DominanceRank rank) {
        Lycanthrope lycanthrope = adult(sex, 10);
        lycanthrope.setDominanceFactor(factor);
        lycanthrope.setDominanceRank(rank);
        return lycanthrope;
    }

    private static Pack packWithCouple(boolean loveSeason, Lycanthrope male, Lycanthrope female) {
        Pack pack = pack(loveSeason);
        pack.add(male);
        pack.add(female);
        pack.formCouple(male);
        return pack;
    }

    // ===== Membres =====

    /**
     * Vérifie que l'ajout et le retrait synchronisent la meute du lycanthrope
     * et la collection, et que le retrait vide la meute et le rang.
     */
    @Test
    void addAndRemoveSynchronize() {
        Pack pack = pack(false);
        Lycanthrope wolf = ranked(Sex.MALE, 0, DominanceRank.BETA);
        pack.add(wolf);
        assertSame(pack, wolf.getPack());
        assertTrue(pack.getLycanthropes().contains(wolf));

        pack.remove(wolf);
        assertTrue(pack.getLycanthropes().isEmpty());
        assertNull(wolf.getPack());
        assertNull(wolf.getDominanceRank());
    }

    /**
     * Vérifie qu'ajouter deux fois le même lycanthrope est sans effet.
     */
    @Test
    void addTwiceHasNoEffect() {
        Pack pack = pack(false);
        Lycanthrope wolf = adult(Sex.MALE, 10);
        pack.add(wolf);
        pack.add(wolf);
        assertEquals(1, pack.getLycanthropes().size());
    }

    /**
     * Vérifie que {@code null} est refusé.
     */
    @Test
    void nullIsRejected() {
        Pack pack = pack(false);
        assertThrows(NullPointerException.class, () -> pack.add(null));
        assertThrows(NullPointerException.class, () -> pack.remove(null));
    }

    /**
     * Vérifie que {@code getLycanthropes()} renvoie une copie immutable.
     */
    @Test
    void getLycanthropesIsImmutableCopy() {
        Pack pack = pack(false);
        pack.add(adult(Sex.MALE, 10));
        Set<Lycanthrope> copy = pack.getLycanthropes();
        Lycanthrope other = adult(Sex.FEMALE, 5);
        assertThrows(UnsupportedOperationException.class, () -> copy.add(other));
        pack.add(other);
        assertEquals(1, copy.size());
        assertEquals(2, pack.getLycanthropes().size());
    }

    // ===== Hiérarchie =====

    /**
     * Vérifie qu'un ensemble sans mâle adulte ou sans femelle adulte est refusé.
     */
    @Test
    void establishHierarchyRejectsMissingAdultSex() {
        Pack pack = pack(false);
        Set<Lycanthrope> noMale = Set.of(adult(Sex.FEMALE, 10),
                lycanthrope(Sex.MALE, AgeCategory.YOUNG, 3));
        Set<Lycanthrope> noFemale = Set.of(adult(Sex.MALE, 10),
                lycanthrope(Sex.FEMALE, AgeCategory.OLD, 3));
        assertThrows(IllegalArgumentException.class, () -> pack.establishHierarchy(noMale));
        assertThrows(IllegalArgumentException.class, () -> pack.establishHierarchy(noFemale));
        assertTrue(pack.getLycanthropes().isEmpty());
    }

    /**
     * Vérifie les rangs initiaux et le couple α formé avec les adultes les plus forts.
     */
    @Test
    void establishHierarchyAssignsRanksAndCouple() {
        Pack pack = pack(false);
        Lycanthrope strongMale = adult(Sex.MALE, 20);
        Lycanthrope weakMale = adult(Sex.MALE, 10);
        Lycanthrope strongFemale = adult(Sex.FEMALE, 15);
        Lycanthrope weakFemale = adult(Sex.FEMALE, 2);
        Lycanthrope young = lycanthrope(Sex.MALE, AgeCategory.YOUNG, 0);
        Lycanthrope old = lycanthrope(Sex.FEMALE, AgeCategory.OLD, 10);

        pack.establishHierarchy(Set.of(strongMale, weakMale, strongFemale, weakFemale, young, old));

        assertEquals(6, pack.getLycanthropes().size());
        assertEquals(DominanceRank.ALPHA, strongMale.getDominanceRank());
        assertEquals(DominanceRank.ALPHA, strongFemale.getDominanceRank());
        assertEquals(DominanceRank.BETA, weakMale.getDominanceRank());
        assertEquals(DominanceRank.OMEGA, weakFemale.getDominanceRank());
        assertEquals(DominanceRank.GAMMA, young.getDominanceRank());
        assertEquals(DominanceRank.BETA, old.getDominanceRank());
    }

    // ===== Couple α =====

    /**
     * Vérifie qu'un mâle absent, non adulte ou du mauvais sexe est refusé.
     */
    @Test
    void formCoupleRejectsInvalidMale() {
        Pack pack = pack(false);
        Lycanthrope female = adult(Sex.FEMALE, 10);
        Lycanthrope youngMale = lycanthrope(Sex.MALE, AgeCategory.YOUNG, 10);
        Lycanthrope outsider = adult(Sex.MALE, 10);
        pack.add(female);
        pack.add(youngMale);
        assertThrows(IllegalArgumentException.class, () -> pack.formCouple(outsider));
        assertThrows(IllegalArgumentException.class, () -> pack.formCouple(youngMale));
        assertThrows(IllegalArgumentException.class, () -> pack.formCouple(female));
    }

    /**
     * Vérifie le remplacement du couple : les anciens membres prennent
     * l'ancien rang du nouveau mâle.
     */
    @Test
    void formCoupleReplacesCouple() {
        Lycanthrope oldMale = adult(Sex.MALE, 20);
        Lycanthrope oldFemale = adult(Sex.FEMALE, 10);
        Pack pack = packWithCouple(false, oldMale, oldFemale);
        Lycanthrope newMale = ranked(Sex.MALE, 0, DominanceRank.GAMMA);
        newMale.setForce(25);
        Lycanthrope newFemale = adult(Sex.FEMALE, 100);
        pack.add(newMale);
        pack.add(newFemale);

        pack.formCouple(newMale);

        assertEquals(DominanceRank.ALPHA, newMale.getDominanceRank());
        assertEquals(DominanceRank.ALPHA, newFemale.getDominanceRank());
        assertEquals(DominanceRank.GAMMA, oldMale.getDominanceRank());
        assertEquals(DominanceRank.GAMMA, oldFemale.getDominanceRank());
    }

    /**
     * Vérifie que retirer un membre du couple α dissous le couple
     * et que son partenaire n'est plus α.
     */
    @Test
    void removingCoupleMemberDissolvesCouple() {
        Lycanthrope male = adult(Sex.MALE, 20);
        Lycanthrope female = adult(Sex.FEMALE, 15);
        Pack pack = packWithCouple(true, male, female);

        pack.remove(male);

        assertEquals(DominanceRank.BETA, female.getDominanceRank());
        pack.launchReproduction();
        assertEquals(1, pack.getLycanthropes().size());
    }

    // ===== Reproduction =====

    /**
     * Vérifie qu'il n'y a aucun jeune sans couple.
     */
    @Test
    void noYoungWithoutCouple() {
        Pack pack = pack(true);
        pack.add(adult(Sex.MALE, 20));
        pack.add(adult(Sex.FEMALE, 15));
        pack.launchReproduction();
        assertEquals(2, pack.getLycanthropes().size());
    }

    /**
     * Vérifie qu'il n'y a aucun jeune hors saison.
     */
    @Test
    void noYoungOutOfSeason() {
        Pack pack = packWithCouple(false, adult(Sex.MALE, 20), adult(Sex.FEMALE, 15));
        pack.launchReproduction();
        assertEquals(2, pack.getLycanthropes().size());
    }

    /**
     * Vérifie qu'en saison, de 1 à 7 jeunes sont ajoutés de rang β
     * s'il n'y a pas encore de β.
     */
    @Test
    void youngAreBetaWhenNoBeta() {
        Lycanthrope male = adult(Sex.MALE, 20);
        Lycanthrope female = adult(Sex.FEMALE, 15);
        Pack pack = packWithCouple(true, male, female);

        pack.launchReproduction();

        Set<Lycanthrope> young = new HashSet<>(pack.getLycanthropes());
        young.removeAll(Set.of(male, female));
        assertTrue(young.size() >= 1 && young.size() <= 7);
        young.forEach(baby -> assertEquals(DominanceRank.BETA, baby.getDominanceRank()));
    }

    /**
     * Vérifie qu'en saison, les jeunes sont de rang γ s'il existe déjà un β.
     */
    @Test
    void youngAreGammaWhenBetaExists() {
        Lycanthrope male = adult(Sex.MALE, 20);
        Lycanthrope female = adult(Sex.FEMALE, 15);
        Lycanthrope beta = ranked(Sex.MALE, 10, DominanceRank.BETA);
        Pack pack = packWithCouple(true, male, female);
        pack.add(beta);

        pack.launchReproduction();

        Set<Lycanthrope> young = new HashSet<>(pack.getLycanthropes());
        young.removeAll(Set.of(male, female, beta));
        assertTrue(young.size() >= 1 && young.size() <= 7);
        young.forEach(baby -> assertEquals(DominanceRank.GAMMA, baby.getDominanceRank()));
    }

    // ===== Évolution des rangs =====

    /**
     * Vérifie qu'un facteur sous le seuil fait perdre un rang,
     * et qu'un facteur au seuil le garde.
     */
    @Test
    void decreaseRanksBelowAndAtThreshold() {
        Pack pack = pack(false);
        Lycanthrope below = ranked(Sex.MALE, 4, DominanceRank.BETA);
        Lycanthrope atThreshold = ranked(Sex.MALE, 5, DominanceRank.BETA);
        pack.add(below);
        pack.add(atThreshold);

        pack.decreaseRanks();

        assertEquals(DominanceRank.GAMMA, below.getDominanceRank());
        assertEquals(DominanceRank.BETA, atThreshold.getDominanceRank());
    }

    /**
     * Vérifie que le dernier membre de son sexe à porter un rang ne descend pas.
     */
    @Test
    void decreaseRanksKeepsLastOfSex() {
        Pack pack = pack(false);
        Lycanthrope lastMale = ranked(Sex.MALE, 0, DominanceRank.BETA);
        Lycanthrope lastFemale = ranked(Sex.FEMALE, 0, DominanceRank.BETA);
        pack.add(lastMale);
        pack.add(lastFemale);

        pack.decreaseRanks();

        assertEquals(DominanceRank.BETA, lastMale.getDominanceRank());
        assertEquals(DominanceRank.BETA, lastFemale.getDominanceRank());
    }

    /**
     * Vérifie que les α et les ω ne perdent pas de rang.
     */
    @Test
    void decreaseRanksProtectsAlphaAndOmega() {
        Pack pack = pack(false);
        Lycanthrope alpha1 = ranked(Sex.MALE, 0, DominanceRank.ALPHA);
        Lycanthrope alpha2 = ranked(Sex.MALE, 0, DominanceRank.ALPHA);
        Lycanthrope omega1 = ranked(Sex.MALE, 0, DominanceRank.OMEGA);
        Lycanthrope omega2 = ranked(Sex.MALE, 0, DominanceRank.OMEGA);
        pack.add(alpha1);
        pack.add(alpha2);
        pack.add(omega1);
        pack.add(omega2);

        pack.decreaseRanks();

        assertEquals(DominanceRank.ALPHA, alpha1.getDominanceRank());
        assertEquals(DominanceRank.ALPHA, alpha2.getDominanceRank());
        assertEquals(DominanceRank.OMEGA, omega1.getDominanceRank());
        assertEquals(DominanceRank.OMEGA, omega2.getDominanceRank());
    }

    /**
     * Vérifie que seuls les adultes dont la force est sous la moitié
     * de la moyenne deviennent ω.
     */
    @Test
    void declareOmegasComparesWithAverage() {
        Pack pack = pack(false);
        Lycanthrope strong1 = adult(Sex.MALE, 20);
        Lycanthrope strong2 = adult(Sex.FEMALE, 20);
        Lycanthrope weak = adult(Sex.MALE, 5);   // moyenne 45/4, moitié ≈ 5,625
        Lycanthrope youngWeak = lycanthrope(Sex.MALE, AgeCategory.YOUNG, 0);
        pack.add(strong1);
        pack.add(strong2);
        pack.add(weak);
        pack.add(youngWeak);

        pack.declareOmegas();

        assertEquals(DominanceRank.OMEGA, weak.getDominanceRank());
        assertNull(strong1.getDominanceRank());
        assertNull(strong2.getDominanceRank());
        assertNull(youngWeak.getDominanceRank());
    }
}