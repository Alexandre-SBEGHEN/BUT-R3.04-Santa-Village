package fr.univ_amu.iut.building;

import fr.univ_amu.iut.building.occupiable.OccupiableBuilding;
import fr.univ_amu.iut.character.humanoid.Elf;

import java.util.Objects;

/**
 * Bâtiment du bureau de poste.
 * <p>
 * Le bureau de poste est le lieu de travail des elfes postiers.
 * Il n'accueille que des elfes, ce qui interdit les créatures.
 * <p>
 * Ce bâtiment est fermé.
 *
 * @see OccupiableBuilding
 * @see Elf
 *
 * @author Manal BARTAL
 */
public class PostOffice extends OccupiableBuilding<Elf> {
    /**
     * Crée un bureau de poste.
     *
     * @param area Superficie (en mètres carrés) du bureau de poste.
     * @param capacity Capacité maximale du bureau de poste.
     * @throws IllegalArgumentException Si {@code area} n'est pas strictement positive
     *                                  ou si {@code capacity} est négative.
     */
    public PostOffice(double area, int capacity) {
        super(false, area, capacity);
    }
    /**
     * Accueille un elfe dans le bureau de poste.
     * <p>
     * Un bureau de poste plein n'accueille plus personne.
     * Sinon, l'elfe devient un occupant et se met à travailler.
     *
     * @param character Elfe à accueillir.
     * @throws NullPointerException Si {@code character} est {@code null}.
     * @throws IllegalStateException Si le bureau de poste est plein.
     */
    @Override
    public void welcome(Elf character) {
        Objects.requireNonNull(character, "L'elfe à accueillir est obligatoire");

        addOccupant(character);
        character.work();
    }


}
