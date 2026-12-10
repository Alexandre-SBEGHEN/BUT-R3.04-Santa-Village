package fr.univ_amu.iut.character.creature.lycanthrope;

import fr.univ_amu.iut.building.occupiable.OccupiableBuilding;
import fr.univ_amu.iut.character.Sex;
import fr.univ_amu.iut.character.creature.lycanthrope.colony.DominanceRank;
import fr.univ_amu.iut.character.creature.lycanthrope.colony.Pack;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
/**
 * Test de la classe Lycanthrope.
 *
 * @see Lycanthrope
 *
 * @author Kawthar CHAIB EDDOUR.
 */
public class LycanthropeTest {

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

    /**
     * Vérifie les valeurs initiales d'un lycanthrope.
     */
    @Test
    void testConstructor() {
        Lycanthrope lycanthrope =
                new Lycanthrope("Loup", Sex.MALE, 20);

        assertEquals(AgeCategory.YOUNG, lycanthrope.getAgeCategory());
        assertEquals(0, lycanthrope.getForce());
        assertEquals(0, lycanthrope.getDominanceFactor());
        assertNull(lycanthrope.getDominanceRank());
        assertEquals(0, lycanthrope.getImpetuosity());
    }

    /**
     * Vérifie la modification de la catégorie d'âge.
     */
    @Test
    void testSetAgeCategory() {
        Lycanthrope lycanthrope =
                new Lycanthrope("Loup", Sex.MALE, 20);

        lycanthrope.setAgeCategory(AgeCategory.ADULT);

        assertEquals(AgeCategory.ADULT, lycanthrope.getAgeCategory());
    }

    /**
     * Vérifie qu'une catégorie d'âge null est refusée.
     */
    @Test
    void testSetAgeCategoryWithNull() {
        Lycanthrope lycanthrope =
                new Lycanthrope("Loup", Sex.MALE, 20);

        assertThrows(IllegalArgumentException.class,
                () -> lycanthrope.setAgeCategory(null));
    }

    /**
     * Vérifie la modification de la force.
     */
    @Test
    void testSetForce() {
        Lycanthrope lycanthrope =
                new Lycanthrope("Loup", Sex.MALE, 20);

        lycanthrope.setForce(15);

        assertEquals(15, lycanthrope.getForce());
    }

    /**
     * Vérifie qu'une force négative est refusée.
     */
    @Test
    void testSetNegativeForce() {
        Lycanthrope lycanthrope =
                new Lycanthrope("Loup", Sex.MALE, 20);

        assertThrows(IllegalArgumentException.class,
                () -> lycanthrope.setForce(-1));
    }

    /**
     * Vérifie la modification du facteur de dominance.
     */
    @Test
    void testSetDominanceFactor() {
        Lycanthrope lycanthrope =
                new Lycanthrope("Loup", Sex.MALE, 20);

        lycanthrope.setDominanceFactor(5);

        assertEquals(5, lycanthrope.getDominanceFactor());

        lycanthrope.setDominanceFactor(-2);

        assertEquals(-2, lycanthrope.getDominanceFactor());
    }

    /**
     * Vérifie la modification du rang de dominance.
     */
    @Test
    void testSetDominanceRank() {
        Lycanthrope lycanthrope =
                new Lycanthrope("Loup", Sex.MALE, 20);

        lycanthrope.setDominanceRank(DominanceRank.BETA);

        assertEquals(DominanceRank.BETA,
                lycanthrope.getDominanceRank());
    }

    /**
     * Vérifie qu'un rang null est accepté pour un solitaire.
     */
    @Test
    void testSetDominanceRankToNull() {
        Lycanthrope lycanthrope =
                new Lycanthrope("Loup", Sex.MALE, 20);

        lycanthrope.setDominanceRank(null);

        assertNull(lycanthrope.getDominanceRank());
    }

