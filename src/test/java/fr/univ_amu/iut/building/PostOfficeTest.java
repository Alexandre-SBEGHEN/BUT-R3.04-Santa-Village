package fr.univ_amu.iut.building;

import fr.univ_amu.iut.character.Sex;
import fr.univ_amu.iut.character.humanoid.Elf;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;
/**
 * Test de la classe PostOffice.
 *
 * @see PostOffice
 *
 * @author Manal BARTAL
 */
public class PostOfficeTest {
    /**
     * Elfe de test qui compte le nombre de fois où il travaille.
     */
    public static class CountingElf extends Elf {
        private int workCount;

        /**
         * Constructeur d'un elfe pour les tests.
         *
         * @param name Nom de l'elfe.
         * @param sex  Sexe de l'elfe.
         * @param age  Âge de l'elfe.
         */
        public CountingElf(String name, Sex sex, int age) {
            super(name, sex, age);
        }

        /**
         * Compte le travail sans modifier l'état de l'elfe.
         */
        @Override
        public void work() {
            workCount++;
        }

        /**
         * Donne le nombre de fois où l'elfe a travaillé.
         *
         * @return Le nombre de fois où l'elfe a travaillé.
         */
        public int getWorkCount() {
            return workCount;
        }
    }
    /**
     * Vérifie qu'un elfe est accueilli, devient occupant
     * et se met à travailler.
     */
    @Test
    void welcomeElf() {
        PostOffice postOffice = new PostOffice(100, 2);
        CountingElf elf = new CountingElf("Pip", Sex.MALE, 30);

        postOffice.welcome(elf);

        assertTrue(postOffice.getOccupants().contains(elf));
        assertEquals(1, postOffice.getOccupants().size());
        assertEquals(1, elf.getWorkCount());
    }
    /**
     * Vérifie qu'un bureau plein refuse un autre elfe :
     * il n'est pas ajouté et ne travaille pas.
     */
    @Test
    void welcomeFullPostOffice() {
        PostOffice postOffice = new PostOffice(100, 1);
        CountingElf first = new CountingElf("Premier", Sex.MALE, 30);
        CountingElf second = new CountingElf("Deuxième", Sex.FEMALE, 28);

        postOffice.welcome(first);

        assertThrows(IllegalStateException.class, () -> postOffice.welcome(second));
        assertEquals(1, postOffice.getOccupants().size());
        assertTrue(postOffice.getOccupants().contains(first));
        assertFalse(postOffice.getOccupants().contains(second));
        assertEquals(0, second.getWorkCount());
        assertEquals(1, first.getWorkCount());
    }
    /**
     * Vérifie qu'un bureau de capacité zéro n'accueille personne.
     */
    @Test
    void welcomeZeroCapacity() {
        PostOffice postOffice = new PostOffice(100, 0);
        CountingElf elf = new CountingElf("Pip", Sex.MALE, 30);

        assertThrows(IllegalStateException.class, () -> postOffice.welcome(elf));

        assertTrue(postOffice.getOccupants().isEmpty());
        assertEquals(0, elf.getWorkCount());
    }

    /**
     * Vérifie qu'un elfe nul est refusé.
     */
    @Test
    void welcomeNullElf() {
        PostOffice postOffice = new PostOffice(100, 2);

        assertThrows(NullPointerException.class, () -> postOffice.welcome(null));
        assertTrue(postOffice.getOccupants().isEmpty());
    }
    /**
     * Vérifie qu'une capacité négative est refusée.
     *
     * @param capacity Capacité négative testée.
     */
    @ParameterizedTest
    @ValueSource(ints = {-1, -5})
    void createWithNegativeCapacity(int capacity) {
        assertThrows(IllegalArgumentException.class, () -> new PostOffice(100, capacity));
    }
    /**
     * Vérifie qu'une superficie qui n'est pas strictement positive
     * est refusée.
     *
     * @param area Superficie invalide testée.
     */
    @ParameterizedTest
    @ValueSource(doubles = {0, -1, Double.NaN})
    void createWithInvalidArea(double area) {
        assertThrows(IllegalArgumentException.class, () -> new PostOffice(area, 2));
    }
    /**
     * Vérifie qu'un bureau de poste valide est fermé, vide,
     * et qu'il garde sa superficie et sa capacité.
     */
    @Test
    void createWithValidValues() {
        PostOffice postOffice = new PostOffice(100, 2);

        assertFalse(postOffice.isOpen());
        assertEquals(100, postOffice.getArea());
        assertEquals(2, postOffice.getCapacity());
        assertTrue(postOffice.getOccupants().isEmpty());
    }

}
