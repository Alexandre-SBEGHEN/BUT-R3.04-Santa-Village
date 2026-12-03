package fr.univ_amu.iut.character.creature;

import fr.univ_amu.iut.character.FantasticBeing;
import fr.univ_amu.iut.character.Sex;

/**
 * Représente un esprit dans le jeu.
 * <p>
 * Cette classe hérite de Creature et implémente
 * l'interface FantasticBeing. Un esprit peut être fantastique
 * et émettre un son.
 *
 * @author Kawthar CHAIB EDDOUR.
 */
public class Spirit extends Creature implements FantasticBeing {
    /**
     * Construit un esprit avec un nom, un sexe et un âge.
     *
     * @param name Le nom d'un esprit.
     * @param sex Le sexe d'un esprit.
     * @param age L'âge d'un esprit.
     */
    public Spirit(String name, Sex sex, int age) {
        super(name, sex, age);
    }

    /**
     * Permet à un esprit d'être fantastique.
     */
    @Override
    public void beFantastic() {
        System.out.println("Je suis fantastique.");
        increaseMagic(0.12);
    }

    /**
     * Permet à un esprit d'émettre un son.
     */
    @Override
    public void emit() {
        System.out.println("Ouuuuh... ouuuuuh...");
    }
}
