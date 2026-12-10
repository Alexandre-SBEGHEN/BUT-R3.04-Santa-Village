package fr.univ_amu.iut.character.creature.lycanthrope.colony;

import fr.univ_amu.iut.character.Sex;
import fr.univ_amu.iut.character.creature.lycanthrope.AgeCategory;
import fr.univ_amu.iut.character.creature.lycanthrope.Lycanthrope;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;

import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;

/**
 * Représente le couple alpha d'une meute.
 * Le couple désigne un male et une femalle.
 *
 * @author Kawthar CHAIB EDDOUR.
 */
public final class AlphaCouple {
    private Lycanthrope male;
    private Lycanthrope female;

    /**
     * Construit un couple alpha avec un mâle et une femelle adultes.
     *
     * @param male Le mâle alpha.
     * @param female La femelle alpha.
     * @throws IllegalArgumentException si un membre est null, si les sexes
     * sont incorrects ou si un membre n'est pas adulte.
     */
    @SuppressFBWarnings(
            value = "EI_EXPOSE_REP2",
            justification = "Le couple doit conserver les mêmes lycanthropes que la meute."
    )
    public AlphaCouple(Lycanthrope male, Lycanthrope female) {
        if (female == null || male == null) {
            throw new IllegalArgumentException("Les membres peuvent pas être null");
        }

        if (male.getSex() != Sex.MALE) {
            throw new IllegalArgumentException("Le premier membre doit être un male.");
        }

        if (female.getSex() != Sex.FEMALE) {
            throw new IllegalArgumentException("Le deuxième membre doit être une femalle.");
        }

        if (male.getAgeCategory() != AgeCategory.ADULT
                || female.getAgeCategory() != AgeCategory.ADULT) {
            throw new IllegalArgumentException(
                    "Les membres du couple doivent être adultes.");
        }
        this.male = male;
        this.female = female;
    }
    /**
     * Retourne le mâle alpha.
     *
     * @return le mâle du couple
     */
    @SuppressFBWarnings(
            value = "EI_EXPOSE_REP",
            justification = "La meute doit pouvoir agir sur le même mâle que le couple alpha."
    )
    public Lycanthrope getMale() {
        return male;
    }

    /**
     * Retourne la femelle alpha.
     *
     * @return la femelle du couple.
     */
    @SuppressFBWarnings(
            value = "EI_EXPOSE_REP",
            justification = "La meute doit pouvoir agir sur la même femelle que le couple alpha."
    )
    public Lycanthrope getFemale() {
        return female;
    }

    /**
     * Affiche les caractéristique des deux membres du couple.
     */
    public void showCharacteristics() {
        System.out.println("=== Couple alpha ===");

        System.out.println("Mâle alpha : " + male.getName());
        male.showCharacteristics();

        System.out.println("Femelle alpha : " + female.getName());
        female.showCharacteristics();
    }

    /**
     * Crée aléatoirement entre 1 et 7 jeunes lycanthropes.
     *
     * @return l'ensemble des jeunes lycanthropes créés.
     */
    public Set<Lycanthrope> reproduce() {
        Set<Lycanthrope> young = new HashSet<>();

        int numberOfYoung = ThreadLocalRandom.current().nextInt(1, 8);

        for (int i = 1; i <= numberOfYoung; i++) {
            //Pour choisir le sexe du petit, donc si c'est true c'est male sinon une femelle.
            Sex sex = ThreadLocalRandom.current().nextBoolean()
                    ? Sex.MALE
                    : Sex.FEMALE;
            Lycanthrope baby = new Lycanthrope("Jeune-" + i, sex, 0);
            baby.setAgeCategory(AgeCategory.YOUNG);

            young.add(baby);
        }
        return young;
        // TODO Avec Pack : lui laisser choisir le rang BETA ou GAMMA et vérifier
        // la saison des amours avant l'appel à cette méthode.
    }
}
