package fr.univ_amu.iut.character.creature.lycanthrope;

import fr.univ_amu.iut.character.FantasticBeing;
import fr.univ_amu.iut.character.Sex;
import fr.univ_amu.iut.character.creature.Creature;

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
     * Construit un lycanthrope avec un nom, un sexe et un âge.
     *
     * @param name Le nom du lycanthrope.
     * @param sex Le sexe du lycanthrope.
     * @param age L'âge du lycanthrope.
     */
    public Lycanthrope(String name, Sex sex, int age) {
        super(name, sex, age);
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
