package fr.univ_amu.iut.building;

import fr.univ_amu.iut.character.Sex;
import fr.univ_amu.iut.character.humanoid.Elf;
import fr.univ_amu.iut.character.humanoid.Fairy;
import fr.univ_amu.iut.character.humanoid.Humanoid;
import fr.univ_amu.iut.character.humanoid.Sprite;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests de la classe WorkShop.
 *
 * @see WorkShop
 *
 * @author Manal BARTAL
 */
public class WorkShopTest {

    /**
     * Vérifie qu'un lutin est accueilli et devient occupant.
     */
    @Test
    void welcomeSprite() {
        WorkShop workshop = new WorkShop(100, 2);
        Sprite sprite = new Sprite("Lutin", Sex.MALE, 30);

        workshop.welcome(sprite);

        assertTrue(workshop.getOccupants().contains(sprite));
    }

    /**
     * Vérifie qu'une fée est accueillie et devient occupante.
     */
    @Test
    void welcomeFairy() {
        WorkShop workshop = new WorkShop(100, 2);
        Fairy fairy = new Fairy("Fée", Sex.FEMALE, 30);

        workshop.welcome(fairy);

        assertTrue(workshop.getOccupants().contains(fairy));
    }

    /**
     * Vérifie qu'un humanoïde qui n'est ni un lutin ni une fée
     * (ici un elfe) est refusé et n'est pas ajouté.
     */
    @Test
    void welcomeOtherHumanoid() {
        WorkShop workshop = new WorkShop(100, 2);
        Humanoid elf = new Elf("Elfe", Sex.MALE, 30);

        assertThrows(IllegalArgumentException.class, () -> workshop.welcome(elf));

        assertFalse(workshop.getOccupants().contains(elf));
        assertTrue(workshop.getOccupants().isEmpty());
    }

    /**
     * Vérifie qu'un humanoïde nul est refusé.
     */
    @Test
    void welcomeNullHumanoid() {
        WorkShop workshop = new WorkShop(100, 2);

        assertThrows(NullPointerException.class, () -> workshop.welcome(null));

        assertTrue(workshop.getOccupants().isEmpty());
    }

    /**
     * Vérifie qu'un atelier plein refuse un occupant supplémentaire
     * et ne l'ajoute pas.
     */
    @Test
    void welcomeFullWorkshop() {
        WorkShop workshop = new WorkShop(100, 1);
        Sprite first = new Sprite("Premier", Sex.MALE, 30);
        Fairy second = new Fairy("Seconde", Sex.FEMALE, 30);

        workshop.welcome(first);

        assertThrows(IllegalStateException.class, () -> workshop.welcome(second));
        assertEquals(1, workshop.getOccupants().size());
        assertFalse(workshop.getOccupants().contains(second));
    }

    /**
     * Vérifie qu'un atelier valide est fermé, vide, et qu'il garde
     * sa superficie et sa capacité.
     */
    @Test
    void createWithValidValues() {
        WorkShop workshop = new WorkShop(100, 2);

        assertFalse(workshop.isOpen());
        assertEquals(100, workshop.getArea());
        assertEquals(2, workshop.getCapacity());
        assertTrue(workshop.getOccupants().isEmpty());
    }
}
