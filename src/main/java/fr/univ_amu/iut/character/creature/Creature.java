package fr.univ_amu.iut.character.creature;

import fr.univ_amu.iut.character.Character;
import fr.univ_amu.iut.character.Sex;

/**
 * Représente les créatures.
 *
 * @author Kawthar CHAIB EDDOUR.
 */
public abstract class Creature extends Character {
    /**
     * Constructeur d'une créature.
     *
     * @param name Le nom du personnage.
     * @param sex Le sexe du personnage.
     * @param age L'âge du personnage.
     */
    public Creature(String name, Sex sex, int age) {
        super(name, sex, age);
    }
}
