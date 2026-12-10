package fr.univ_amu.iut.building;

import fr.univ_amu.iut.building.occupiable.OccupiableBuilding;
import fr.univ_amu.iut.character.Character;
import fr.univ_amu.iut.food.Food;

import java.util.Objects;
/**
 * Bâtiment de la confiserie.
 * <p>
 * La confiserie accueille tous les personnages
 * et leur permet de se restaurer.
 * <p>
 * Ce bâtiment est fermé.
 *
 * @see OccupiableBuilding
 * @see Character
 * @see Food
 *
 * @author Manal BARTAL
 */
public class CandyShop extends OccupiableBuilding<Character> {

    /**
     * Crée une confiserie.
     *
     * @param area Superficie (en mètre carré) de la confiserie.
     * @param capacity Capacité maximale de la confiserie.
     * @throws IllegalArgumentException Si {@code area} n'est pas strictement positive
     *                                  ou si {@code capacity} est négative.
     */
    public CandyShop(double area, int capacity) {
        super(false, area, capacity);
    }
    /**
     * Accueille un personnage dans la confiserie.
     * <p>
     * Une confiserie pleine n'accueille plus personne.
     * Sinon, le personnage devient un occupant et mange une confiserie,
     * sauf s'il se repose : un personnage ne mange pas pendant son repos.
     *
     * @param character Personnage à accueillir.
     * @throws NullPointerException Si {@code character} est {@code null}.
     * @throws IllegalStateException Si la confiserie est pleine.
     */
    @Override
    public void welcome(Character character) {
        Objects.requireNonNull(character, "Le personnage à accueillir est obligatoire");

        addOccupant(character);
        if (!character.isResting())
            character.eat(Food.CANDY);
    }
}
