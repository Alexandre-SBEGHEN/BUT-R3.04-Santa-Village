package fr.univ_amu.iut.building.occupiable;

import fr.univ_amu.iut.character.Character;
import fr.univ_amu.iut.building.Building;

import java.util.HashSet;
import java.util.Set;

/**
 * Bâtiment occupable (<em>i.e.</em> qui peut accueillir des personnages).
 * <p>
 * Ce genre de bâtiment possède une capacité
 * d'accueil maximale, et un ensemble d'occupants.
 * <p>
 * Les occupants ont <strong>TOUS</strong>
 * pour classe mère {@code Character}.
 *
 * @see Character
 * @see Building
 *
 * @author Alexandre SBEGHEN et Kawthar la boss
 *
 * @param <Occupant> Type des personnages occupants.
 */
public abstract class OccupiableBuilding<Occupant extends Character> extends Building {
    private final int capacity;
    private final Set<Occupant> occupants;

    /**
     * Vérifie qu'une capacité est positive ou nulle.
     * <p>
     * L'appel se fait comme argument de {@code this(...)} :
     * l'exception part alors avant le constructeur de la superclasse.
     *
     * @param capacity Capacité à contrôler.
     * @return La capacité acceptée, identique à {@code capacity}.
     * @throws IllegalArgumentException Si {@code capacity} est négative.
     */
    private static int checkPositiveCapacity(int capacity) {
        if (capacity < 0)
            throw new IllegalArgumentException("La capacité maximale doit être positive ou nulle");
        return capacity;
    }

    /**
     * Crée un bâtiment occupable.
     * <p>
     * Délègue au constructeur privé après avoir contrôlé la capacité.
     * Une capacité négative est refusée.
     *
     * @param open Le bâtiment est-il à ciel ouvert ?
     * @param area Superficie (en mètre carré) du bâtiment.
     * @param capacity Capacité maximale du bâtiment.
     * @throws IllegalArgumentException Si {@code capacity} est négative.
     */
    public OccupiableBuilding(boolean open, double area, int capacity) {
        this(open, area, capacity, checkPositiveCapacity(capacity));
    }

    /**
     * Initialise les champs du bâtiment.
     * <p>
     * N'effectue aucun contrôle et ne lance pas d'exception.
     * La capacité a déjà été acceptée.
     *
     * @param open Le bâtiment est-il à ciel ouvert ?
     * @param area Superficie (en mètre carré) du bâtiment.
     * @param capacity Capacité demandée par l'appelant.
     * @param checked Capacité acceptée par {@link #checkPositiveCapacity(int)}.
     */
    private OccupiableBuilding(boolean open, double area, int capacity, int checked) {
        super(open, area);
        this.capacity = capacity;
        this.occupants = new HashSet<>();
    }

    /**
     * Permet d'obtenir la capacité maximale
     * du bâtiment.
     *
     * @return La capacité maximale.
     */
    public int getCapacity() {
        return capacity;
    }

    /**
     * Permet d'obtenir une copie immuable
     * de l'ensemble des occupants.
     *
     * @return L'ensemble des occupants.
     */
    public Set<Occupant> getOccupants() {
        return Set.copyOf(this.occupants);
    }

    /**
     * Permet d'obtenir le nombre
     * actuel d'occupants.
     *
     * @return Le nombre actuel d'occupants
     */
    public int numberOfOccupants() {
        return this.occupants.size();
    }

    /**
     * Accueille un personnage.
     * <p>
     * Le comportement reste à définir
     * pour chaque bâtiment concret,
     * car chacun a sa propre manière
     * d'accueillir des personnages.
     *
     * @param character Personnage à accueillir
     */
    public abstract void welcome(Occupant character);

    /**
     * Ajoute un occupant au bâtiment si sa capacité le permet.
     *
     * @param occupant Personnage à ajouter.
     * @throws IllegalStateException Si le bâtiment est plein.
     */
    protected void addOccupant(Occupant occupant) {
        if(this.occupants.contains(occupant)) {
            return;
        }
        if (this.occupants.size() >= this.capacity) {
            throw new IllegalStateException("Le bâtiment est plein.");
        }
        this.occupants.add(occupant);
    }
}
