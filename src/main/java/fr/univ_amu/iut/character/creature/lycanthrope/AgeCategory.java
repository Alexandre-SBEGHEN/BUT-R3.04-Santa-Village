package fr.univ_amu.iut.character.creature.lycanthrope;

/**
 * Représente les différentes catégories d'âge d'un lycanthrope.
 *
 * @author Kawthar CHAIB EDDOUR.
 */
public enum AgeCategory {
    /** La catégorie des jeunes. */
    YOUNG("jeune"),
    /** La catégorie des adultes. */
    ADULT("adulte"),
    /** La catégorie des lycanthropes âgés. */
    OLD("vieux")
    ;

    private final String name;
    /**
     * Construit une catégorie d'âge, avec son nom.
     *
     * @param name Le nom de la catégorie.
     */
    AgeCategory(String name) {
        this.name = name;
    }

    /**
     * Retourne le nom de la catégorie d'âge.
     *
     * @return Le nom de la catégorie en français.
     */
    public String getName() {
        return name;
    }
}
