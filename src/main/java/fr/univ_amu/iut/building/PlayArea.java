package fr.univ_amu.iut.building;

import fr.univ_amu.iut.building.occupiable.OccupiableBuilding;
import fr.univ_amu.iut.character.FantasticBeing;
import fr.univ_amu.iut.character.creature.Creature;

public class PlayArea extends OccupiableBuilding<Creature> {
    public PlayArea( double area, int capacity) {
        super(true, area, capacity);
    }
    public void welcome(Creature character) {
        if (character instanceof FantasticBeing) {
            addOccupant(character);
        } else {
            throw new IllegalStateException("Faut être fantastique.");
        }
    }
}
