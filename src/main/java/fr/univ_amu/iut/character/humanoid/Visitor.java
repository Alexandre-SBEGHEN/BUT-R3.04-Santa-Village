package fr.univ_amu.iut.character.humanoid;

import fr.univ_amu.iut.character.SelfEntertainable;
import fr.univ_amu.iut.character.Sex;

/**
 * Représente un enfant visiteur dans le jeu.
 * <p>
 * Cette classe hérite de Humanoid et implémente
 * l'interface SelfEntertainable. Un enfant visiteur peut se divertir.
 *
 * @author Kawthar CHAIB EDDOUR.
 */
public class Visitor extends Humanoid implements SelfEntertainable {
    /**
     * Construit un visiteur, avec un nom, un sexe et un âge.
     *
     * @param name Le nom du visiteur.
     * @param sex Le sexe du visiteur.
     * @param age L'âge du visiteur.
     */
    public Visitor(String name, Sex sex, int age) {
        super(name, sex, age);
    }

    /**
     * Permet au visiteur de s'amuser.
     */
    @Override
    public void enjoy() {
        System.out.println("Yopiiii, je suis en train de me divertir");
        increaseMagic(0.25 * 2);
    }

    /**
     * Permet au visiteur d'émettre un son.
     */
    @Override
    public void emit() {
        System.out.println("Tic tic tic !!!!");
    }
}
