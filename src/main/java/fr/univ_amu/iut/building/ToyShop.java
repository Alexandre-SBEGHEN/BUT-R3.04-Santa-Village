package fr.univ_amu.iut.building;

import fr.univ_amu.iut.building.occupiable.OccupiableBuilding;
import fr.univ_amu.iut.character.SelfEntertainable;
import fr.univ_amu.iut.character.humanoid.Humanoid;

/**
 * Représente une boutique de jouets.
 *
 * @author Kawthar CHAIB EDDOUR.
 */
public class ToyShop extends OccupiableBuilding<Humanoid> {
    /**
     * Construit une boutique de jouets fermée.
     *
     * @param area la superficie de la boutique
     * @param capacity la capacité maximale de la boutique
     */
    public ToyShop(double area, int capacity) {
        super(false, area, capacity);
    }

    /**
     * Accueille un humanoïde dans la boutique.
     * Le divertit s'il implémente SelfEntertainable.
     *
     * @param character Personnage à accueillir.
     * @throws IllegalArgumentException si le personnage est null.
     */
    @Override
    public void welcome(Humanoid character) {
        if (character == null) {
            throw new IllegalArgumentException("Le personnage ne peut pas être null.");
        }

        addOccupant(character);

        if (character instanceof SelfEntertainable) {
            ((SelfEntertainable) character).enjoy();
        }

    }
}
