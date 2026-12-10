package fr.univ_amu.iut.character.creature.lycanthrope;

import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import fr.univ_amu.iut.character.FantasticBeing;
import fr.univ_amu.iut.character.Sex;
import fr.univ_amu.iut.character.creature.Creature;
import fr.univ_amu.iut.character.creature.lycanthrope.colony.DominanceRank;
import fr.univ_amu.iut.character.creature.lycanthrope.colony.Howl;
import fr.univ_amu.iut.character.creature.lycanthrope.colony.HowlType;
import fr.univ_amu.iut.character.creature.lycanthrope.colony.Pack;


/**
 * Représente un lycanthrope dans le jeu.
 * <p>
 * Cette classe hérite de Creature et implémente
 * l'interface FantasticBeing.
 * Un lycanthrope peut devenir fantastique.
 *
 * @author Kawthar CHAIB EDDOUR.
 */
public class Lycanthrope extends Creature implements FantasticBeing {

    /**
     * Niveau à partir duquel un lycanthrope peut se transformer en humain.
     */
    private static final double HUMAN_TRANSFORMATION_LEVEL = 30;

    private AgeCategory ageCategory;
    private int force;
    private int dominanceFactor;
    private DominanceRank dominanceRank;
    private int impetuosity;
    private Pack pack;

    /**
     * Construit un lycanthrope avec un nom, un sexe et un âge.
     *
     * @param name Le nom du lycanthrope.
     * @param sex Le sexe du lycanthrope.
     * @param age L'âge du lycanthrope.
     */
    public Lycanthrope(String name, Sex sex, int age) {
        super(name, sex, age);

        this.ageCategory = AgeCategory.YOUNG;
        this.force = 0;
        this.dominanceFactor = 0;
        this.dominanceRank = null;
        this.impetuosity = 0;
        this.pack = null;
    }
    /**
     * Retourne la catégorie d'âge du lycanthrope.
     *
     * @return La catégorie d'âge.
     */
    public AgeCategory getAgeCategory() {
        return ageCategory;
    }

    /**
     * Modifie la catégorie d'âge du lycanthrope.
     *
     * @param ageCategory La nouvelle catégorie d'âge.
     * @throws IllegalArgumentException si la catégorie est null.
     */
    public void setAgeCategory(AgeCategory ageCategory) {
        if (ageCategory == null) {
            throw new IllegalArgumentException("La catégorie d'âge ne peut pas être null.");
        }
        this.ageCategory = ageCategory;
    }
    /**
     * Retourne la force du lycanthrope.
     *
     * @return La force.
     */
    public int getForce() {
        return force;
    }
    /**
     * Modifie la force du lycanthrope.
     *
     * @param force La nouvelle force.
     * @throws IllegalArgumentException si la force est négative.
     */
    public void setForce(int force) {
        if (force < 0 ) {
            throw new IllegalArgumentException("La force ne peut pas être négative.");
        }
        this.force = force;
    }

    /**
     * Retourne le facteur de domination du lycanthrope.
     *
     * @return Le facteur de domination.
     */
    public int getDominanceFactor() {
        return dominanceFactor;
    }

    /**
     * Modifie le facteur de domination du lycanthrope.
     *
     * @param dominanceFactor Le nouveau facteur de domination.
     */
    public void setDominanceFactor(int dominanceFactor) {
        this.dominanceFactor = dominanceFactor;
    }

    /**
     * Retourne le rang de domination du lycanthrope.
     *
     * @return Le rang.
     */
    public DominanceRank getDominanceRank() {
        return dominanceRank;
    }

    /**
     * Modifie le rang de domination du lycanthrope.
     *
     * @param dominanceRank Le nouveau rang.
     */
    public void setDominanceRank(DominanceRank dominanceRank) {
        this.dominanceRank = dominanceRank;
    }
    /**
     * Retourne le facteur d'impétuosité du lycanthrope.
     *
     * @return Le facteur d'impétuosité.
     */
    public int getImpetuosity() {
        return impetuosity;
    }
    /**
     * Modifie le facteur d'impétuosité du lycanthrope.
     *
     * @param impetuosity Le nouveau facteur d'impétuosité.
     * @throws IllegalArgumentException si le facteur est négatif.
     */
    public void setImpetuosity(int impetuosity) {
        if (impetuosity < 0) {
            throw new IllegalArgumentException("L'impétuosité ne peut pas être négative.");
        }
        this.impetuosity = impetuosity;
    }

    /**
     * Retourne la meute du lycanthrope.
     *
     * @return La meute, ou {@code null} s'il est solitaire.
     */
    @SuppressFBWarnings(value = "EI_EXPOSE_REP",
            justification = "Le lycanthrope doit partager la même meute que la simulation.")
    public Pack getPack() {
        return pack;
    }

    /**
     * Modifie la meute du lycanthrope. Appelé par {@link Pack}.
     *
     * @param pack La nouvelle meute, ou {@code null} pour un solitaire.
     */
    @SuppressFBWarnings(value = "EI_EXPOSE_REP2",
            justification = "Le lycanthrope doit partager la même meute que la simulation.")
    public void setPack(Pack pack) {
        this.pack = pack;
    }

