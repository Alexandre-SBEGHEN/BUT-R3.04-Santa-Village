package fr.univ_amu.iut.character.creature.lycanthrope.colony;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Teste de la classe HowlType.
 *
 * @see HowlType
 *
 * @author Kawthar CHAIB EDDOUR.
 */
public class HowlTypeTest {
    /**
     * Vérifie le nom affichable de chaque hurlement en français.
     */
    @Test
    void testGetName() {
        assertEquals("Appartenance", HowlType.MEMBERSHIP.getName());
        assertEquals("Domination", HowlType.DOMINATION.getName());
        assertEquals("Soumission", HowlType.SUBMISSION.getName());
        assertEquals("Agression", HowlType.AGGRESSION.getName());
    }
}
