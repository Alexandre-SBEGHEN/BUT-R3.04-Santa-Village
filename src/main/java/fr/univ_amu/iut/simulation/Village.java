package fr.univ_amu.iut.simulation;

import fr.univ_amu.iut.food.Food;
import java.util.Set;
import java.util.HashSet;
import fr.univ_amu.iut.building.Building;
import fr.univ_amu.iut.character.Character;

/**
 * Village du Père Noël, lieu et point d'entrée de la simulation.
 * <p>
 * Il possède l'unique Père Noël, une superficie maximale,
 * la superficie déjà occupée par les bâtiments, une capacité
 * d'accueil et les bâtiments actuels. La superficie maximale
 * et la capacité sont fixées à la création. La superficie
 * occupée part de zéro et aucun bâtiment n'est encore présent.
 * Ces limites décident si un bâtiment ou un personnage
 * peut encore être ajouté.
 * <p>
 * La méthode principale modélise le temps : l'état des
 * personnages, la propreté des bâtiments et les réserves
 * évoluent, puis la main passe au Père Noël. L'examen,
 * l'entretien et le transfert lui sont délégués.
 *
 * @author Alexandre SBEGHEN
 */
public final class Village {
    private final Santa santa;
    private final double area;
    private double usedArea;
    private final int capacity;
    private Set<Building> buildings;

    /**
     * Crée un village.
     * <p>
     * Retient la superficie maximale et la capacité d'accueil,
     * crée le Père Noël, part d'une superficie occupée nulle
     * et d'un ensemble de bâtiments vide.
     *
     * @param area Superficie maximale du village, en mètres carrés.
     * @param capacity Capacité d'accueil maximale, en nombre de personnages.
     *
     * @throws IllegalArgumentException Si {@code area} est nulle, négative
     *         ou {@code NaN}, ou si {@code capacity} n'est pas strictement positive.
     */
    public Village(double area, int  capacity) {
        if (area <= 0 || Double.isNaN(area))
            throw new IllegalArgumentException("La superficie doit être strictement positive");
        if (capacity <= 0)
            throw new IllegalArgumentException("La capacité doit être strictement positive");

        this.santa = new Santa();
        this.area = area;
        this.usedArea = 0;
        this.capacity = capacity;
        this.buildings = new HashSet<>();
    }

    /**
     * Ajoute un personnage dans un bâtiment du village.
     * <p>
     * Le bâtiment doit déjà faire partie du village et pouvoir
     * accueillir ce personnage. Un personnage déjà présent,
     * ou une capacité d'accueil du village déjà atteinte, est refusé.
     *
     * @param character Le personnage à ajouter.
     * @param to Le bâtiment de destination.
     */
    public void addCharacter(Character character, Building to) {
        // TODO Refuser un argument null.
        // TODO Vérifier que to est un bâtiment du village
        // et qu'il peut accueillir des personnages.
        // TODO Refuser le personnage s'il est déjà dans un bâtiment,
        // ou si le nombre de personnages atteint capacity.
        // TODO Laisser le bâtiment appliquer sa propre règle d'accueil.
    }

    /**
     * Ajoute un bâtiment au village.
     * <p>
     * Son aire compte dans la superficie déjà occupée.
     * Un bâtiment qui ferait dépasser la superficie maximale est refusé,
     * de même qu'un second exemplaire d'un bâtiment unique.
     *
     * @param building Le bâtiment à ajouter.
     */
    public void addBuilding(Building building) {
        // TODO Refuser un argument null.
        // TODO Refuser le bâtiment si usedArea + son aire dépasse area.
        // TODO Refuser un second bâtiment unique déjà présent,
        // comme la maison du Père Noël ou la tour de l'horloge.
        // TODO L'ajouter à l'ensemble et augmenter usedArea de son aire.
    }

    /**
     * Compte les personnages présents dans le village.
     * <p>
     * Le décompte porte sur les occupants des bâtiments,
     * pas sur le nombre de bâtiments.
     *
     * @return Le nombre de personnages présents.
     */
    public int numberOfCharacters() {
        // TODO Additionner les occupants de chaque bâtiment
        // qui peut en accueillir.
        // TODO Retourner ce total à la place de 0.
        return 0;
    }

    /**
     * Donne les personnages présents dans le village.
     * <p>
     * Chaque personnage n'apparaît qu'une fois.
     * La collection rendue ne doit pas permettre de modifier
     * les occupants du village.
     *
     * @return L'ensemble des personnages présents.
     */
    public Set<Character> getCharacters() {
        // TODO Réunir les occupants de chaque bâtiment accueillant.
        // TODO Retourner une copie de cet ensemble, vide s'il n'y a
        // personne, jamais null.
        return null;
    }

    /**
     * Accède aux bâtiments du village.
     * <p>
     * Le diagramme prévoit deux opérations : {@code numberOfBuildings}
     * retourne leur nombre, {@code getBuildings} retourne leur ensemble.
     * Cette méthode porte le second nom et le type de retour du premier.
     *
     * @return Le nombre de bâtiments, d'après le type actuel.
     */
    public int getBuildings() {
        // TODO Séparer numberOfBuildings(): int et getBuildings(): Set<Building>.
        // TODO numberOfBuildings retourne la taille de l'ensemble des bâtiments.
        // TODO getBuildings retourne une copie de cet ensemble, jamais null.
        return 0;
    }

