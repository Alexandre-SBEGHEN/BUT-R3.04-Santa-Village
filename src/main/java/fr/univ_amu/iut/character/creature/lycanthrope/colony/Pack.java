package fr.univ_amu.iut.character.creature.lycanthrope.colony;

import fr.univ_amu.iut.character.Sex;
import fr.univ_amu.iut.character.creature.lycanthrope.Lycanthrope;
import fr.univ_amu.iut.building.occupiable.OccupiableBuilding;
import fr.univ_amu.iut.character.creature.lycanthrope.AgeCategory;

import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.BooleanSupplier;

/**
 * Meute de lycanthropes.
 * <p>
 * La meute agrège les lycanthropes : ils lui survivent quand ils la quittent.
 * Elle compose le couple α, qui est le seul à se reproduire.
 * <p>
 * Une meute occupe un seul endroit, un {@code OccupiableBuilding}.
 * Un solitaire n'appartient à aucune meute : il n'est pas dans l'ensemble
 * des lycanthropes de la meute et son rang est vide.
 *
 * @see Lycanthrope
 * @see AlphaCouple
 * @see DominanceRank
 *
 * @author Manal BARTAL
 */

public class Pack {

    /**
     * Facteur de domination en dessous duquel un lycanthrope perd un rang.
     */
    private static final int DOMINANCE_THRESHOLD = 5;

    /**
     * Un adulte est oméga si sa force est inférieure à cette part de la moyenne de la meute.
     */
    private static final double OMEGA_RATIO = 0.5;

    /**
     * Probabilité qu'une saison des amours ait lieu lors d'un appel à {@code launchReproduction}.
     */
    private static final double LOVE_SEASON_PROBABILITY = 0.25;

    private final OccupiableBuilding<?> place;
    private final Set<Lycanthrope> lycanthropes = new LinkedHashSet<>();
    private final BooleanSupplier loveSeason;
    private AlphaCouple couple;

    /**
     * Crée une meute qui occupe un endroit. La saison des amours est tirée au hasard.
     *
     * @param place Endroit de la meute.
     * @throws NullPointerException Si {@code place} est {@code null}
     */
    public Pack(OccupiableBuilding<?> place){
        this(place, () -> ThreadLocalRandom.current().nextDouble() < LOVE_SEASON_PROBABILITY);
    }

    /**
     * Crée une meute dont la saison des amours est décidée par une source donnée.
     * Sert aux tests, pour rendre la saison prévisible.
     *
     * @param place Endroit de la meute.
     * @param loveSeason Dit si c'est la saison des amours.
     * @throws NullPointerException Si {@code place} ou {@code loveSeason} est {@code null}.
     */

    Pack(OccupiableBuilding<?> place, BooleanSupplier loveSeason) {
        this.place = Objects.requireNonNull(place, "L'endroit est obligatoire.");
        this.loveSeason = Objects.requireNonNull(loveSeason, "La saison des amours est obligatoire.");
    }

    /**
     * Donne les lycanthropes de la meute.
     *
     * @return Une copie immutable : la modifier ne modifie pas la meute.
     */
    public Set<Lycanthrope> getLycanthropes(){
        return Set.copyOf(lycanthropes);
    }

    /**
     * Ajoute un lycanthrope à la meute.
     * S'il était dans une autre meute, il la quitte.
     * Sans effet s'il est déjà dans celle-ci.
     *
     * @param lycanthrope Lycanthrope à ajouter.
     * @throws NullPointerException Si {@code lycanthrope} est {@code null}.
     */
    public void add(Lycanthrope lycanthrope) {
        Objects.requireNonNull(lycanthrope, "Le lycanthrope est obligatoire.");
        Pack previous = lycanthrope.getPack();
        if (previous != null && previous != this) {
            previous.remove(lycanthrope);
        }
        lycanthropes.add(lycanthrope);
        lycanthrope.setPack(this);
    }

    /**
     * Retire un lycanthrope de la meute. Il devient solitaire : sa meute et
     * son rang sont vides. S'il faisait partie du couple α, le couple est dissous
     * et son partenaire, qui reste dans la meute, passe au rang β.
     * Sans effet s'il n'est pas dans cette meute.
     *
     * @param lycanthrope Lycanthrope à retirer.
     * @throws NullPointerException Si {@code lycanthrope} est {@code null}.
     */
    public void remove(Lycanthrope lycanthrope) {
        Objects.requireNonNull(lycanthrope, "Le lycanthrope est obligatoire.");
        if (!lycanthropes.remove(lycanthrope)) {
            return;
        }
        lycanthrope.setPack(null);
        lycanthrope.setDominanceRank(null);
        if (couple != null
                && (couple.getMale() == lycanthrope || couple.getFemale() == lycanthrope)) {
            Lycanthrope partner = couple.getMale() == lycanthrope
                    ? couple.getFemale() : couple.getMale();
            couple = null;
            partner.setDominanceRank(DominanceRank.BETA);
        }
    }

