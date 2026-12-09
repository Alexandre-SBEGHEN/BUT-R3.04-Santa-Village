package fr.univ_amu.iut.building.occupiable;

import fr.univ_amu.iut.character.creature.Creature;

/**
 * Classe de l'enclos.
 * <p>
 * Un enclos ne peut contenir qu'<strong>une seule</strong>
 * espèce de créature à la fois.
 *
 * @param <Species> L'espèce de créature acceptée dans l'enclos.
 *
 * @author Alexandre SBEGHEN
 */
public class Enclosure<Species extends Creature> extends OccupiableBuilding<Species> {

    /**
     * Créer un enclos.
     *
     * @param open L'enclos est-il à ciel ouvert ?
     * @param area Superficie (en mètre carré) de l'enclos.
     * @param capacity Capacité maximale de l'enclos.
     * @throws IllegalArgumentException Si {@code area} n'est pas strictement positive
     *                                  ou si {@code capacity} est négative.
     */
    public Enclosure(boolean open, double area, int capacity) {
        super(open, area, capacity);
    }

    /**
     * Accueille une créature dans l'enclos.
     * <p>
     * L'espèce acceptée est celle du paramètre {@code Species}.
     * Une créature accueillie devient occupante et se repose.
     * Un enclos plein n'accueille plus personne.
     *
     * @param character Créature à accueillir.
     * @throws IllegalStateException Si l'enclos est plein.
     */
    @Override
    public void welcome(Species character) {
        addOccupant(character);
        character.rest();
    }
}
