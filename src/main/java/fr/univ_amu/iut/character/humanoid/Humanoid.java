package fr.univ_amu.iut.character.humanoid;

import fr.univ_amu.iut.character.Character;
import fr.univ_amu.iut.character.Sex;

/**
 * Représente un type de personnage : humanoïdes.
 * <p>
 * Cette classe abstraite regroupe les caractéristiques
 * des humanoïdes et hérite de la classe Character.
 * Elle sert de classe de base pour différents types
 * d'humanoïdes dans le jeu.
 *
 * @author Kawthar CHAIB EDDOUR.
 */
public abstract class Humanoid extends Character {
    /**
     * Constructeur d’un humanoïde.
     *
     * @param name Le nom de l'humanoïde.
     * @param sex Le sexe de l'humanoïde.
     * @param age L'âge de l'humanoïde.
     */
    public Humanoid(String name, Sex sex, int age) {
        super(name, sex, age);
    }
}