    /**
     * Affiche la meute : son effectif, son couple alpha et les rangs de ses membres.
     */
    public void showCharacteristics() {
        System.out.println("=== Meute ===");
        System.out.println("Nombre de lycanthropes : " + lycanthropes.size());
        if (couple == null) {
            System.out.println("Couple alpha : aucun");
        } else {
            System.out.println("Couple alpha : " + couple.getMale().getName()
                    + " et " + couple.getFemale().getName());
        }
        for (Lycanthrope lycanthrope : lycanthropes) {
            DominanceRank rank = lycanthrope.getDominanceRank();
            System.out.println("- " + lycanthrope.getName() + " : "
                    + (rank == null ? "sans rang" : rank.getName()));
        }
    }

    /**
     * Affiche les caractéristiques de chaque lycanthrope de la meute.
     */
    public void showLycanthropes() {
        for (Lycanthrope lycanthrope : lycanthropes) {
            lycanthrope.showCharacteristics();
            System.out.println();
        }
    }

    /**
     * Crée une hiérarchie à partir d'un ensemble de lycanthropes (par exemple
     * des solitaires qui fondent une meute). Ils sont ajoutés à la meute, les
     * adultes et les vieux reçoivent le rang β, les jeunes le rang γ, le couple α
     * est constitué du mâle adulte et de la femelle adulte les plus forts,
     * puis les ω sont désignés.
     *
     * @param lycanthropes Lycanthropes qui forment la hiérarchie.
     * @throws NullPointerException Si l'ensemble ou un de ses éléments est {@code null}.
     * @throws IllegalArgumentException Si l'ensemble ne contient pas à la fois
     *         un mâle adulte et une femelle adulte.
     */
    public void establishHierarchy(Set<Lycanthrope> lycanthropes) {
        Objects.requireNonNull(lycanthropes, "L'ensemble est obligatoire.");
        for (Lycanthrope lycanthrope : lycanthropes) {
            Objects.requireNonNull(lycanthrope, "Le lycanthrope est obligatoire.");
        }
        if (!containsAdult(lycanthropes, Sex.MALE) || !containsAdult(lycanthropes, Sex.FEMALE)) {
            throw new IllegalArgumentException(
                    "Il faut au moins un mâle adulte et une femelle adulte pour former un couple alpha.");
        }
        for (Lycanthrope lycanthrope : lycanthropes) {
            add(lycanthrope);
        }
        for (Lycanthrope lycanthrope : this.lycanthropes) {
            lycanthrope.setDominanceRank(
                    lycanthrope.getAgeCategory() == AgeCategory.YOUNG
                            ? DominanceRank.GAMMA : DominanceRank.BETA);
        }
        formCouple(strongest(Sex.MALE, null));
        declareOmegas();
    }

    /**
     * Constitue le couple α à partir d'un mâle α et déchoit l'ancien couple.
     * La femelle a est la femelle adulte la plus forte quand il n'y avait pas
     * de couple, sinon la femelle adulte de plus haut niveau. La femelle déchue
     * prend le rang de son ancien mâle.
     *
     * @param male Le mâle α, adulte et membre de la meute.
     * @throws NullPointerException Si {@code male} est {@code null}.
     * @throws IllegalArgumentException Si {@code male} n'est pas un mâle adulte de la meute.
     * @throws IllegalStateException Si la meute n'a aucune femelle adulte.
     */
    public void formCouple(Lycanthrope male) {
        Objects.requireNonNull(male, "Le mâle est obligatoire.");
        if (!lycanthropes.contains(male)
                || male.getSex() != Sex.MALE
                || male.getAgeCategory() != AgeCategory.ADULT) {
            throw new IllegalArgumentException("Le mâle alpha doit être un mâle adulte de la meute.");
        }
        Lycanthrope female = strongest(Sex.FEMALE, couple);
        if (female == null) {
            throw new IllegalStateException("Aucune femelle adulte dans la meute.");
        }

        AlphaCouple previous = couple;
        DominanceRank maleFormerRank = male.getDominanceRank();
        if (maleFormerRank == null || maleFormerRank == DominanceRank.ALPHA) {
            maleFormerRank = DominanceRank.BETA;
        }
        couple = new AlphaCouple(male, female);

        if (previous != null) {
            DominanceRank femaleNewRank = DominanceRank.BETA;
            if (previous.getMale() != male) {
                previous.getMale().setDominanceRank(maleFormerRank);
                femaleNewRank = maleFormerRank;
            }
            if (previous.getFemale() != female) {
                previous.getFemale().setDominanceRank(femaleNewRank);
            }
        }
        male.setDominanceRank(DominanceRank.ALPHA);
        female.setDominanceRank(DominanceRank.ALPHA);
    }