    /**
     * Vérifie la modification du facteur d'impétuosité.
     */
    @Test
    void testSetImpetuosity() {
        Lycanthrope lycanthrope =
                new Lycanthrope("Loup", Sex.MALE, 20);

        lycanthrope.setImpetuosity(5);

        assertEquals(5, lycanthrope.getImpetuosity());
    }

    /**
     * Vérifie qu'une impétuosité négative est refusée.
     */
    @Test
    void testSetNegativeImpetuosity() {
        Lycanthrope lycanthrope =
                new Lycanthrope("Loup", Sex.MALE, 20);

        assertThrows(IllegalArgumentException.class,
                () -> lycanthrope.setImpetuosity(-1));
    }

    /**
     * Vérifie le calcul du niveau d'un jeune lycanthrope.
     */
    @Test
    void testLevelForYoungLycanthrope() {
        Lycanthrope lycanthrope =
                new Lycanthrope("Loup", Sex.MALE, 20);

        lycanthrope.setForce(10);
        lycanthrope.setDominanceFactor(2);

        assertEquals(12.0, lycanthrope.level());
    }

    /**
     * Vérifie le bonus d'âge d'un lycanthrope adulte.
     */
    @Test
    void testLevelForAdultLycanthrope() {
        Lycanthrope lycanthrope =
                new Lycanthrope("Loup", Sex.MALE, 20);

        lycanthrope.setAgeCategory(AgeCategory.ADULT);
        lycanthrope.setForce(10);
        lycanthrope.setDominanceFactor(2);

        assertEquals(22.0, lycanthrope.level());
    }

    /**
     * Vérifie le bonus d'âge d'un vieux lycanthrope.
     */
    @Test
    void testLevelForOldLycanthrope() {
        Lycanthrope lycanthrope =
                new Lycanthrope("Loup", Sex.MALE, 20);

        lycanthrope.setAgeCategory(AgeCategory.OLD);
        lycanthrope.setForce(10);
        lycanthrope.setDominanceFactor(2);

        assertEquals(17.0, lycanthrope.level());
    }

    /**
     * Vérifie que le rang augmente le niveau.
     */
    @Test
    void testLevelWithDominanceRank() {
        Lycanthrope alpha =
                new Lycanthrope("Alpha", Sex.MALE, 20);

        Lycanthrope omega =
                new Lycanthrope("Omega", Sex.MALE, 20);

        alpha.setDominanceRank(DominanceRank.ALPHA);
        omega.setDominanceRank(DominanceRank.OMEGA);

        assertTrue(alpha.level() > omega.level());
    }

    /**
     * Vérifie qu'un lycanthrope adulte peut avoir un niveau
     * supérieur à celui d'un jeune ayant la même force.
     */
    @Test
    void testLevelComparisonBetweenLycanthropes() {
        Lycanthrope adult =
                new Lycanthrope("Adulte", Sex.MALE, 20);

        Lycanthrope young =
                new Lycanthrope("Jeune", Sex.MALE, 10);

        adult.setAgeCategory(AgeCategory.ADULT);
        adult.setForce(10);

        young.setAgeCategory(AgeCategory.YOUNG);
        young.setForce(10);

        assertTrue(adult.level() > young.level());
    }
    /**
     * Vérifie que quitter la meute retire le lycanthrope et efface son rang.
     */
    @Test
    void leavePackRemovesFromPackAndClearsRank() {
        Pack pack = new Pack(new TestBuilding());
        Lycanthrope wolf = new Lycanthrope("L", Sex.MALE, 5);
        wolf.setDominanceRank(DominanceRank.BETA);
        pack.add(wolf);

        wolf.leavePack();

        assertNull(wolf.getPack());
        assertNull(wolf.getDominanceRank());
        assertTrue(pack.getLycanthropes().isEmpty());
    }

    /**
     * Vérifie que quitter la meute sans en avoir est sans effet.
     */
    @Test
    void leavePackWithoutPackDoesNothing() {
        Lycanthrope wolf = new Lycanthrope("L", Sex.MALE, 5);
        wolf.leavePack();
        assertNull(wolf.getPack());
    }
}