    /**
     * Affame un personnage choisi au hasard.
     * <p>
     * La faim augmente par {@code increaseHunger}, qui refuse un montant
     * qui n'est pas strictement positif. Le personnage modifié est retourné.
     *
     * @return Le personnage affamé.
     */
    public Character randomlyMakeACharacterHungrier() {
        // TODO Choisir un personnage présent au hasard.
        // TODO Appeler increaseHunger avec un montant strictement positif.
        // Le pas reste un choix d'équilibre.
        // TODO Retourner ce personnage.
        // TODO Sans personnage, personne ne peut être retourné :
        // trancher entre null et une exception.
        return null;
    }

    /**
     * Fatigue un personnage choisi au hasard.
     * <p>
     * La fatigue augmente par {@code increaseFatigue}, qui refuse un montant
     * qui n'est pas strictement positif. Le personnage modifié est retourné.
     *
     * @return Le personnage fatigué.
     */
    public Character randomlyMakeACharacterMoreTired() {
        // TODO Choisir un personnage présent au hasard.
        // TODO Appeler increaseFatigue avec un montant strictement positif.
        // Le pas reste un choix d'équilibre.
        // TODO Retourner ce personnage.
        // TODO Sans personnage, personne ne peut être retourné :
        // trancher entre null et une exception.
        return null;
    }

    /**
     * Salit un bâtiment choisi au hasard.
     * <p>
     * La propreté baisse d'un niveau par {@code toGetDirtier},
     * sans descendre sous le degré le plus sale.
     * Le bâtiment modifié est retourné.
     *
     * @return Le bâtiment sali.
     */
    public Building randomlyMakeABuildingDirtier() {
        // TODO Choisir un bâtiment du village au hasard.
        // TODO Appeler toGetDirtier sur ce bâtiment.
        // TODO Retourner ce bâtiment.
        // TODO Sans bâtiment, trancher entre null et une exception.
        // TODO Une réserve ne nécessite pas d'entretien :
        // décider si elle peut quand même être salie.
        return null;
    }

    /**
     * Augmente le stock d'une nourriture choisie au hasard.
     * <p>
     * La nourriture est prise dans une réserve du village.
     * Celle dont la quantité a augmenté est retournée.
     *
     * @return La nourriture dont le stock a augmenté.
     */
    public Food randomlyIncreaseFoodStock() {
        // TODO Choisir une réserve du village au hasard, puis une nourriture.
        // TODO Augmenter sa quantité. Pantry ne sait aujourd'hui que prélever :
        // l'ajout au stock doit exister avant cet appel.
        // TODO Retourner cette nourriture.
        // TODO Sans réserve, trancher entre null et une exception.
        return null;
    }

    /**
     * Examine un bâtiment.
     * <p>
     * Le village ne fait pas l'examen lui-même.
     * Il délègue au Père Noël l'affichage des caractéristiques
     * du bâtiment et de ses occupants.
     *
     * @param building Le bâtiment à examiner.
     *
     * @see Santa#checkup(Building)
     */
    public void checkup(Building building) {
        santa.checkup(building);
    }

    /**
     * Demande l'entretien d'un bâtiment.
     * <p>
     * Le village ne décide pas si le bâtiment peut être entretenu.
     * Il délègue cette demande au Père Noël.
     *
     * @param building Le bâtiment à entretenir.
     *
     * @see Santa#askForMaintenance(Building)
     */
    public void askForMaintenance(Building building) {
        santa.askForMaintenance(building);
    }

    /**
     * Transfère un personnage vers un autre bâtiment.
     * <p>
     * Le village ne déplace pas le personnage lui-même.
     * Il délègue le transfert au Père Noël, qui reste responsable
     * des règles d'accueil et du retrait depuis le bâtiment actuel.
     *
     * @param character Le personnage à transférer.
     * @param destination Le bâtiment de destination.
     *
     * @see Santa#transfer(Character, Building)
     */
    public void transfer(Character character, Building destination) {
        santa.transfer(character, destination);
    }

    /**
     * Point d'entrée du programme.
     * <p>
     * Moins de deux arguments : affiche le mode d'emploi et s'arrête.
     * Les arguments attendus sont :
     * <ul>
     *   <li>la superficie maximale, en mètres carrés ;</li>
     *   <li>la capacité d'accueil maximale.</li>
     * </ul>
     * Un texte qui n'est pas un nombre, ou un nombre négatif ou nul,
     * arrête le programme avec un message d'erreur.
     * Sinon, affiche le titre et crée le village.
     *
     * @param args Arguments de la ligne de commande.
     */
    public static void main(String[] args) {
        // Si aucun argument n'est entré
        if (args.length < 2) {
            System.out.println("Le village du Père Noël");
            System.out.println();
            System.out.printf(
                    "Usage : %s <superficie du village en m2> <capacité maximale d'habitants>%n",
                    System.getProperty("sun.java.command")
            );
            System.exit(0);
        }

        // Récupération de la superficie
        double area = 0;
        try {
            area = Double.parseDouble(args[0]);
            if (area <= 0)
                throw new NumberFormatException("La superficie doit être strictement positive");
        } catch (NumberFormatException e) {
            System.err.println("Veuillez entrer un nombre réel strictement positif pour la superficie");
            System.exit(1);
        }

        // Récupération de la capacité
        int capacity = 0;
        try {
            capacity = Integer.parseInt(args[1]);
            if (capacity <= 0)
                throw new NumberFormatException("La capacité doit être strictement positive");
        } catch (NumberFormatException e) {
            System.err.println("Veuillez entrer un nombre entier strictement positif pour la capacité");
            System.exit(1);
        }

        // Début de la simulation
        System.out.println("----------");
        System.out.println("Le village du Père Noël.");
        System.out.println("----------");

        // TODO La variable village n'est pas lue : SpotBugs la refuse.
        // La boucle de temps n'est pas encore écrite.
        Village village = new Village(area, capacity);
    }
}
