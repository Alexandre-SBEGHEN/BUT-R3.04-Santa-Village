package fr.univ_amu.iut.character.humanoid;

import fr.univ_amu.iut.character.FantasticBeing;
import fr.univ_amu.iut.character.Sex;
import fr.univ_amu.iut.character.Worker;

/**
 * Représente une fée dans le jeu.
 * <p>
 * Cette classe hérite de Humanoid et implémente les
 * interfaces Worker et FantasticBeing.
 *
 * @author Kawthar CHAIB EDDOUR.
 */
public class Fairy extends Humanoid implements Worker, FantasticBeing {
    /**
     * Constructeur d'une Fée avec un nom, sexe, âge.
     *
     * @param name Le nom d'une fée.
     * @param sex Le sexe d'une fée.
     * @param age L'âge d'une fée.
     */
    public Fairy(String name, Sex sex, int age) {
        super(name, sex, age);
    }

    /**
     * Permet à la fée d'être fantastique.
     */
    @Override
    public void beFantastic() {
        System.out.println("Je suis fantastique");
    }

    /**
     * Permet à la fée de travailler.
     */
    @Override
    public void work() {
        increaseFatigue(0.29);
        System.out.println("Je travaille");
    }

    /**
     * Permet à la fée d'émettre un son.
     */
    @Override
    public void emit() {
        System.out.println("Bzzz... bzzz...");
    }
}
