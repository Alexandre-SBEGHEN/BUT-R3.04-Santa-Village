package fr.univ_amu.iut.building;

import fr.univ_amu.iut.building.occupiable.OccupiableBuilding;
import fr.univ_amu.iut.character.FantasticBeing;
import fr.univ_amu.iut.character.creature.Creature;

import java.util.Objects;

/**
 * Bâtiment de l'école de magie.
 * <p>
 * L'école de magie accueille les créatures fantastiques :
 * une créature qui implémente aussi {@code FantasticBeing}.
 * <p>
 * Les êtres fantastiques qui ne sont pas des créatures (le lutin
 * et la fée) ne sont pas accueillis : voir {@code docs/constraints.md}.
 * <p>
 * Ce bâtiment est fermé.
 *
 * @see OccupiableBuilding
 * @see Creature
 * @see FantasticBeing
 *
 * @author Manal BARTAL
 */
public class MagicSchool extends OccupiableBuilding<Creature> {

    /**
     * Crée une école de magie.
     *
     * @param area Superficie (en mètre carrés) de l'école.
     * @param capacity Capacité maximale de l'école.
     * @throws IllegalArgumentException Si {@code area} n'est pas strictement positive
     *                                  ou si {@code capacity} est négative.
     */
    public MagicSchool(double area, int capacity){
        super(false, area, capacity);
    }

    /**
     * Accueille une créature dans l'école de magie.
     * <p>
     * L'école accepte toute créature, mais refuse celle qui
     * n'est pas un être fantastique (qui n'implémente pas
     * {@code FantasticBeing}). Une école pleine n'accueille plus personne.
     *
     * @param character Créature à accueillir.
     * @throws NullPointerException Si {@code character} est {@code null}.
     * @throws IllegalArgumentException Si {@code character} n'implémente pas
     *                                  {@code FantasticBeing}.
     * @throws IllegalStateException Si l'école est pleine.
     */
    @Override
    public void welcome(Creature character){
        Objects.requireNonNull(character, "La créature est obligatoire.");
        if(!(character instanceof FantasticBeing fantasticBeing))
            throw new IllegalArgumentException(("L'école de magie n'accueille que des êtres fantastiques."));
        addOccupant(character);
        fantasticBeing.beFantastic();
    }
}
