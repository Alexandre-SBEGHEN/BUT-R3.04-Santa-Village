package fr.univ_amu.iut.building;

import fr.univ_amu.iut.building.occupiable.OccupiableBuilding;
import fr.univ_amu.iut.character.FantasticBeing;
import fr.univ_amu.iut.character.creature.Creature;

/**
 * Représente une aire de jeux qui permet d'accueillir des
 * créatures fantastiques.
 *
 * @see OccupiableBuilding
 * @see FantasticBeing
 * @author Kawthar CHAIB EDDOUR.
 */
public class PlayArea extends OccupiableBuilding<Creature> {
    /**
     * Construit une aire de jeux toujours ouverte.
     *
     * @param area La superficie de l'aire de jeu.
     * @param capacity La capacité de l'aire de jeu.
     */
    public PlayArea( double area, int capacity) {
        super(true, area, capacity);
    }

    /**
     * Accueille une créature dans l'aire de jeux si elle est fantastique.
     *
     * @param character La créature qui souhaite d'entrer.
     * @throws IllegalStateException Si la créature n'est pas fantastique.
     */
    @Override
    public void welcome(Creature character) {
        if (character instanceof FantasticBeing) {
            addOccupant(character);
        } else {
            throw new IllegalStateException("Faut être fantastique.");
        }
    }
}
