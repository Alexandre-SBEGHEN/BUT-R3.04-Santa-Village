package fr.univ_amu.iut.character.creature.lycanthrope.colony;

import fr.univ_amu.iut.character.Sex;
import fr.univ_amu.iut.character.creature.lycanthrope.AgeCategory;
import fr.univ_amu.iut.character.creature.lycanthrope.Lycanthrope;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test de la classe AlphaCouple.
 *
 * @see AlphaCouple
 *
 * @author Kawthar CHAIB EDDOUR
 */
public class AlphaCoupleTest {
    /**
     * Vérifie qu'un couple valide conserve son mâle et sa femelle.
     */
    @Test
    void testValidConstructor() {
        Lycanthrope male = new Lycanthrope("Loup1", Sex.MALE, 5);
        Lycanthrope female = new Lycanthrope("Loup2", Sex.FEMALE, 4);

        male.setAgeCategory(AgeCategory.ADULT);
        female.setAgeCategory(AgeCategory.ADULT);

        AlphaCouple couple = new AlphaCouple(male, female);

        assertEquals(male, couple.getMale());
        assertEquals(female, couple.getFemale());
    }

    /**
     * Vérifie qu'un membre null est refusé.
     */
    @Test
    void testNullMember() {
        Lycanthrope female = new Lycanthrope("Loup2", Sex.FEMALE, 4);
        female.setAgeCategory(AgeCategory.ADULT);

        assertThrows(IllegalArgumentException.class,
                () -> new AlphaCouple(null, female));

        Lycanthrope male = new Lycanthrope("Loup1", Sex.MALE, 5);
        male.setAgeCategory(AgeCategory.ADULT);

        assertThrows(IllegalArgumentException.class,
                () -> new AlphaCouple(male, null));
    }

    /**
     * Vérifie que le mauvais sexe est refusé.
     */
    @Test
    void testInvalidSex() {
        Lycanthrope male = new Lycanthrope("Loup1", Sex.FEMALE, 5);
        Lycanthrope female = new Lycanthrope("Loup2", Sex.MALE, 4);

        male.setAgeCategory(AgeCategory.ADULT);
        female.setAgeCategory(AgeCategory.ADULT);

        assertThrows(IllegalArgumentException.class,
                () -> new AlphaCouple(male, female));
    }

    /**
     * Vérifie que les membres doivent être adultes.
     */
    @Test
    void testNonAdultMembers() {
        Lycanthrope male = new Lycanthrope("Loup1", Sex.MALE, 5);
        Lycanthrope female = new Lycanthrope("Loup2", Sex.FEMALE, 4);

        male.setAgeCategory(AgeCategory.YOUNG);
        female.setAgeCategory(AgeCategory.ADULT);

        assertThrows(IllegalArgumentException.class,
                () -> new AlphaCouple(male, female));

        male.setAgeCategory(AgeCategory.ADULT);
        female.setAgeCategory(AgeCategory.OLD);

        assertThrows(IllegalArgumentException.class,
                () -> new AlphaCouple(male, female));
    }

    /**
     * Vérifie que la reproduction crée entre 1 et 7 jeunes.
     */
    @Test
    void testReproduceSize() {
        Lycanthrope male = new Lycanthrope("Loup1", Sex.MALE, 5);
        Lycanthrope female = new Lycanthrope("Loup2", Sex.FEMALE, 4);

        male.setAgeCategory(AgeCategory.ADULT);
        female.setAgeCategory(AgeCategory.ADULT);

        AlphaCouple couple = new AlphaCouple(male, female);

        Set<Lycanthrope> young = couple.reproduce();

        assertTrue(young.size() >= 1);
        assertTrue(young.size() <= 7);
    }

    /**
     * Vérifie que tous les petits sont jeunes et ont un sexe valide.
     */
    @Test
    void testReproduceYoungCharacteristics() {
        Lycanthrope male = new Lycanthrope("Loup1", Sex.MALE, 5);
        Lycanthrope female = new Lycanthrope("Loup2", Sex.FEMALE, 4);

        male.setAgeCategory(AgeCategory.ADULT);
        female.setAgeCategory(AgeCategory.ADULT);

        AlphaCouple couple = new AlphaCouple(male, female);

        Set<Lycanthrope> young = couple.reproduce();

        for (Lycanthrope baby : young) {
            assertEquals(AgeCategory.YOUNG, baby.getAgeCategory());

            assertTrue(
                    baby.getSex() == Sex.MALE
                            || baby.getSex() == Sex.FEMALE
            );
        }
    }
}
