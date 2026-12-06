package fr.univ_amu.iut.character.creature.lycanthrope.colony;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test de la classe DominanceRank.
 *
 * @see DominanceRank
 *
 * @author Alexandre SBEGHEN
 */
class DominanceRankTest {

    /**
     * Vérifie que l'ordre des constantes est l'ordre de domination.
     * {@code ALPHA} précède {@code BETA} et {@code OMEGA} est le dernier.
     */
    @Test
    void constantsFollowDominationOrder() {
        assertEquals(0, DominanceRank.ALPHA.ordinal());
        assertEquals(DominanceRank.values().length - 1, DominanceRank.OMEGA.ordinal());
    }
}
