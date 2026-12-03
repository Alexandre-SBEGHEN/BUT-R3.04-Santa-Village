package fr.univ_amu.iut.character.humanoid;

import fr.univ_amu.iut.character.Sex;
import fr.univ_amu.iut.character.Worker;

/**
 * Représente un elfe dans le jeu;
 * <p>
 * Cette classe hérite de la classe Humanoid et implémente
 * l'interface Worker.
 *
 * @author Kawthar CHAIB EDDOUR.
 */
public class Elf extends Humanoid implements Worker {
    /**
     * Constructeur d'un elfe, avec un nom, sexe, âge.
     *
     * @param name Le nom de l'elfe.
     * @param sex Le sexe de l'elfe.
     * @param age L'âge de l'elfe.
     */
    public Elf(String name, Sex sex, int age) {
        super(name, sex, age);
    }

    /**
     * Permet à l'elfe de travailler et augmente son niveau de fatigue,
     * et son niveau de magie.
     */
    @Override
    public void work() {
        System.out.println("Je travaille");
        increaseFatigue(0.34);
        increaseMagic(0.05);
    }

    /**
     * Permet à l'elfe d'émettre un son.
     */
    @Override
    public void emit() {
        System.out.println("Ting ting ting...");
    }
}
