package fr.univ_amu.iut.building;

import fr.univ_amu.iut.character.Sex;
import fr.univ_amu.iut.character.creature.Creature;
import fr.univ_amu.iut.character.FantasticBeing;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests de la classe MagicSchool.
 *
 * @see MagicSchool
 *
 * @author Manal BARTAL
 */
public class MagicSchoolTest {
    /**
     * Classe concrète de test d'une créature qui n'est pas fantastique.
     */
    public static class ConcreteCreature extends Creature{
        /**
         * Constructeur d'une créature pour les tests.
         *
         * @param name Nom de la créature.
         * @param sex Sexe de la créature.
         * @param age Âge de la créature.
         */
        public ConcreteCreature(String name, Sex sex, int age){
            super(name, sex, age);
        }
    }
    /**
     * Classe concrète de test d'une créature fantastique.
     */
    public static class FantasticCreature extends Creature implements FantasticBeing {
        private int fantasticCount;

        /**
         * Constructeur d'une créature fantastique pour les tests.
         *
         * @param name Nom de la créature.
         * @param sex Sexe de la créature.
         * @param age Âge de la créature.
         */
        public FantasticCreature(String name, Sex sex, int age) {
            super(name, sex, age);
        }

        /**
         * Compte le nombre de fois où la créature se comporte en être fantastique.
         */
        @Override
        public void beFantastic() {
            fantasticCount++;
        }

        /**
         * Donne le nombre de fois où la créature s'est comportée en être fantastique.
         *
         * @return Le nombre de comportements fantastiques.
         */
        public int getFantasticCount() {
            return fantasticCount;
        }
    }

    /**
     * Vérifie qu'une créature fantastique est accueillie,
     * devient occupante et se comporte en être fantastique.
     */
    @Test
    void welcomeFantasticCreature() {
        MagicSchool school = new MagicSchool(100, 2);
        FantasticCreature creature = new FantasticCreature("Flocon", Sex.MALE, 5);

        school.welcome(creature);

        assertTrue(school.getOccupants().contains(creature));
        assertEquals(1, creature.getFantasticCount());
    }

    /**
     * Vérifie qu'une créature qui n'est pas fantastique est refusée.
     */
    @Test
    void welcomeNotFantasticCreature() {
        MagicSchool school = new MagicSchool(100, 2);
        Creature creature = new ConcreteCreature("Rudolf", Sex.MALE, 5);

        assertThrows(IllegalArgumentException.class, () -> school.welcome(creature));

        assertTrue(school.getOccupants().isEmpty());
    }

    /**
     * Vérifie qu'une école pleine refuse une créature fantastique supplémentaire.
     */
    @Test
    void welcomeFullSchool() {
        MagicSchool school = new MagicSchool(100, 1);
        FantasticCreature first = new FantasticCreature("Premier", Sex.MALE, 5);
        FantasticCreature second = new FantasticCreature("Deuxième", Sex.FEMALE, 5);

        school.welcome(first);

        assertThrows(IllegalStateException.class, () -> school.welcome(second));
        assertEquals(1, school.getOccupants().size());
        assertFalse(school.getOccupants().contains(second));
        assertEquals(0, second.getFantasticCount());
    }

    /**
     * Vérifie qu'une créature nulle est refusée.
     */
    @Test
    void welcomeNullCreature() {
        MagicSchool school = new MagicSchool(100, 2);

        assertThrows(NullPointerException.class, () -> school.welcome(null));
    }

    /**
     * Vérifie qu'une capacité négative est refusée.
     *
     * @param capacity Capacité négative testée.
     */
    @ParameterizedTest
    @ValueSource(ints = {-1, -5})
    void createWithNegativeCapacity(int capacity) {
        assertThrows(IllegalArgumentException.class, () -> new MagicSchool(100, capacity));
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
        assertThrows(IllegalArgumentException.class, () -> new MagicSchool(area, 2));
    }

    /**
     * Vérifie qu'une école valide est fermée, vide, et qu'elle garde
     * sa superficie et sa capacité.
     */
    @Test
    void createWithValidValues() {
        MagicSchool school = new MagicSchool(100, 2);

        assertFalse(school.isOpen());
        assertEquals(100, school.getArea());
        assertEquals(2, school.getCapacity());
        assertTrue(school.getOccupants().isEmpty());
    }

}
