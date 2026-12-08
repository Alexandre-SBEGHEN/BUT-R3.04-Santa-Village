package fr.univ_amu.iut.character.creature.lycanthrope;

import fr.univ_amu.iut.character.creature.lycanthrope.AgeCategory;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test de la classe AgeCategory.
 *
 * @see AgeCategory
 *
 * @author Kawthar CHAIB EDDOUR.
 */
public class AgeCategoryTest {
    /**
     * Permet de vérifier le nom affiché de chaque catégorie.
     */
    @Test
    void getNameShouldReturnFrenshName() {
        assertEquals("jeune", AgeCategory.YOUNG.getName());
        assertEquals("adulte", AgeCategory.ADULT.getName());
        assertEquals("vieux", AgeCategory.OLD.getName());
    }
}
