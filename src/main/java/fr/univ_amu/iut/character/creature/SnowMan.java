package fr.univ_amu.iut.character.creature;
import  fr.univ_amu.iut.character.FantasticBeing;
import  fr.univ_amu.iut.character.Sex;
/**
 * Représente un bonhomme de neige vivant.
 *
 * @see Creature
 * @see FantasticBeing
 *
 * @author Manal BARTAL
 */
public class SnowMan extends Creature implements FantasticBeing {

    /**
     * Crée un bonhomme de neige.
     *
     * @param name Le nom du bonhomme de neige.
     * @param sex Le sexe du bonhomme de neige.
     * @param age L'âge du bonhomme de neige.
     */
    public SnowMan(String name, Sex sex, int age) {
        super(name, sex, age);
    }

    /**
     * Permet au bonhomme de neige de se comporter en être fantastique.
     */
    @Override
    public void beFantastic() {
        increaseMagic(0.12);
        System.out.println("Je suis fantastique.");
    }
    /**
     * Permet au bonhomme de neige d'émettre un son.
     */
    @Override
    public void emit(){
        System.out.println("Vive le vent !");
    }
}