package fr.univ_amu.iut.building;
import fr.univ_amu.iut.character.Sex;
import fr.univ_amu.iut.character.humanoid.Visitor;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Fichier teste de la classe ToyShop.
 *
 * @see ToyShop
 *
 * @author Kawthar CHAIB EDDOUR.
 */
public class ToyShopTest {
    /**
     * Vérifie que la boutique est fermée à sa création.
     */
    @Test
    void testToyShopIsClosed() {
        ToyShop toyShop = new ToyShop(100.0, 5);

        assertFalse(toyShop.isOpen());
    }

    /**
     * Vérifie qu'un visiteur est accueilli et diverti.
     */
    @Test
    void testWelcomeVisitorAndEnjoy() {
        ToyShop toyShop = new ToyShop(100.0, 5);
        Visitor visitor = new Visitor("Lucas", Sex.MALE, 8);

        double initialMagic = visitor.getMagic();

        toyShop.welcome(visitor);

        assertTrue(toyShop.getOccupants().contains(visitor));
        assertEquals(1, toyShop.numberOfOccupants());
        assertTrue(visitor.getMagic() > initialMagic);
    }

    /**
     * Vérifie qu'un visiteur ne peut pas entrer
     * lorsque la boutique est pleine.
     */
    @Test
    void testWelcomeWhenShopIsFull() {
        ToyShop toyShop = new ToyShop(100.0, 1);

        Visitor firstVisitor = new Visitor("Lucas", Sex.MALE, 8);
        Visitor secondVisitor = new Visitor("Emma", Sex.FEMALE, 7);

        toyShop.welcome(firstVisitor);

        double initialMagic = secondVisitor.getMagic();

        assertThrows(IllegalStateException.class,
                () -> toyShop.welcome(secondVisitor));

        assertEquals(1, toyShop.numberOfOccupants());
        assertFalse(toyShop.getOccupants().contains(secondVisitor));
        assertEquals(initialMagic, secondVisitor.getMagic());
    }

    /**
     * Vérifie qu'un personnage null est refusé.
     */
    @Test
    void testWelcomeNull() {
        ToyShop toyShop = new ToyShop(100.0, 5);

        assertThrows(IllegalArgumentException.class,
                () -> toyShop.welcome(null));

        assertEquals(0, toyShop.numberOfOccupants());
    }
}
