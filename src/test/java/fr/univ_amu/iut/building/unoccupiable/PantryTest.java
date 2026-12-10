package fr.univ_amu.iut.building.unoccupiable;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import fr.univ_amu.iut.food.Food;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.Map;

/**
 * Test de la classe Pantry.
 *
 * @see Pantry
 *
 * @author Alexandre SBEGHEN
 */
public class PantryTest {

    /**
     * Vérifie qu'une réserve créée est fermée,
     * avec ou sans stock de départ.
     */
    @Test
    void createClosedPantry() {
        assertFalse((new Pantry(5)).isOpen());
        assertFalse((new Pantry(5, 0)).isOpen());
    }

    /**
     * Vérifie qu'une réserve créée sans stock de départ
     * contient une quantité nulle pour chaque nourriture.
     */
    @Test
    void createEmptyPantry() {
        Pantry pantry = new Pantry(5);
        assertEveryFood(pantry, 0);
    }

    /**
     * Vérifie qu'une réserve créée avec une quantité de départ
     * donne cette quantité à chaque nourriture, y compris zéro.
     *
     * @param howMany Quantité de départ choisie.
     */
    @ParameterizedTest
    @ValueSource(ints = {0, 1, 3, 2, 5})
    void createWithStartingStock(int howMany) {
        Pantry pantry = new Pantry(5, howMany);
        assertEveryFood(pantry, howMany);
    }

    /**
     * Vérifie qu'un stock de départ négatif est refusé.
     *
     * @param howMany Quantité de départ négative.
     */
    @ParameterizedTest
    @ValueSource(ints = {-1, -5})
    void createWithNegativeStock(int howMany) {
        assertThrows(IllegalArgumentException.class, () -> new Pantry(5, howMany));
    }

    /**
     * Vérifie qu'une quantité strictement positive
     * augmente seulement le stock de cette nourriture.
     */
    @Test
    void addWithPositiveAmount() {
        Pantry pantry = new Pantry(5, 5);
        pantry.add(Food.BARLEY_SUGAR, 3);
        assertFoodChanged(pantry, Food.BARLEY_SUGAR, 8, 5);
    }

    /**
     * Vérifie qu'une quantité nulle est refusée
     * et laisse le stock intact.
     */
    @Test
    void addWithZeroAmount() {
        Pantry pantry = new Pantry(5, 5);
        for (Food f: Food.values())
            assertThrows(IllegalArgumentException.class, () -> pantry.add(f, 0));
        assertEveryFood(pantry, 5);
    }

    /**
     * Vérifie qu'une quantité négative est refusée
     * et laisse le stock intact.
     */
    @Test
    void addWithNegativeAmount() {
        Pantry pantry = new Pantry(5, 5);
        for (Food f: Food.values())
            assertThrows(IllegalArgumentException.class, () -> pantry.add(f, -1));
        assertEveryFood(pantry, 5);
    }

    /**
     * Vérifie qu'une unité est prélevée quand le stock
     * de cette nourriture n'est pas vide, et qu'il baisse d'une unité.
     */
    @Test
    void takeOneAndSuccess() {
        Pantry pantry = new Pantry(5, 5);
        assertEquals(1, pantry.take(Food.BARLEY_SUGAR));
        assertFoodChanged(pantry, Food.BARLEY_SUGAR, 4, 5);
    }

    /**
     * Vérifie qu'aucune unité n'est prélevée
     * quand le stock de cette nourriture est vide.
     */
    @Test
    void takeOneAndFail() {
        Pantry pantry = new Pantry(5);
        assertEquals(0, pantry.take(Food.BARLEY_SUGAR));
        assertEveryFood(pantry, 0);
    }

    /**
     * Vérifie qu'une demande strictement comprise entre une unité
     * et le stock prélève exactement cette quantité.
     */
    @Test
    void takePartOfStock() {
        Pantry pantry = new Pantry(5, 5);
        assertEquals(3, pantry.take(Food.BARLEY_SUGAR, 3));
        assertFoodChanged(pantry, Food.BARLEY_SUGAR, 2, 5);
    }

