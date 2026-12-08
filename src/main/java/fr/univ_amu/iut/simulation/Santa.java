package fr.univ_amu.iut.simulation;

import fr.univ_amu.iut.building.Building;
import fr.univ_amu.iut.building.occupiable.OccupiableBuilding;
import fr.univ_amu.iut.character.Character;
import fr.univ_amu.iut.building.Cleanliness;

/**
 * Représente le Père Noël, responsable de la surveillance
 * et de l'entretien des bâtiments du village.
 *
 * @author Kawthar CHAIB EDDOUR.
 */
public class Santa {
    /**
     * Constructeur de la classe Santa.
     */
    public Santa() {
    }

    /**
     * Examine un bâtiment et affiche ses caractéristiques ainsi que
     * les informations concernant ses occupants, s'il peut accueillir
     * des personnages.
     *
     * @param building Le bâtiment à examiner.
     */
    public void checkup(Building building) {
        System.out.println("Type : " + building.getClass().getSimpleName());
        System.out.println("Superficie : " + building.getArea());
        System.out.println("Propreté : " + building.getCleanliness());
        System.out.println("Ouvert : " + building.isOpen());
        if (building instanceof OccupiableBuilding<?>) {
            System.out.println("Ce bâtiment peut accueillir des personnages.");
            System.out.println("Nombre d'occupants : "
                    + ((OccupiableBuilding<?>) building).numberOfOccupants());
            for (Character character : ((OccupiableBuilding<?>) building).getOccupants()) {
                System.out.println("Nom : " + character.getName());
                System.out.println("Âge : " + character.getAge());
                System.out.println("Sexe : " + character.getSex());
                System.out.println("Faim : " + character.getSatiation());
                System.out.println("Énergie : " + character.getEnergy());
                System.out.println("Magie : " + character.getMagic());
            }
        } else {
            System.out.println("Ce bâtiment ne peut pas accueillir des personnages.");
        }
    }

    /**
     * Demande l'entretien d'un bâtiment lorsqu'il est sale et
     * qu'il ne contient aucun occupant.
     *
     * @param building Le bâtiment à entretenir.
     */
    public void askForMaintenance(Building building) {
        if (building.getCleanliness() != Cleanliness.BAD) {
            System.out.println("Le bâtiment est suffisamment propre !");
            return;
        }
        if (building instanceof OccupiableBuilding<?> occupiable) {
            if (occupiable.numberOfOccupants() > 0) {
                System.out.println("Le bâtiment doit être vide.");
                return;
            }
        }
        building.maintain();
        System.out.println("Le bâtiment est entretenu.");
    }

    /**
     * Transfère un personnage vers un bâtiment de destination,
     * s'il peut l'accueillir et dispose d'une place.
     *
     * @param character Le personnage à transférer.
     * @param destination Le bâtiment dans lequel transférer le personnage.
     */
    public void transfer(Character character, Building destination) {
        //TODO Quand Village sera implémenté, retrouver le bâtiment actuel du personnage
        // en parcourant les bâtiments et leurs occupants avec des itérateurs.
        //Vérifier si le bâtiment peut accueillir des personnages
        if (!(destination instanceof OccupiableBuilding<?>)) {
            System.out.println("Ce bâtiment ne peut pas accueillir de personnages.");
            return;
        }
        //récupérer le bâtiment occupable
        OccupiableBuilding<?> occupiable = (OccupiableBuilding<?>) destination;
        if (occupiable.numberOfOccupants() >= occupiable.getCapacity()) {
            System.out.println("Ce bâtiment est complet.");
            return;
        }
        //TODO Vérifier aussi les règles d'accueil propres au type de bâtiment.
        //TODO Ajouter une opération pour retirer le personnage de son bâtiment actuel.
        //TODO Après validation de l'accueil, retirer le personnage de la source
        // et l'ajouter à la destination avec welcome().
    }
}
