package fr.univ_amu.iut.building;

import fr.univ_amu.iut.character.Sex;
import fr.univ_amu.iut.character.humanoid.Humanoid;
import fr.univ_amu.iut.character.Character;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
/**
 * Tests de la classe CandyShop.
 *
 * @see CandyShop
 *
 * @author Manal BARTAL
 */
public class CandyShopTest {
    /**
     * Classe concrète test d'un humanoïde.
     */
    public static class ConcreteHumanoid extends Humanoid{
        /**
         * Constructeur d'un humanoïde pour les tests.
         *
         * @param name Nom du personnage.
         * @param sex Sexe du personnage.
         * @param age Âge du personnage.
         */
        public ConcreteHumanoid(String name, Sex sex, int age){
            super(name,sex,age);
        }
    }
    /**
     * Crée un personnage affamé, dont la satiété est inférieur à son maximum.
     *
     * @param name Nom du personnage.
     * @param sex Sexe du personnage.
     * @return Un personnage de 20 ans qui a perdu la moitié de sa satiété.
     */
    private static Character hungryCharacter(String name,Sex sex){
        Character character = new ConcreteHumanoid(name, sex, 20);
        character.increaseHunger(0.5);
        return character;
    }
    /**
     * Vérifie qu'un personnage actif devient occupant et mange :
     * sa satiété augmente.
     */
    @Test
    void welcomeFeedsActiveCharacter(){
        CandyShop shop = new CandyShop(100, 2);
        Character character = hungryCharacter("Aria", Sex.FEMALE);
        double before = character.getSatiation();

        shop.welcome(character);

        assertTrue(shop.getOccupants().contains(character));
        assertTrue(character.getSatiation() > before);
    }
    /**
     * Vérifie qu'un personnage au repos devient occupant sans manger:
     * sa satiété ne change pas, et aucune exception n'est lancé.
     */

    @Test
    void welcomeRestingCharacter() {
        CandyShop shop = new CandyShop(100, 2);
        Character character = hungryCharacter("Léo", Sex.MALE);
        character.rest();
        double before = character.getSatiation();

        shop.welcome(character);

        assertTrue(shop.getOccupants().contains(character));
        assertEquals(before, character.getSatiation());
    }
    /**
     * Vérifie qu'une confiserie pleine refuse un autre personnage
     * et ne le fait pas manger.
     */
    @Test
    void welcomeFullShop(){
        CandyShop shop = new CandyShop(100, 1);
        shop.welcome(new ConcreteHumanoid("Premier", Sex.MALE, 20));
        Character second = new ConcreteHumanoid("Deuxième", Sex.FEMALE, 20);
        second.increaseHunger(0.5);
        double before = second.getSatiation();

        assertThrows(IllegalStateException.class, () -> shop.welcome(second));

        assertFalse(shop.getOccupants().contains(second));
        assertEquals(before, second.getSatiation());
    }
    /**
     * Vérifie qu'un personnage nul est refusé.
     */
    @Test
    void welcomeNullCharacter(){
        CandyShop shop = new CandyShop(100,2);

        assertThrows(NullPointerException.class, ()-> shop.welcome(null));
        assertTrue(shop.getOccupants().isEmpty());
    }

    /**
     * Vérifie qu'une confiserie valide est fermée
     * et garde sa superficie et sa capacité.
     */
    @Test
    void createWithValidValues() {
        CandyShop shop = new CandyShop(100, 2);

        assertFalse(shop.isOpen());
        assertEquals(100, shop.getArea());
        assertEquals(2, shop.getCapacity());
    }
}