    /**
     * Vérifie qu'une demande égale au stock
     * prélève toute la quantité de cette nourriture.
     */
    @Test
    void takeManyAndSuccess() {
        Pantry pantry = new Pantry(5, 5);
        assertEquals(5, pantry.take(Food.BARLEY_SUGAR, 5));
        assertFoodChanged(pantry, Food.BARLEY_SUGAR, 0, 5);
    }

    /**
     * Vérifie qu'une demande supérieure au stock
     * ne prélève que la quantité restante,
     * et que cette nourriture est ensuite épuisée.
     */
    @Test
    void takeManyAndFail() {
        Pantry pantry = new Pantry(5, 5);
        assertEquals(5, pantry.take(Food.BARLEY_SUGAR, 10));
        assertFoodChanged(pantry, Food.BARLEY_SUGAR, 0, 5);
    }

    /**
     * Vérifie qu'une quantité demandée négative
     * est refusée et laisse le stock intact.
     */
    @Test
    void takeWithNegativeAmount() {
        Pantry pantry = new Pantry(5, 5);
        assertThrows(IllegalArgumentException.class, () -> pantry.take(Food.BARLEY_SUGAR, -1));
        assertEveryFood(pantry, 5);
    }

    /**
     * Vérifie qu'une quantité demandée nulle
     * est refusée et laisse le stock intact.
     */
    @Test
    void takeWithZeroAmount() {
        Pantry pantry = new Pantry(5, 5);
        assertThrows(IllegalArgumentException.class, () -> pantry.take(Food.BARLEY_SUGAR, 0));
        assertEveryFood(pantry, 5);
    }

    /**
     * Vérifie qu'une quantité demandée positive
     * ne lève pas d'exception, même si le stock est vide.
     */
    @Test
    void takeWithPositiveAmount() {
        Pantry pantry = new Pantry(5);
        assertEquals(0, pantry.take(Food.BARLEY_SUGAR, 1));
        assertEveryFood(pantry, 0);
    }

    /**
     * Vérifie que {@code getStock} renvoie une copie immuable,
     * qui ne suit pas un prélèvement ultérieur.
     */
    @Test
    void getStockIsAnImmutableCopy() {
        Pantry pantry = new Pantry(5, 5);
        Map<Food, Integer> snapshot = pantry.getStock();
        assertThrows(UnsupportedOperationException.class, () -> snapshot.put(Food.BISCUIT, 9));
        assertEquals(1, pantry.take(Food.BARLEY_SUGAR));
        assertEquals(5, snapshot.get(Food.BARLEY_SUGAR));
        assertFoodChanged(pantry, Food.BARLEY_SUGAR, 4, 5);
    }

    /**
     * Vérifie que chaque nourriture est présente
     * avec la même quantité.
     *
     * @param pantry Réserve observée.
     * @param expected Quantité attendue pour chaque nourriture.
     */
    private static void assertEveryFood(Pantry pantry, int expected) {
        Map<Food, Integer> stock = pantry.getStock();
        assertEquals(Food.values().length, stock.size());
        for (Food food : Food.values())
            assertEquals(expected, stock.get(food));
    }

    /**
     * Vérifie que seule la nourriture prélevée a changé de quantité.
     *
     * @param pantry Réserve observée.
     * @param changed Nourriture dont la quantité doit différer.
     * @param changedQuantity Quantité attendue pour cette nourriture.
     * @param unchangedQuantity Quantité attendue pour les autres.
     */
    private static void assertFoodChanged(Pantry pantry, Food changed,
                                          int changedQuantity, int unchangedQuantity) {
        Map<Food, Integer> stock = pantry.getStock();
        assertEquals(Food.values().length, stock.size());
        for (Food food : Food.values()) {
            int expected = food == changed ? changedQuantity : unchangedQuantity;
            assertEquals(expected, stock.get(food));
        }
    }
}
