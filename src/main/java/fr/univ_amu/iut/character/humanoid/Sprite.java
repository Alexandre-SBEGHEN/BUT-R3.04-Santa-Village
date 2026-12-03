package fr.univ_amu.iut.character.humanoid;

import fr.univ_amu.iut.character.FantasticBeing;
import fr.univ_amu.iut.character.SelfEntertainable;
import fr.univ_amu.iut.character.Sex;
import fr.univ_amu.iut.character.Worker;

/**
 * Représente un lutin du village.
 * <p>
 * Un lutin est un personnage humanoïde qui peut se
 * divertir, travailler, être fantastique.
 * Il peut aussi être farceur ou de ne pas l'être.
 *
 * @author Kawthar CHAIB EDDOUR
 */
public class Sprite extends Humanoid implements SelfEntertainable, Worker, FantasticBeing {

    private boolean prankster = false;

    /**
     * Constructeur d'un lutin avec un nom, sexe, âge.
     *
     * @param name Le nom du lutin.
     * @param sex Le sexe du lutin.
     * @param age L'âge du lutin.
     */
    public Sprite(String name, Sex sex, int age) {
        super(name, sex, age);
    }

    /**
     * Indique si le lutin est actuellement farceur.
     *
     * @return true si le lutin est farceur, sinon false.
     */
    public boolean isPrankstering() {
        return prankster;
    }

    /**
     * Met fin à l'état de lutin farceur.
     */
    public void stopPrankstering() {
        prankster = false;
    }

    /**
     * Transforme temporairement le lutin en lutin farceur.
     */
    public void becomePrankstering() {
        prankster = true;
    }
    /**
     * Permet au lutin de se divertir.
     */
    @Override
    public void enjoy() {
        System.out.println("Yopiiii, je suis en train de me divertir");
    }

    /**
     * Permet au lutin de travailler et augmente son niveau fatigue.
     */
    @Override
    public void work() {
        increaseFatigue(0.25);
        System.out.println("Je travaille");
    }

    /**
     * Permet au lutin d'être fantastique.
     */
    @Override
    public void beFantastic() {
        System.out.println("Je suis fantastic");
    }

    /**
     * Permet au lutin d'émettre un son.
     */
    @Override
    public void emit() {
        System.out.println("hi hi hi");
    }

}
