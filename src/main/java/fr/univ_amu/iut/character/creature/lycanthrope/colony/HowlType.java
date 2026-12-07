package fr.univ_amu.iut.character.creature.lycanthrope.colony;

/**
 * Représente les différents types de hurlements émis par les lycanthropes.
 *
 * @author Kawthar CHAIB EDDOUR.
 */
public enum HowlType {
    /** Hurlement exprimant l'appartenance à une meute. */
    MEMBERSHIP("Appartenance"),
    /** Hurlement émis lorsqu'un lycanthrope tente de dominer un autre. */
    DOMINATION("Domination"),
    /** Hurlement émis en réponse à une domination. */
    SUBMISSION("Soumission"),
    /** Hurlement émis en réponse à une domination ou envers un oméga. */
    AGGRESSION("Agression");

    private String name;

    /**
     * Construit un type de hurlement.
     *
     * @param name Le nom affichable du type de hurlement.
     */
    HowlType(String name) {
        this.name = name;
    }

    /**
     * Retourne le nom affichable du type de hurlement en français.
     *
     * @return Le nom affichable du type de hurlement.
     */
    public String getName() {
        return name;
    }
}
