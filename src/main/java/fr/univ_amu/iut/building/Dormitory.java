package fr.univ_amu.iut.building;

import fr.univ_amu.iut.building.occupiable.OccupiableBuilding;
import fr.univ_amu.iut.character.Sex;
import fr.univ_amu.iut.character.humanoid.Humanoid;

import java.util.Objects;

/**
 * Bâtiment du dortoir.
 *
 * Le dortoir accueille uniquement des humanoïdes,
 * et il est non mixte : il n'accepte qu'un seul sexe.
 *
 * Ce bâtiment est fermé.
 *
 * @see OccupiableBuilding
 * @see Humanoid
 * @see Sex
 *
 * @author Manal BARTAL
 *
 * @param <WhichSex> Sexe accepté par le dortoir.
 */
public class Dormitory<WhichSex extends Sex> extends OccupiableBuilding<Humanoid> {
    private final WhichSex acceptedSex;
    /**
     * Vérifie qu'un sexe accepté est renseigné.
     *
     * L'appel se fait comme argument de {@code this(...)}:
     * l'exception part alors avant le constructeur de la superclasse.
     *
     * @param sex Sexe à contrôler.
     * @param <S> type du sexe contrôlé.
     * @return Le sexe accepté, identique à {@code sex}.
     * @throws NullPointerException Si {@code sex} est {@code null}.
     */
    private static <S extends Sex> S checkAcceptedSex(S sex){
        return Objects.requireNonNull(sex, "Le sexe accepté est obligatoire");
    }

    /**
     * Créer un dortoir non mixte.
     *
     * Délègue au constructeur privé après avoir contrôlé le sexe accepté.
     *
     * @param area Superficie (en mètre carré) du dortoir.
     * @param capacity Capacité maximale du dortoir.
     * @param acceptedSex Sexe accepté par le dortoir.
     * @throws IllegalArgumentException Si {@code area} n'est pas strictement positive
     *                                  ou si {@code capacity} est négative.
     * @throws NullPointerException Si {@code acceptedSex} est {@code null}.
     */
    public Dormitory(double area, int capacity, WhichSex acceptedSex) {
        this(area, capacity, acceptedSex, checkAcceptedSex(acceptedSex));
    }

    /**
     * Initialise les champs du dortoir.
     *
     * N'effectue aucun contrôle sur le sexe : il a déjà été accepté.
     * @param area Superficie (en mètre carré) du dortoir.
     * @param capacity Capacité maximale du dortoir.
     * @param acceptedSex Sexe accepté par le dortoir.
     * @param checked Sexe accepté par {@link #checkAcceptedSex(Sex)}.
     */
    private Dormitory(double area, int capacity, WhichSex acceptedSex, WhichSex checked) {
        super(false, area, capacity);
        this.acceptedSex = checked;
    }

    /**
     * Accueille un humanoïde dans le dortoir.
     *
     * Le dortoir étant non mixte, un humanoïde dont le sexe
     * n'est pas celui accepté par le dortoir est refusé.
     * Un dortoir plein n'accueille plus personne.
     * Sinon, l'humanoïde devient un occupant et se repose.
     *
     * @param character Humanoïde à accueillir.
     * @throws NullPointerException Si {@code character} est {@code null}.
     * @throws IllegalArgumentException Si le sexe de {@code character}
     *                                n'est pas celui accepté par le dortoir.
     * @throws IllegalStateException Si le dortoir est plein.
     */

    @Override
    public void welcome(Humanoid character){
        Objects.requireNonNull(character, "L'humanoïde à accueillir est obligatoire");
        if (character.getSex() != acceptedSex)
            throw new IllegalArgumentException("Ce dortoir n'accepte que le sexe : " + acceptedSex.getName());

        addOccupant(character);
        character.rest();
    }
}
