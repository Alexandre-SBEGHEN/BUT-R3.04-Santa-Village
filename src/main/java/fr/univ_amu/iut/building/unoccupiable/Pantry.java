package fr.univ_amu.iut.building.unoccupiable;

import fr.univ_amu.iut.building.Building;
import fr.univ_amu.iut.building.UniqueBuilding;
import fr.univ_amu.iut.food.Food;

import java.util.Map;
import java.util.HashMap;

/**
 * Bâtiment de la réserve de nourriture.
 * <p>
 * Possède un stock qui associe chaque
 * nourriture à sa quantité dans la réserve.
 * <p>
 * Ce bâtiment est fermé.
 *
 * @author Alexandre SBEGHEN
 */
public final class Pantry extends Building implements UniqueBuilding {
    private final Map<Food, Integer> stock;

    /**
     * Crée une réserve avec un stock de départ.
     *
     * @param area Superficie de la réserve.
     * @param defaultStock Stock de départ pour chaque nourriture.
     * @throws IllegalArgumentException Si le stock de départ est négatif.
     */
    public Pantry(double area, int defaultStock) {
        super(false, area);
        if (defaultStock < 0)
            throw new IllegalArgumentException("Le stock de départ doit être positif ou nul");

        this.stock = new HashMap<>();
        initializeStock(defaultStock);
    }

    /**
     * Crée une réserve vide, <em>i.e.</em> un stock
     * de départ nul pour chaque nourriture.
     *
     * @param area Superficie de la réserve.
     */
    public Pantry(double area) {
        super(false, area);
        this.stock = new HashMap<>();
        initializeStock(0);
    }

    /**
     * Initialise le stock de nourriture
     * avec une valeur pour chacune d'entre elles.
     *
     * @param defaultStock Stock de départ pour chaque nourriture.
     */
    private void initializeStock(int defaultStock) {
        for (Food f: Food.values())
            this.stock.put(f, defaultStock);
    }

    /**
     * Permet d'obtenir une copie immuable du stock.
     *
     * @return La copie du stock.
     */
    public Map<Food, Integer> getStock() {
        return Map.copyOf(stock);
    }

    /**
     * Ajoute une quantité de nourriture dans la réserve.
     * <p>
     * Le stock de cette nourriture augmente de {@code howMany}.
     *
     * @param food La nourriture à augmenter.
     * @param howMany La quantité à ajouter.
     * @throws IllegalArgumentException Si {@code howMany} n'est pas strictement positif.
     */
    public void add(Food food, int howMany) {
        if (howMany <= 0)
            throw new IllegalArgumentException("Le montant doit être strictement positif");

        int current = stock.get(food);
        this.stock.replace(food, current + howMany);
    }

    /**
     * Prélève une quantité de nourriture dans la réserve.
     * Si le stock est inférieur à la demande, seule la quantité
     * restante est retirée.
     *
     * @param food Quelle nourriture prendre.
     * @param howMany Quantité demandée.
     * @return La quantité réellement prélevée, au plus égale à {@code howMany}.
     *         0 signifie qu'aucune unité n'a été retirée.
     * @throws IllegalArgumentException Si un montant négatif ou nul est entré.
     */
    public int take(Food food, int howMany) {
        if (howMany <= 0)
            throw new IllegalArgumentException("Le montant doit être strictement positif");

        int taken = Math.min(howMany, this.stock.get(food));
        if (taken > 0)
            this.stock.replace(food, this.stock.get(food) - taken);
        return taken;
    }

    /**
     * Prélève une unité de nourriture dans la réserve.
     * Si le stock est vide, rien n'est retiré.
     *
     * @param food Quelle nourriture prendre.
     * @return La quantité réellement prélevée : 1, ou 0 si le stock est vide.
     */
    public int take(Food food) {
        return take(food, 1);
    }
}
