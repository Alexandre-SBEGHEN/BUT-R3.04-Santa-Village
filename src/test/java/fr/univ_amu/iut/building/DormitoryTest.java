package fr.univ_amu.iut.building;

import fr.univ_amu.iut.character.Sex;
import fr.univ_amu.iut.character.humanoid.Humanoid;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test de la classe Dormitory.
 *
 * @see Dormitory
 *
 * @author Manal Bartal
 */
public class DormitoryTest {
    /**
     * Classe concrète de test humanoïde.
     */
    public static class ConcreteHumanoid extends Humanoid {
        /**
         * Constructeur d'un humanoïde pour les test.
         *
         * @param name Nom du personnage.
         * @param sex Sexe Du personnage.
         * @param age Âge du personnage.
         */
        public ConcreteHumanoid(String name, Sex sex, int age){
            super(name, sex, age);
        }
    }

    /**
     * Vérifie qu'un humanoïde accepté devient occupant
     * et se repose.
     */
    @Test
    void welcomeAcceptedHumanoid(){
        Dormitory<Sex> dormitory = new Dormitory<>(100,2, Sex.FEMALE);
        Humanoid character = new ConcreteHumanoid("Aria", Sex.FEMALE, 20);

        dormitory.welcome(character);

        assertTrue(dormitory.getOccupants().contains(character));
        assertTrue(character.isResting());
    }

    /**
     * Vérifie qu'un humanoïde d'un sexe différent est refusé.
     */
    @Test
    void welcomeWrongSex(){
        Dormitory<Sex> dormitory = new Dormitory<>(100, 2, Sex.FEMALE);
        Humanoid character = new ConcreteHumanoid("Léo", Sex.MALE, 20);

        assertThrows(IllegalArgumentException.class, () -> dormitory.welcome(character));
        assertTrue(dormitory.getOccupants().isEmpty());
    }
    /**
     * Vérifie qu'un humanoïde ne peut pas entrer dans un dortoir plein.
     */
    @Test
    void welcomeFullDormitory(){
        Dormitory<Sex> dormitory = new Dormitory<>(100, 1, Sex.FEMALE);
        Humanoid first = new ConcreteHumanoid("Premier", Sex.FEMALE, 20);
        Humanoid second = new ConcreteHumanoid("Deuxième", Sex.FEMALE, 20);

        dormitory.welcome(first);

        assertThrows(IllegalStateException.class, () -> dormitory.welcome(second));
        assertEquals(1, dormitory.numberOfOccupants());
        assertTrue(dormitory.getOccupants().contains(first));
        assertFalse(dormitory.getOccupants().contains(second));
    }

    /**
     * Vérifie qu'un humanoïde null est réfusé.
     */
    @Test
    void welcomeNullHumanoid(){
        Dormitory<Sex> dormitory = new Dormitory<>(100, 2, Sex.FEMALE);

        assertThrows(NullPointerException.class, () -> dormitory.welcome(null));
    }
    /**
     * Vérifie qu'un dortoir de capacité zéro ne peut accueillir personne.
     */
    @Test
    void welcomeZeroCapacity() {
        Dormitory<Sex> dormitory = new Dormitory<>(100, 0, Sex.FEMALE);
        Humanoid character = new ConcreteHumanoid("Test", Sex.FEMALE, 20);

        assertThrows(IllegalStateException.class,
                () -> dormitory.welcome(character));

        assertTrue(dormitory.getOccupants().isEmpty());
    }

    /**
     * Vérifie qu'un dortoir ne peut pas être créé sans sexe accepté.
     */
    @Test
    void createWithNullSex() {
        assertThrows(NullPointerException.class,
                () -> new Dormitory<>(100, 2, null));
    }

}
