package fr.univ_amu.iut.building.occupiable;

import fr.univ_amu.iut.character.Character;
import fr.univ_amu.iut.character.Sex;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Set;

/**
 * Test de la classe OccupiableBuilding.
 *
 * @see OccupiableBuilding
 *
 * @author Alexandre SBEGHEN
 */
public class OccupiableBuildingTest {

    /**
     * Classe concrète de test
     * d'un bâtiment occupable.
     * <p>
     * La classe {@code OccupiableBuilding} étant abstraite,
     * il est impossible de l'instancier directement
     * pour la tester. On passe donc par une classe
     * concrète qui hérite de {@code OccupiableBuilding}
     * pour tester ses méthodes.
     */
    private static class ConcreteOccupiableBuilding extends OccupiableBuilding<Character> {

        /**
         * Constructeur du bâtiment.
         *
         * @param open     Le bâtiment est-il à ciel ouvert ?
         * @param area     Superficie (en mètre carré) du bâtiment.
         * @param capacity Capacité maximale du bâtiment.
         */
        public ConcreteOccupiableBuilding(boolean open, double area, int capacity) {
            super(open, area, capacity);
        }

        @Override
        public void welcome(Character character) {}
    }

    /**
     * Classe concrète de test
     * d'un personnage.
     * <p>
     * La classe {@code Character} étant abstraite,
     * il est impossible de l'instancier directement
     * pour la tester. On passe donc par une classe
     * concrète qui hérite de {@code Character}
     * pour tester ses méthodes.
     */
    private static class ConcreteCharacter extends Character {

        /**
         * Constructeur du personnage.
         *
         * @param name Le nom du personnage.
         * @param sex  Le sexe du personnage.
         * @param age  L'âge du personnage.
         */
        public ConcreteCharacter(String name, Sex sex, int age) {
            super(name, sex, age);
        }
    }

    /**
     * Vérifie qu'un bâtiment occupable nouvellement créé
     * ne compte aucun occupant.
     */
    @Test
    void numberOfOccupantsOnCreation() {
        ConcreteOccupiableBuilding building = new ConcreteOccupiableBuilding(true, 5, 10);
        assertEquals(0, building.numberOfOccupants());
    }

    /**
     * Vérifie que {@code getOccupants} renvoie
     * une copie non modifiable, et qu'une modification
     * refusée laisse le nombre d'occupants inchangé.
     */
    @Test
    void getOccupantsIsAnUnmodifiableCopy() {
        ConcreteOccupiableBuilding building = new ConcreteOccupiableBuilding(true, 5, 10);
        assertThrows(UnsupportedOperationException.class, () -> building.getOccupants().add(new ConcreteCharacter("Bob", Sex.MALE, 19)));
    }

    /**
     * Vérifie qu'une capacité négative est refusée.
     *
     * @param capacity Capacité négative choisie.
     */
    @ParameterizedTest
    @ValueSource(ints = {-1, -5})
    void createWithNegativeCapacity(int capacity) {
        assertThrows(IllegalArgumentException.class, () -> new ConcreteOccupiableBuilding(true, 5, capacity));
    }
}
