package fr.univ_amu.iut.character.creature.lycanthrope.colony;

/**
 * Rang de domination d'un lycanthrope dans sa meute.
 * <p>
 * L'ordre de déclaration est l'ordre de domination. {@code ALPHA} est le
 * premier et domine tous les suivants. {@code OMEGA} est le dernier.
 * Plusieurs lycanthropes peuvent porter le même rang. Un solitaire n'a pas
 * de rang : l'absence se représente par {@code null} sur le lycanthrope,
 * pas par une constante de plus.
 *
 * @author Alexandre SBEGHEN
 */
public enum DominanceRank {
    /** Rang α, le plus haut. */
    ALPHA("Alpha"),
    /** Rang β. */
    BETA("Beta"),
    /** Rang γ. */
    GAMMA("Gamma"),
    /** Rang δ. */
    DELTA("Delta"),
    /** Rang ε. */
    EPSILON("Epsilon"),
    /** Rang ζ. */
    ZETA("Zeta"),
    /** Rang η. */
    ETA("Eta"),
    /** Rang θ. */
    THETA("Theta"),
    /** Rang ι. */
    IOTA("Iota"),
    /** Rang κ. */
    KAPPA("Kappa"),
    /** Rang λ. */
    LAMBDA("Lambda"),
    /** Rang μ. */
    MU("Mu"),
    /** Rang ν. */
    NU("Nu"),
    /** Rang ξ. */
    XI("Xi"),
    /** Rang ο. */
    OMICRON("Omicron"),
    /** Rang π. */
    PI("Pi"),
    /** Rang ρ. */
    RHO("Rho"),
    /** Rang σ. */
    SIGMA("Sigma"),
    /** Rang τ. */
    TAU("Tau"),
    /** Rang υ. */
    UPSILON("Upsilon"),
    /** Rang φ. */
    PHI("Phi"),
    /** Rang χ. */
    CHI("Chi"),
    /** Rang ψ. */
    PSI("Psi"),
    /** Rang ω, le plus bas. */
    OMEGA("Omega");

    private String name;

    /**
     * Le constructeur de la classe.
     *
     * @param name Le nom affichable du rang.
     */
    DominanceRank(String name) {
        this.name = name;
    }

    /**
     * Permet d'obtenir le nom affichable du rang.
     *
     * @return Le nom affichable du rang.
     */
    public String getName() {
        return name;
    }
}
