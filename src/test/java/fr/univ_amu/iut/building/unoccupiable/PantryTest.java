package fr.univ_amu.iut.building.unoccupiable;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import fr.univ_amu.iut.food.Food;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

/**
 * Test de la classe Pantry.
 *
 * @see Pantry
 *
 * @author Alexandre SBEGHEN
 */
public class PantryTest {

    /**
     * Vérifie qu'une réserve créée sans stock de départ
     * contient une quantité nulle pour chaque nourriture.
     */
    @Test
    void createEmptyPantry() {
        Pantry pantry = new Pantry(true, 5);
        assertFalse(pantry.getStock().isEmpty());
        for (int i: pantry.getStock().values())
            assertEquals(0, i);
    }

    /**
     * Vérifie qu'une réserve créée avec un stock de départ
     * donne cette même quantité à chaque nourriture.
     */
    @ParameterizedTest
    @ValueSource(ints = {0, 1, 3, 2, 5})
    void createNotEmptyPantry(int howMany) {
        Pantry pantry = new Pantry(true, 5, howMany);
        assertFalse(pantry.getStock().isEmpty());
        for (int i: pantry.getStock().values())
            assertEquals(howMany, i);
    }

    /**
     * Vérifie qu'une unité est prélevée quand le stock
     * de cette nourriture n'est pas vide, et qu'il baisse d'une unité.
     */
    @Test
    void takeOneAndSuccess() {
        Pantry pantry = new Pantry(true, 5, 5);
        assertEquals(1, pantry.take(Food.BARLEY_SUGAR));
        assertEquals(4, pantry.getStock().get(Food.BARLEY_SUGAR));
    }

    /**
     * Vérifie qu'aucune unité n'est prélevée
     * quand le stock de cette nourriture est vide.
     */
    @Test
    void takeOneAndFail() {
        Pantry pantry = new Pantry(true, 5);
        assertEquals(0, pantry.take(Food.BARLEY_SUGAR));
    }

    /**
     * Vérifie qu'une demande égale au stock
     * prélève toute la quantité de cette nourriture.
     */
    @Test
    void takeManyAndSuccess() {
        Pantry pantry = new Pantry(true, 5, 5);
        assertEquals(5, pantry.take(Food.BARLEY_SUGAR, 5));
        assertEquals(0, pantry.getStock().get(Food.BARLEY_SUGAR));
    }

    /**
     * Vérifie qu'une demande supérieure au stock
     * ne prélève que la quantité restante,
     * et que cette nourriture est ensuite épuisée.
     */
    @Test
    void takeManyAndFail() {
        Pantry pantry = new Pantry(true, 5, 5);
        assertEquals(5, pantry.take(Food.BARLEY_SUGAR, 10));
        assertEquals(0, pantry.getStock().get(Food.BARLEY_SUGAR));
    }

    /**
     * Vérifie qu'une quantité demandée négative
     * est refusée par une exception.
     */
    @Test
    void takeWithNegativeAmount() {
        Pantry pantry = new Pantry(true, 5);
        assertThrows(IllegalArgumentException.class, () -> pantry.take(Food.BARLEY_SUGAR, -1));
    }

    /**
     * Vérifie qu'une quantité demandée positive
     * ne lève pas d'exception.
     */
    @Test
    void takeWithPositiveAmount() {
        Pantry pantry = new Pantry(true, 5);
        assertDoesNotThrow(() -> {pantry.take(Food.BARLEY_SUGAR, 1);});
    }
}
