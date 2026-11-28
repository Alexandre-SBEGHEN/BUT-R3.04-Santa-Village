package fr.univ_amu.iut.character.humanoid;

import fr.univ_amu.iut.character.Character;
import fr.univ_amu.iut.character.Sex;

/**
 * Représente les humanoïdes.
 *
 * @author Kawthar CHAIB EDDOUR.
 */
public abstract class Humanoid extends Character {
    /**
     * Constructeur d’un humanoïde.
     *
     * @param name Le nom du personnage.
     * @param sex Le sexe du personnage.
     * @param age L'âge du personnage.
     */
    public Humanoid(String name, Sex sex, int age) {
        super(name, sex, age);
    }
}
