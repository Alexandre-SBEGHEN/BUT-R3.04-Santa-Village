package fr.univ_amu.iut.building;

import fr.univ_amu.iut.character.FantasticBeing;
import fr.univ_amu.iut.character.Sex;
import fr.univ_amu.iut.character.creature.Creature;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test de la classe PlayArea.
 *
 * @see PlayArea
 *
 * @author Kawthar CHAIB EDDOUR.
 */
public class PlayAreaTest {
    /**
     * Représnete une créature qui n'est pas fantastique.
     */
    class ConcreteCreature extends Creature {
        /**
         * Construit une créature classique.
         *
         * @param name Le nom de la créature.
         * @param sex Le sexe de la créature.
         * @param age L'âge de la créature.
         */
        public ConcreteCreature(String name, Sex sex, int age) {
            super(name, sex, age);
        }
    }

    /**
     * Représente une créature fantastique.
     */
    class FantasticCreature extends Creature implements FantasticBeing {
        /**
         * Construit une créature fantastique.
         *
         * @param name Le nom de la créature.
         * @param sex Le sexe de la créature.
         * @param age L'âge de la créature.
         */
        public FantasticCreature(String name, Sex sex, int age) {
            super(name, sex, age);
        }

        /**
         * Décrit le caractère fantastique de la créature.
         */
        @Override
        public void beFantastic() {
            System.out.println("Je suis fantastique.");
        }
    }

    /**
     * Vérifie qu'une créature fantastique peut être accueillie.
     */
    @Test
    void AccepteFantasticCreature() {
        FantasticCreature f1 = new FantasticCreature("Meriam", Sex.FEMALE, 20);
        PlayArea P1 = new PlayArea(100.0, 5);
        P1.welcome(f1);

        assertTrue(P1.getOccupants().contains(f1));
        assertEquals(1, P1.numberOfOccupants());
    }

    /**
     * Vérifie qu'une créature non fantastique est refusée.
     */
    @Test
    void RefuseNonFantasticCreature() {
        ConcreteCreature C1 = new ConcreteCreature("Abdel", Sex.MALE, 25);

        PlayArea P2 = new PlayArea(150, 7);

        assertThrows(IllegalStateException.class, () -> P2.welcome(C1));
        assertEquals(0, P2.numberOfOccupants());
    }
}
