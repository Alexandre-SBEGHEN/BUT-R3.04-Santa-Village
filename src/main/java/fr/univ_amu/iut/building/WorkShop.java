package fr.univ_amu.iut.building;

import fr.univ_amu.iut.building.occupiable.OccupiableBuilding;
import fr.univ_amu.iut.character.humanoid.Humanoid;
import fr.univ_amu.iut.character.humanoid.Fairy;
import fr.univ_amu.iut.character.humanoid.Sprite;

import java.util.Objects;

/**
 * Bâtiment de l'atelier de fabrication.
 * <p>
 * L'atelier accueille les humanoïdes, mais seuls les lutins
 * et les fées y sont acceptés.
 * <p>
 * Ce bâtiment est fermé.
 *
 * @see OccupiableBuilding
 * @see Humanoid
 * @see Sprite
 * @see Fairy
 *
 * @author Manal BARTAL
 */
public class WorkShop extends OccupiableBuilding<Humanoid> {

    /**
     * Crée un atelier de fabrication.
     *
     * @param area Superficie (en mètres carrés) de l'atelier.
     * @param capacity Capacité maximale de l'atelier.
     * @throws IllegalArgumentException Si {@code area} n'est pas strictement positive
     *                                  ou si {@code capacity} est négative.
     */
    public WorkShop(double area, int capacity){
        super(false, area, capacity);
    }
    /**
     * Accueille un humanoïde dans l'atelier.
     * <p>
     * L'atelier n'accepte que les lutins et les fées. Un atelier
     * plein n'accueille plus personne.
     *
     * @param character Humanoïde à accueillir.
     * @throws NullPointerException Si {@code character} est un {@code null}.
     * @throws IllegalArgumentException Si {@code character} n'est ni un {@code Sprite}
     *                                  ni une {@code Fairy}.
     * @throws IllegalStateException Si l'atelier est plein.
     */
    @Override
    public void welcome(Humanoid character){
        Objects.requireNonNull(character, "L'humanoïde est obligatoire.");
        if(!(character instanceof Sprite) && !(character instanceof Fairy))
            throw new IllegalArgumentException("L'atelier n'accueille que des lutins et des fées.");
        addOccupant(character);
    }
}
