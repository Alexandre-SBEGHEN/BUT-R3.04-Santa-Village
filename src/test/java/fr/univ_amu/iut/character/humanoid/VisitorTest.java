package fr.univ_amu.iut.character.humanoid;

import fr.univ_amu.iut.character.Sex;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test de la classe Visitor.
 *
 * @see Visitor
 *
 * @author Kawthar CHAIB EDDOUR.
 */
public class VisitorTest {
    /**
     * Vérifie que le divertissement double la magie gagnée par le visiteur.
     */
    @Test
    public void doubleMagie() {
        Visitor V1 = new Visitor("Sarah", Sex.FEMALE, 22);
        assertEquals(0, V1.getMagic());
        V1.enjoy();
        assertEquals(0.5, V1.getMagic());
    }
}
