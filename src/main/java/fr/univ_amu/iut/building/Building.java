package fr.univ_amu.iut.building;

/**
 * Bâtiment quelconque.
 * <p>
 * Un bâtiment est fermé/ouvert, possède
 * une superficie (en mètres carrés) et un
 * niveau de propreté.
 * <p>
 * Lors de sa création, un bâtiment est propre
 * par défaut.
 *
 * @author Alexandre SBEGHEN
 */
public abstract class Building {
    private final boolean open;
    private final double area;
    private Cleanliness cleanliness;

    /**
     * Vérifie qu'une aire est strictement positive.
     * <p>
     * L'appel se fait comme argument de {@code this(...)} :
     * l'exception part alors avant le constructeur de la superclasse.
     *
     * @param area Aire à contrôler.
     * @return L'aire acceptée, identique à {@code area}.
     * @throws IllegalArgumentException Si {@code area} n'est pas strictement positive.
     */
    private static double checkStrictlyPositiveArea(double area) {
        if (area <= 0 || Double.isNaN(area))
            throw new IllegalArgumentException("La superficie doit être strictement positive");
        return area;
    }

    /**
     * Crée un bâtiment.
     * <p>
     * Délègue au constructeur privé après avoir contrôlé l'aire.
     * Une aire qui n'est pas strictement positive est refusée.
     *
     * @param open Le bâtiment est-il à ciel ouvert ?
     * @param area Superficie (en mètre carré) du bâtiment.
     * @throws IllegalArgumentException Si {@code area} n'est pas strictement positive.
     */
    public Building(boolean open, double area) {
        this(open, area, checkStrictlyPositiveArea(area));
    }

    /**
     * Initialise les champs du bâtiment.
     * <p>
     * N'effectue aucun contrôle et ne lance pas d'exception.
     * L'aire a déjà été acceptée. Le bâtiment est propre.
     *
     * @param open Le bâtiment est-il à ciel ouvert ?
     * @param area Aire demandée par l'appelant.
     * @param checked Aire acceptée par {@link #checkStrictlyPositiveArea(double)}.
     */
    private Building(boolean open, double area, double checked) {
        this.open = open;
        this.area = checked;
        this.cleanliness = Cleanliness.GOOD;
    }

    /**
     * Permet de savoir si le bâtiment est ouvert.
     *
     * @return Le bâtiment est-il à ciel ouvert ?
     */
    public boolean isOpen() {
        return open;
    }

    /**
     * Permet d'obtenir la superficie d'un bâtiment.
     *
     * @return Superficie du bâtiment.
     */
    public double getArea() {
        return area;
    }

    /**
     * Permet d'obtenir le niveau de propreté du bâtiment.
     *
     * @return Le niveau de propreté du bâtiment.
     */
    public Cleanliness getCleanliness() {
        return cleanliness;
    }

    /**
     * Rend un bâtiment un peu plus sale.
     * <p>
     * Une fois la méthode appelée, le bâtiment
     * voit son niveau de propreté baisser de 1
     * niveau vers le bas, jusqu'à arriver au
     * degré le plus sale.
     */
    public void toGetDirtier() {
        if (this.cleanliness == Cleanliness.BAD)
            return;

        this.cleanliness = Cleanliness.values()[this.cleanliness.ordinal() - 1];
    }

    /**
     * Effectue l'entretien du bâtiment.
     * <p>
     * Le bâtiment retrouve son niveau de propreté maximal.
     *
     * @throws IllegalStateException Si le bâtiment est déjà propre.
     */
    public void maintain() {
        if (this.cleanliness != Cleanliness.BAD) {
            throw new IllegalStateException(
                    "Le bâtiment doit être sale pour être entretenu."
            );
        }
        this.cleanliness = Cleanliness.GOOD;
    }
}
