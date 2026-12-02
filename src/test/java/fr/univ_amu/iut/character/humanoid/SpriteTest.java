package fr.univ_amu.iut.character.humanoid;

import fr.univ_amu.iut.character.Sex;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test de la classe Sprite.
 *
 * @see Sprite
 *
 * @author Kawthar CHAIB EDDOUR.
 */
public class SpriteTest {
    /**
     * Vérifie qu'un nouveau lutin n'est pas farceur par défaut.
     */
    @Test
    void createASprite() {
        Sprite S1 = new Sprite("kiki", Sex.FEMALE, 23);
        S1.isPrankstering();
        assertFalse(S1.isPrankstering());
    }

    /**
     * Vérifie qu'un lutin peut devenir farceur.
     */
    @Test
    void beingPrankstiring() {
        Sprite S2 = new Sprite("Loki", Sex.MALE, 30);
        S2.becomePrankstering();
        assertTrue(S2.isPrankstering());
        S2.stopPrankstering();
        assertFalse(S2.isPrankstering());
    }

    /**
     * Vérifie qu'un lutin peut cesser d'être farceur.
     */
    @Test
    void StopPrankstiring() {
        Sprite S3 = new Sprite("Mimi", Sex.FEMALE, 19);
        S3.stopPrankstering();
        assertFalse(S3.isPrankstering());
        S3.becomePrankstering();
        assertTrue(S3.isPrankstering());
    }
}
