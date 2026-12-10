package fr.univ_amu.iut.building;

/**
 * La maison du Père Noël.
 *
 * @author Kawthar CHAIB EDDOUR.
 */
public class SantaHouse extends Building implements UniqueBuilding{
    /**
     * Constructeur de la maison du Père Noël.
     *
     * @param area L'aire de la maison.
     */
    public SantaHouse(double area) {
        super(false, area);
    }
}