    /**
     * Calcule le niveau du lycanthrope à partir de sa catégorie d'âge,
     * de sa force, de son facteur de domination et de son rang.
     *
     * @return Le niveau du lycanthrope.
     */
    public double level() {
        double level = force + dominanceFactor;

        switch (ageCategory) {
            case YOUNG:
                level += 0;
                break;
            case ADULT:
                level += 10;
                break;
            case OLD:
                level += 5;
                break;
            default:
                break;
        }
        //Pour ajouter un bonus au niveau du lycanthrope en fonction de son rang hiérarchique
        if (dominanceRank != null) {
            level += DominanceRank.values().length
                    - dominanceRank.ordinal();
        }

        return level;
    }

    /**
     * Affiche les caractéristiques du lycanthrope.
     */
    public void showCharacteristics() {
        System.out.println("Nom : " + getName());
        System.out.println("Sexe : " + getSex().getName());
        System.out.println("Âge : " + getAge());
        System.out.println("Catégorie d'âge : " + ageCategory.getName());
        System.out.println("Force : " + force);
        System.out.println("Facteur de domination : " + dominanceFactor);
        if (dominanceRank == null) {
            System.out.println("Rang : Aucun (solitaire)");
        } else {
            System.out.println("Rang : " + dominanceRank.getName());
        }
        System.out.println("Impétuosité : " + impetuosity);
        System.out.println("Niveau : " + level());

        if (pack == null) {
            System.out.println("Meute : aucune (solitaire)");
        } else {
            System.out.println("Meute : " + pack.getLycanthropes().size() + " lycanthropes");
        }
    }

    /**
     * Crée un hurlement du type demandé.
     *
     * @param howlType Le type de hurlement à émettre.
     * @return Le hurlement crée.
     * @throws IllegalArgumentException si le type est null.
     */
    public Howl howl(HowlType howlType) {
        if (howlType == null) {
            throw new IllegalArgumentException("Le type de hurlement ne peut pas être null.");
        }
        return new Howl(howlType, this);
    }
    /**
     * Réagit à un hurlement entendu.
     *
     * @param howl Le hurlement entendu.
     * @throws IllegalArgumentException Si le hurlement est null.
     */
    public void hear(Howl howl) {
        if (howl == null) {
            throw new IllegalArgumentException("Le hurlement ne peut pas être null.");
        }
        Lycanthrope emitter = howl.getEmitter();

        if (emitter == this) {
            return;
        }

        if (howl.getType() == HowlType.DOMINATION) {
            HowlType response = level() <= emitter.level()
                    || dominanceRank == DominanceRank.OMEGA
                    ? HowlType.SUBMISSION
                    : HowlType.AGGRESSION;

            howl(response);
            dominanceFactor--;
        }
    }
    /**
     * Tente de dominer un autre lycanthrope.
     *
     * @param target Le lycanthrope ciblé.
     * @return Le hurlement de domination à diffuser, ou null si aucune
     *         tentative n'est effectuée.
     * @throws IllegalArgumentException Si la cible est null.
     */
    public Howl dominate(Lycanthrope target) {
        if (target == null) {
            throw new IllegalArgumentException("La cible ne peut pas être null.");
        }

        if (pack == null || pack != target.getPack()
                || (target.getSex() == Sex.FEMALE
                && target.getDominanceRank() == DominanceRank.ALPHA)
                || force + impetuosity < target.getForce()) {
            return null;
        }

        if (level() > target.level()
                || target.getDominanceRank() == DominanceRank.OMEGA) {
            DominanceRank oldRank = dominanceRank;
            dominanceRank = target.getDominanceRank();
            target.setDominanceRank(oldRank);

            dominanceFactor++;
            target.setDominanceFactor(target.getDominanceFactor() - 1);
        }

        return howl(HowlType.DOMINATION);
    }
    /**
     * Permet au lycanthrope de quitter sa meute.
     */
    public void leavePack() {
        if (pack != null) {
            pack.remove(this);
        }
    }
    /**
     * Permet au lycanthrope de se transformer en humain.
     * <p>
     * La transformation n'est possible que si son niveau atteint
     * {@code HUMAN_TRANSFORMATION_LEVEL}. Il quitte alors sa meute, ce qui efface
     * son rang et peut dissoudre le couple α. Cela équivaut à sa disparition
     * de la colonie. Sans effet si son niveau est insuffisant.
     */
    public void turnIntoHuman() {
        if (level() < HUMAN_TRANSFORMATION_LEVEL) {
            return;
        }
        leavePack();
    }

    /**
     * Permet au lycanthrope de devenir fantastique.
     */
    @Override
    public void beFantastic() {
        System.out.println("Je suis fantastique.");
        increaseMagic(0.17);
    }

    /**
     * Permet au lycanthrope de émettre un son.
     */
    @Override
    public void emit() {
        System.out.println("Aouuuuuh !");
    }
}
