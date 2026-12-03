package fr.univ_amu.iut.character.creature;

import fr.univ_amu.iut.character.Sex;

/**
 * Représente un renne dans le jeu.
 * <p>
 * Cette classe hérite de Creature, un renne ne
 * possède aucune caractéristique.
 *
 * @author Kawthar CHAIB EDDOUR.
 */
public class Reindeer extends Creature{
    /**
     * Construit un renne avec un nom, un sexe et un âge.
     *
     * @param name Le nom du renne.
     * @param sex Le sexe du renne.
     * @param age L'âge du renne.
     */
    public Reindeer(String name, Sex sex, int age) {
        super(name, sex, age);
    }

    /**
     * Permet à un renne d'émettre un son.
     */
    @Override
    public void emit() {
        System.out.println("Cling cling cling...");
    }
}
