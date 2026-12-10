package fr.univ_amu.iut.simulation;

import fr.univ_amu.iut.building.Cleanliness;
import fr.univ_amu.iut.building.PlayArea;
import fr.univ_amu.iut.building.UniqueBuilding;
import fr.univ_amu.iut.building.occupiable.Dormitory;
import fr.univ_amu.iut.building.occupiable.OccupiableBuilding;
import fr.univ_amu.iut.building.unoccupiable.Pantry;
import fr.univ_amu.iut.character.Sex;
import fr.univ_amu.iut.character.humanoid.Visitor;
import fr.univ_amu.iut.food.Food;
import fr.univ_amu.iut.time.Time;
import fr.univ_amu.iut.time.TimeStamp;

import java.nio.charset.StandardCharsets;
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
    private final Set<Building> buildings;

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
     * Un bâtiment absent, déjà présent, qui ferait dépasser
     * la superficie maximale, ou un second exemplaire
     * d'un bâtiment unique, est refusé.
     *
     * @param building Le bâtiment à ajouter.
     * @throws IllegalArgumentException Si {@code building} est absent.
     * @throws IllegalStateException Si le bâtiment est déjà dans le village,
     *         si un bâtiment unique de la même classe est déjà présent,
     *         ou si son aire ferait dépasser la superficie maximale.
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
     * Affiche l'écran d'accueil avant la partie.
     * <p>
     * La neige défile, puis le titre et les effectifs du village
     * restent affichés un instant.
     * <p>
     * L'affichage a été réalisé par Grok.
     *
     * @param village Le village qui va être joué.
     */
    private static void showSplash(Village village) {
        String red = "\033[38;5;197m";
        String green = "\033[38;5;34m";
        String gold = "\033[38;5;220m";
        String wood = "\033[38;5;136m";
        String ice = "\033[38;5;159m";
        String white = "\033[1;97m";
        String reset = "\033[0m";
        String[] house = {
                red + "                         *",
                red + "                        /_\\",
                green + "                     . /___\\ .",
                green + "                      /_____\\",
                wood + "                   __/   | |   \\__",
                wood + "                 _|     _|_|_     |_",
                gold + "                | |   |       |   | |",
                gold + "                | |___|  NOËL |___| |",
                wood + "                |_____|_______|_____|",
                wood + "                   ||    ___    ||"
        };

        System.out.print("\033[?25l");
        try {
            for (int frame = 0; frame < 12; frame++) {
                clearScreen();
                System.out.print(snowSky(ice, reset, frame));
                for (String line : house)
                    System.out.printf("%s%s%n", line, reset);
                System.out.println(white + "                 LE VILLAGE DU PÈRE NOËL" + reset);
                System.out.println(gold + "              La nuit tombe. Le froid vous attend." + reset);
                System.out.println();
                System.out.printf(
                        "               %s%d bâtiments%s    ·    %s%d personnages%s%n",
                        gold, village.numberOfBuildings(), reset,
                        white, village.numberOfCharacters(), reset);
                System.out.flush();
                Thread.sleep(frame < 11 ? 140 : 1960);
            }
        } catch (InterruptedException _) {
            Thread.currentThread().interrupt();
        } finally {
            System.out.print("\033[?25h");
            System.out.flush();
        }
    }

    /**
     * Dessine un ciel où la neige avance d'une image à l'autre.
     *
     * @param ice La couleur des flocons.
     * @param reset Le code qui annule la couleur.
     * @param frame Le numéro de l'image.
     * @return Les lignes du ciel, colorées.
     */
    private static String snowSky(String ice, String reset, int frame) {
        StringBuilder sky = new StringBuilder();
        for (int row = 0; row < 4; row++) {
            StringBuilder line = new StringBuilder(" ".repeat(56));
            for (int flake = 0; flake < 8; flake++) {
                int column = Math.floorMod(flake * 7 + frame * (row + 1) + row * 3, 56);
                line.setCharAt(column, (flake + row) % 2 == 0 ? '*' : '.');
            }
            sky.append(ice).append(line).append(reset).append('\n');
        }
        return sky.toString();
    }

    /**
     * Fait un clear de l'écran.
     * <p>
     * Place le curseur en haut à gauche,
     * puis vide le flux de sortie.
     */
    private static void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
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
     * Un texte qui n'est pas un nombre, un nombre négatif ou nul,
     * ou une superficie {@code NaN}, arrête le programme avec un message d'erreur.
     * Sinon, affiche le titre, crée un village avec un dortoir
     * et deux visiteuses, puis enchaîne des tours de faim et de fatigue
     * jusqu'à ce que l'utilisateur quitte.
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

        // Création du village, des personnages et bâtiments
        double area = readArea(args[0]);
        int capacity = readCapacity(args[1]);
        Village village = new Village(area, capacity);

        int numberOfBuildings = 3;
        Dormitory dormitory = new Dormitory(area / numberOfBuildings, 2, Sex.FEMALE);
        Pantry pantry = new Pantry(area / numberOfBuildings, 5);
        PlayArea playArea = new PlayArea(area / numberOfBuildings, 10);
        village.addBuilding(dormitory);
        village.addBuilding(pantry);
        village.addBuilding(playArea);

        Visitor kawthar = new Visitor("Kawthar", Sex.FEMALE, 20);
        Visitor manal = new Visitor("Manal", Sex.FEMALE, 19);
        village.addCharacter(kawthar, dormitory);
        village.addCharacter(manal, dormitory);

        // Début de la simulation
        showSplash(village);

        // Boucle
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8);
        int actions = 0;
        while (true) {
            // Vider le flux de sortie
            clearScreen();

            // Statistiques du tour actuel
            /*
            System.out.println("--------------------");
            System.out.println(bold("Tour " + turn));
            if (hungrier != null)
                System.out.printf("%s a plus faim.%n", hungrier.getName());
            if (moreTired != null)
                System.out.printf("%s est plus fatigué%s.%n",
                        moreTired.getName(),
                        moreTired.getSex() == Sex.FEMALE ? "e" : "");
             */

            // Liste des personnages
            System.out.println("--------------------");
            System.out.println(bold("Personnages"));
            for (Character character : village.getCharacters())
                System.out.printf(
                        "%-12s satiété %4.2f    énergie %4.2f%n",
                        character.getName(),
                        character.getSatiation(),
                        character.getEnergy());

            // Liste des bâtiments
            List<Building> buildings = new ArrayList<>(village.getBuildings());
            buildings.sort(Comparator.comparing(Village::buildingLabel));
            System.out.println("--------------------");
            System.out.println(bold("Bâtiments"));
            for (Building building : buildings) {
                System.out.printf(Locale.FRANCE,
                        "%-12s %6.0f m2    %s%n",
                        buildingLabel(building),
                        building.getArea(),
                        building.getCleanliness().getName());
                if (building instanceof Pantry stocked) {
                    Map<Food, Integer> stock = stocked.getStock();
                    for (Food food : Food.values())
                        System.out.printf("    %-16s %d%n", food.getName(), stock.get(food));
                }
            }

            TimeStamp now = Time.get().getTimeStamp();
            showChoices(now, actions);
            String input = scanner.nextLine().trim();
            switch (input) {
                case "q" -> {
                    return;
                }
                case "1" -> {
                    Building chosen = chooseBuilding(village, scanner);
                    if (chosen == null)
                        break;

                    int remaining = spend(actions);
                    if (remaining == actions) {
                        System.out.println("Pas assez d'actions.");
                        try {
                            Thread.sleep(3500);
                        }  catch (InterruptedException _) {}
                        break;
                    }
                    actions = remaining;
                    village.checkup(chosen);
                    scanner.nextLine();
                }
                case "2" -> {
                    Building chosen = chooseBuilding(village, scanner);
                    if (chosen == null || chosen.getCleanliness() == Cleanliness.GOOD)
                        break;

                    int remaining = spend(actions);
                    if (remaining == actions) {
                        System.out.println("Pas assez d'actions.");
                        try {
                            Thread.sleep(3500);
                        }  catch (InterruptedException _) {}
                        break;
                    }
                    actions = remaining;
                    village.askForMaintenance(chosen);
                    scanner.nextLine();
                }
                case "3" -> actions = waitHours(village, actions, readHours(scanner));
                default -> actions = passHour(village, actions);
            }
        }
    }

    /**
     * Fait passer une heure dans le village.
     * <p>
     * Le village évolue, le Père Noël gagne des actions,
     * puis {@link Time#waitFor(int, int)} avance l'horloge d'une heure.
     *
     * @param village Le village qui évolue.
     * @param actions Le nombre d'actions avant cette heure.
     * @return Le nombre d'actions après cette heure.
     */
    private static int passHour(Village village, int actions) {
        village.randomlyMakeACharacterHungrier();
        village.randomlyMakeACharacterMoreTired();
        village.randomlyMakeABuildingDirtier();
        village.randomlyIncreaseFoodStock();

        actions = Math.min(actions + 3, 72);
        Time.get().waitFor(0, 1);
        return actions;
    }

    /**
     * Fait passer plusieurs heures d'affilée.
     * <p>
     * Chaque heure est une {@link #passHour(Village, int)}.
     * Une durée négative ou nulle ne change rien.
     *
     * @param village Le village qui évolue.
     * @param actions Le nombre d'actions avant l'attente.
     * @param hours Le nombre d'heures à attendre.
     * @return Le nombre d'actions après l'attente.
     */
    private static int waitHours(Village village, int actions, int hours) {
        if (hours <= 0)
            return actions;
        for (int i = 0; i < hours; i++)
            actions = passHour(village, actions);
        return actions;
    }

    /**
     * Dépense une action du Père Noël.
     * <p>
     * Sans action disponible, le nombre renvoyé est inchangé.
     *
     * @param actions Le nombre d'actions avant la dépense.
     * @return Le nombre d'actions après la dépense.
     */
    private static int spend(int actions) {
        return Math.max(actions - 1, 0);
    }

    /**
     * Affiche le menu des actions du Père Noël.
     * <p>
     * Le jour, l'heure et le stock d'actions sont rappelés
     * au-dessus des choix.
     * <p>
     * L'affichage a été réalisé par Grok.
     *
     * @param now L'instant affiché.
     * @param actions Le nombre d'actions disponibles.
     */
    private static void showChoices(TimeStamp now, int actions) {
        String gold = "\033[38;5;220m";
        String white = "\033[1;97m";
        String ice = "\033[38;5;159m";
        String red = "\033[38;5;197m";
        String reset = "\033[0m";
        System.out.println(ice + "--------------------------------------------------------" + reset);
        System.out.printf(
                gold + "  Jour %d    ·    %02dh    ·    %d actions" + reset + "%n",
                now.day(), now.hour(), actions);
        System.out.println(ice + "--------------------------------------------------------" + reset);
        System.out.println(white + "  1" + reset + "  Examiner un bâtiment");
        System.out.println(white + "  2" + reset + "  Entretenir un bâtiment");
        System.out.println(white + "  3" + reset + "  Attendre des heures");
        System.out.println(red + "  q" + reset + "  Quitter la nuit");
        System.out.println();
        System.out.println(ice + "  Entrée passe une heure sans dépenser d'action" + reset);
        System.out.print(gold + "  Choix : " + reset);
    }

    /**
     * Demande le bâtiment visé par une action.
     * <p>
     * Les bâtiments sont proposés numérotés. Un choix illisible
     * ou hors liste ne désigne aucun bâtiment.
     * <p>
     * L'affichage a été réalisé par Grok.
     *
     * @param village Le village dont on liste les bâtiments.
     * @param scanner La lecture de la réponse.
     * @return Le bâtiment choisi, ou {@code null} si le choix est refusé.
     */
    private static Building chooseBuilding(Village village, Scanner scanner) {
        String gold = "\033[38;5;220m";
        String white = "\033[1;97m";
        String ice = "\033[38;5;159m";
        String reset = "\033[0m";
        clearScreen();

        List<Building> buildings = new ArrayList<>(village.getBuildings());
        buildings.sort(Comparator.comparing(Village::buildingLabel));
        System.out.println(ice + "--------------------------------------------------------" + reset);
        System.out.println(white + "  CHOISIR UN BÂTIMENT" + reset);
        System.out.println(ice + "--------------------------------------------------------" + reset);
        for (int i = 0; i < buildings.size(); ++i) {
            Building building = buildings.get(i);
            System.out.printf(Locale.FRANCE,
                    "  %s%d%s  %-12s %6.0f m2    %s%n",
                    gold, i + 1, reset,
                    buildingLabel(building),
                    building.getArea(),
                    building.getCleanliness().getName());
        }
        System.out.println();
        System.out.print(gold + "  Choix : " + reset);
        try {
            int index = Integer.parseInt(scanner.nextLine().trim());
            return buildings.get(index - 1);
        } catch (NumberFormatException | IndexOutOfBoundsException _) {
            return null;
        }
    }

    /**
     * Lit un nombre d'heures à attendre.
     * <p>
     * Un texte illisible, ou une valeur qui n'est pas strictement positive,
     * ne fait attendre aucune heure.
     *
     * @param scanner La lecture de la réponse.
     * @return Le nombre d'heures, ou {@code 0} si la réponse est refusée.
     */
    private static int readHours(Scanner scanner) {
        System.out.print("Entrez un nombre d'heures à attendre : ");
        try {
            return Math.max(Integer.parseInt(scanner.nextLine().trim()), 0);
        } catch (NumberFormatException _) {
            return 0;
        }
    }

    /**
     * Met un texte en gras pour un terminal ANSI.
     * <p>
     * Le gras est annulé à la fin du texte.
     *
     * @param text Le texte à mettre en gras.
     * @return Le texte entouré des codes de gras.
     */
    private static String bold(String text) {
        return "\033[1m" + text + "\033[0m";
    }

    /**
     * Donne le nom affiché d'un bâtiment.
     *
     * @param building Le bâtiment à nommer.
     * @return Le nom affiché.
     */
    private static String buildingLabel(Building building) {
        return switch (building) {
            case Dormitory _ -> "Dortoir";
            case Pantry _ -> "Réserve";
            default -> building.getClass().getSimpleName();
        };
    }

    /**
     * Lit une superficie strictement positive.
     * <p>
     * Un texte qui n'est pas un nombre réel, une valeur négative ou nulle,
     * ou {@code NaN}, arrête le programme.
     *
     * @param text Le texte qui contient la superficie.
     * @return La superficie lue.
     */
    private static double readArea(String text) {
        try {
            double area = Double.parseDouble(text);
            if (area <= 0 || Double.isNaN(area))
                throw new IllegalArgumentException("La superficie doit être strictement positive");
            return area;
        } catch (IllegalArgumentException e) {
            System.err.println("Veuillez entrer un nombre réel strictement positif pour la superficie");
            System.exit(1);
            return 0;
        }
    }

    /**
     * Lit une capacité d'accueil strictement positive.
     * <p>
     * Un texte qui n'est pas un nombre entier, ou une valeur négative ou nulle,
     * arrête le programme.
     *
     * @param text Le texte qui contient la capacité.
     * @return La capacité lue.
     */
    private static int readCapacity(String text) {
        try {
            int capacity = Integer.parseInt(text);
            if (capacity <= 0)
                throw new IllegalArgumentException("La capacité doit être strictement positive");
            return capacity;
        } catch (IllegalArgumentException e) {
            System.err.println("Veuillez entrer un nombre entier strictement positif pour la capacité");
            System.exit(1);
            return 0;
        }
    }
}
