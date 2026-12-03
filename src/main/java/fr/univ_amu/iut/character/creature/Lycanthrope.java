package fr.univ_amu.iut.character.creature;

import fr.univ_amu.iut.character.FantasticBeing;
import fr.univ_amu.iut.character.Sex;

/**
 * Représente un lycanthrope dans le jeu.
 * <p>
 * Cette classe hérite de Creature et implémente
 * l'interface FantasticBeing.
 * Un lycanthrope peut devenir fantastique.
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
}