    /**
     * Lance la reproduction : décide si c'est la saison des amours, et si oui
     * demande au couple a de se reproduire puis ajoute les jeunes à la meute.
     * Les jeunes sont de rang γ, ou beta s'il n'y a pas encore de beta.
     * Sans effet hors saison ou sans couple.
     */
    public void launchReproduction() {
        if (couple == null || !loveSeason.getAsBoolean()) {
            return;
        }
        DominanceRank litterRank = hasRank(DominanceRank.BETA)
                ? DominanceRank.GAMMA : DominanceRank.BETA;
        for (Lycanthrope young : couple.reproduce()) {
            young.setDominanceRank(litterRank);
            add(young);
        }
    }

    /**
     * Fait perdre un rang aux lycanthropes dont le facteur de domination est
     * sous le seuil, sauf les α, les ω et le dernier de leur sexe à porter leur rang.
     */
    public void decreaseRanks() {
        for (Lycanthrope lycanthrope : Set.copyOf(lycanthropes)) {
            DominanceRank rank = lycanthrope.getDominanceRank();
            if (rank == null
                    || rank == DominanceRank.ALPHA
                    || rank == DominanceRank.OMEGA
                    || lycanthrope.getDominanceFactor() >= DOMINANCE_THRESHOLD
                    || isLastOfSexWithRank(lycanthrope)) {
                continue;
            }
            lycanthrope.setDominanceRank(DominanceRank.values()[rank.ordinal() + 1]);
        }
    }
    /**
     * Désigne les ω : les adultes (hors couple α) dont la force est inférieure
     * à une part de la force moyenne de la meute. Ils portent le rang {@code OMEGA}.
     * Les autres rangs ne sont pas modifiés.
     */
    public void declareOmegas() {
        if (lycanthropes.isEmpty()) {
            return;
        }
        double average = lycanthropes.stream()
                .mapToInt(Lycanthrope::getForce)
                .average()
                .orElse(0);
        for (Lycanthrope lycanthrope : lycanthropes) {
            if (lycanthrope.getAgeCategory() == AgeCategory.ADULT
                    && lycanthrope.getDominanceRank() != DominanceRank.ALPHA
                    && lycanthrope.getForce() < OMEGA_RATIO * average) {
                lycanthrope.setDominanceRank(DominanceRank.OMEGA);
            }
        }
    }

    /**
     * Cherche le mâle ou la femelle adulte le plus fort de la meute.
     * Sans couple donné, on compare la force ; avec un couple, on compare le niveau.
     *
     * @param sex Le sexe recherché.
     * @param current Le couple actuel, ou {@code null} s'il n'y en a pas.
     * @return Le meilleur candidat, ou {@code null} s'il n'y en a aucun.
     */
    private Lycanthrope strongest(Sex sex, AlphaCouple current) {
        Lycanthrope best = null;
        for (Lycanthrope candidate : lycanthropes) {
            if (candidate.getSex() != sex
                    || candidate.getAgeCategory() != AgeCategory.ADULT) {
                continue;
            }
            if (best == null || score(candidate, current) > score(best, current)) {
                best = candidate;
            }
        }
        return best;
    }

    /**
     * Calcule le score de comparaison d'un lycanthrope.
     *
     * @param lycanthrope Le lycanthrope évalué.
     * @param current Le couple actuel, ou {@code null} s'il n'y en a pas.
     * @return La force sans couple, le niveau avec un couple.
     */
    private double score(Lycanthrope lycanthrope, AlphaCouple current) {
        return current == null ? lycanthrope.getForce() : lycanthrope.level();
    }

    /**
     * Dit si au moins un lycanthrope de la meute porte un rang.
     *
     * @param rank Le rang cherché.
     * @return {@code true} si un membre porte ce rang.
     */
    private boolean hasRank(DominanceRank rank) {
        return lycanthropes.stream().anyMatch(l -> l.getDominanceRank() == rank);
    }

    /**
     * Dit si un ensemble contient un adulte du sexe donné.
     *
     * @param candidates Les lycanthropes examinés.
     * @param sex Le sexe cherché.
     * @return {@code true} si au moins un adulte de ce sexe est présent.
     */
    private static boolean containsAdult(Set<Lycanthrope> candidates, Sex sex) {
        return candidates.stream().anyMatch(l -> l.getSex() == sex
                && l.getAgeCategory() == AgeCategory.ADULT);
    }

    /**
     * Dit si le lycanthrope est le dernier de son sexe à porter son rang.
     *
     * @param lycanthrope Le lycanthrope testé.
     * @return {@code true} s'il est le seul de son sexe à porter ce rang.
     */
    private boolean isLastOfSexWithRank(Lycanthrope lycanthrope) {
        return lycanthropes.stream()
                .filter(l -> l.getSex() == lycanthrope.getSex()
                        && l.getDominanceRank() == lycanthrope.getDominanceRank())
                .count() <= 1;
    }
}
