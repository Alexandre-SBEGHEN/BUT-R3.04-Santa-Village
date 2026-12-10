package fr.univ_amu.iut.simulation;

import fr.univ_amu.iut.building.UniqueBuilding;
import fr.univ_amu.iut.building.occupiable.OccupiableBuilding;
import fr.univ_amu.iut.building.unoccupiable.Pantry;
import fr.univ_amu.iut.food.Food;

import java.util.*;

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
    private final Random random;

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

        this.random = new Random();

        this.santa = new Santa();
        this.area = area;
        this.usedArea = 0;
        this.capacity = capacity;
        this.buildings = new HashSet<>();
    }

    /**
     * Indique si un personnage est déjà logé dans le village.
     * <p>
     * Il l'est dès qu'il est l'occupant d'un bâtiment du village.
     *
     * @param character Le personnage à chercher.
     * @return {@code true} si ce personnage occupe déjà un bâtiment.
     */
    private boolean isHoused(Character character) {
        for (Building b : this.buildings)
            // occupiable est le même bâtiment, seulement s'il peut accueillir.
            // Un bâtiment quelconque n'a pas d'occupants.
            if (b instanceof OccupiableBuilding<?> occupiable
                    && occupiable.getOccupants().contains(character))
                    return true;
        return false;
    }

    /**
     * Ajoute un personnage dans un bâtiment du village.
     * <p>
     * Le personnage et le bâtiment partagent le même type d'occupant.
     * Le bâtiment doit déjà faire partie du village.
     * Un personnage déjà logé, un bâtiment qui n'accueille personne,
     * ou une capacité d'accueil du village déjà atteinte, est refusé.
     * La règle propre au bâtiment est ensuite déléguée à {@code welcome}.
     *
     * @param <Occupant> Type d'occupant accepté par le bâtiment.
     * @param character Le personnage à ajouter.
     * @param to Le bâtiment de destination.
     * @throws IllegalArgumentException Si {@code character} ou {@code to} est absent,
     *         ou si {@code to} n'appartient pas au village.
     * @throws IllegalStateException Si le bâtiment n'accueille personne,
     *         si le personnage est déjà logé,
     *         ou si la capacité d'accueil du village est atteinte.
     */
    public <Occupant extends Character> void addCharacter(Occupant character, OccupiableBuilding<Occupant> to) {
        // Refuser un personnage null
        if (character == null)
            throw new IllegalArgumentException("Le personnage à ajouter est obligatoire");

        // Vérifier que to est présent et est un bâtiment du village
        if (to == null)
            throw new IllegalArgumentException("Le bâtiment de destination est obligatoire");
        if (!this.buildings.contains(to))
            throw new IllegalArgumentException("Le bâtiment de destination n'appartient pas au village");

        // et qu'il peut accueillir des personnages
        if (to.getCapacity() == 0)
            throw new IllegalStateException("Le bâtiment n'accueille personne");

        // Refuser le personnage s'il est déjà dans un bâtiment
        if (isHoused(character))
            throw new IllegalStateException("Le personnage est déjà dans un bâtiment");
        // ou si le nombre de personnages atteint la capacité du village
        if (numberOfCharacters() >= this.capacity)
            throw new IllegalStateException("La capacité d'accueil du village est atteinte");

        // Laisser le bâtiment appliquer sa propre règle d'accueil
        to.welcome(character);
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
        // Refuser un argument null
        if (building == null)
            throw new IllegalArgumentException("Le bâtiment à ajouter est obligatoire");

        // Refuser un bâtiment s'il est déjà présent
        if (this.buildings.contains(building))
            throw new IllegalStateException("Le bâtiment est déjà dans le village");

        // Refuser un second bâtiment unique déjà présent
        // comme la maison du Père Noël ou la tour de l'horloge
        if (building instanceof UniqueBuilding)
            for (Building alreadyThere : this.buildings)
                if (alreadyThere.getClass() == building.getClass())
                    throw new IllegalStateException("Un bâtiment de ce type est déjà présent");

        // Refuser le bâtiment si usedArea + son aire dépasse area
        if (this.usedArea + building.getArea() > this.area)
            throw new IllegalStateException("Plus de place dans le village pour un nouveau bâtiment");

        // L'ajouter à l'ensemble et augmenter usedArea de son aire
        this.buildings.add(building);
        this.usedArea += building.getArea();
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
        int count = 0;
        for (Building building : this.buildings)
            if (building instanceof OccupiableBuilding<?> occupiable)
                count += occupiable.numberOfOccupants();
        return count;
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
        // Réunir les occupants de chaque bâtiment accueillant
        HashSet<Character> characters = new HashSet<>();
        for (Building building : this.buildings)
            if (building instanceof OccupiableBuilding<?> occupiable)
                characters.addAll(occupiable.getOccupants());
        return Set.copyOf(characters);
    }

    /**
     * Compte les bâtiments du village.
     * <p>
     * Le décompte porte sur tous les bâtiments,
     * qu'ils accueillent des personnages ou non.
     *
     * @return Le nombre de bâtiments.
     */
    public int numberOfBuildings() {
        return buildings.size();
    }

    /**
     * Donne les bâtiments du village.
     * <p>
     * La collection rendue est une copie de l'ensemble.
     * Elle est vide s'il n'y a aucun bâtiment, et jamais {@code null}.
     * La modifier ne change pas les bâtiments du village.
     *
     * @return L'ensemble des bâtiments du village.
     */
    public Set<Building> getBuildings() {
        return Set.copyOf(buildings);
    }

    /**
     * Choisit un personnage présent au hasard.
     * <p>
     * S'il n'y a aucun personnage, la méthode retourne {@code null}.
     *
     * @return Un personnage du village, ou {@code null} si le village est vide.
     */
    private Character getRandomCharacter() {
        List<Character> characters = new ArrayList<>(getCharacters());
        if (characters.isEmpty())
            return null;

        return characters.get(random.nextInt(characters.size()));
    }

    /**
     * Affame un personnage choisi au hasard.
     * <p>
     * La faim augmente de {@code 0.1} par {@code increaseHunger},
     * qui refuse un montant qui n'est pas strictement positif.
     * Le personnage modifié est retourné.
     * S'il n'y a aucun personnage, la méthode retourne {@code null}.
     *
     * @return Le personnage affamé, ou {@code null} si le village est vide.
     */
    public Character randomlyMakeACharacterHungrier() {
        // Choisir un personnage présent au hasard
        // Retourner null si aucun n'est présent dans le village
        Character randomCharacter = getRandomCharacter();
        if (randomCharacter == null)
            return null;
        randomCharacter.increaseHunger(0.1);

        return randomCharacter;
    }

    /**
     * Fatigue un personnage choisi au hasard.
     * <p>
     * La fatigue augmente de {@code 0.1} par {@code increaseFatigue},
     * qui refuse un montant qui n'est pas strictement positif.
     * Le personnage modifié est retourné.
     * S'il n'y a aucun personnage, la méthode retourne {@code null}.
     *
     * @return Le personnage fatigué, ou {@code null} si le village est vide.
     */
    public Character randomlyMakeACharacterMoreTired() {
        // Choisir un personnage présent au hasard.
        Character randomCharacter = getRandomCharacter();
        if (randomCharacter == null)
            return null;
        randomCharacter.increaseFatigue(0.1);

        return randomCharacter;
    }

    /**
     * Choisit un bâtiment du village au hasard, en écartant les réserves.
     * <p>
     * Une réserve n'a pas d'entretien. S'il ne reste aucun autre bâtiment,
     * la méthode retourne {@code null}.
     *
     * @return Un bâtiment du village, autre qu'une réserve,
     *         ou {@code null} s'il n'en reste aucun.
     */
    private Building getRandomBuildingExcludingPantries() {
        List<Building> buildings = new ArrayList<>(this.buildings);
        buildings.removeIf(building -> building instanceof Pantry);
        if (buildings.isEmpty())
            return null;

        return buildings.get(random.nextInt(buildings.size()));
    }

    /**
     * Salit un bâtiment choisi au hasard, autre qu'une réserve.
     * <p>
     * La propreté baisse d'un niveau par {@code toGetDirtier},
     * sans descendre sous le degré le plus sale.
     * Le bâtiment modifié est retourné.
     * S'il ne reste aucun bâtiment à salir, la méthode retourne {@code null}.
     *
     * @return Le bâtiment sali, ou {@code null} s'il n'y en a aucun.
     */
    public Building randomlyMakeABuildingDirtier() {
        // Choisir un bâtiment du village au hasard.
        Building randomBuilding = getRandomBuildingExcludingPantries();
        if (randomBuilding == null)
            return null;

        randomBuilding.toGetDirtier();

        return randomBuilding;
    }

    /**
     * Choisit une réserve du village au hasard.
     * <p>
     * S'il n'y a aucune réserve, la méthode retourne {@code null}.
     *
     * @return Une réserve du village, ou {@code null} s'il n'y en a aucune.
     */
    private Pantry getRandomPantry() {
        List<Pantry> pantries = new ArrayList<>();
        for (Building building : this.buildings)
            if (building instanceof Pantry pantry)
                pantries.add(pantry);
        if (pantries.isEmpty())
            return null;

        return pantries.get(random.nextInt(pantries.size()));
    }

    /**
     * Augmente le stock d'une nourriture choisie au hasard.
     * <p>
     * La nourriture est prise dans une réserve du village.
     * La quantité ajoutée est un entier de {@code 1} à {@code 5}.
     * La méthode retourne une copie immuable qui associe
     * cette nourriture à la quantité ajoutée.
     * S'il n'y a aucune réserve, la méthode retourne {@code null}.
     *
     * @return La nourriture ajoutée et sa quantité,
     *         ou {@code null} s'il n'y a aucune réserve.
     */
    public Map<Food, Integer> randomlyIncreaseFoodStock() {
        // Choisir une réserve du village au hasard, puis une nourriture
        Pantry pantry = getRandomPantry();
        if (pantry == null)
            return null;

        Food[] foods = Food.values();
        Food food = foods[random.nextInt(foods.length)];
        int amountToAdd = random.nextInt(5) + 1; // + 1 car random.nextInt ∈ [0, 4]

        pantry.add(food, amountToAdd);

        Map<Food, Integer> addedFood = new HashMap<>();
        addedFood.put(food, amountToAdd);
        return Map.copyOf(addedFood);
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

        // La boucle de temps n'est pas encore écrite.
        // TODO Faire le village et créer la boucle de temps.
    }
}
