package fr.univ_amu.iut.character.creature;
import  fr.univ_amu.iut.character.FantasticBeing;
import  fr.univ_amu.iut.character.Sex;
/**
 * Représente un bonhomme de neige vivant.
 *<p>
 * Un bonhomme de neige ne supporte pas un séjour trop long à l'intérieur:
 * au delà de {@code MAX_HOURS_INDOORS} heures consécutives dans un même séjour,
 * il fond. La fonte est définitive.
 *
 * @see Creature
 * @see FantasticBeing
 *
 * @author Manal BARTAL
 */
public class SnowMan extends Creature implements FantasticBeing {
    /**
     * Durée maximale (en heures) supportée à l'intérieur.
     */
    private static final int MAX_HOURS_INDOORS = 6;

    /**
     * Heures passées à l'intérieur depuis la dernière entrée dans un bâtiment.
     */
    private int hoursIndoors;

    /**
     * Vrai dès que le bonhomme de neige a fondu ; ne redevient jamais faux.
     */
    private boolean melted;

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
    /**
     * Fait passer du temps à l'intérieur au bonhomme de neige.
     *<p>
     * Si le séjour en cours dépasse {@code MAX_HOURS_INDOORS} heures,
     * le bonhomme de neige fond. Sans effet s'il a déjà fondu.
     *
     * @param hours Nombre d'heures passées à l'intérieur.
     * @throws IllegalArgumentException Si {@code hours} est négatif.
     */

    public void spendTimeIndoors(int hours) {
        if (hours < 0) {
            throw new IllegalArgumentException("La durée ne peut pas être négative.");
        }
        if (melted) {
            return;
        }
        hoursIndoors += hours;
        if (hoursIndoors > MAX_HOURS_INDOORS) {
            melted = true;
        }
    }

    /**
     * Indique que le bonhomme de neige est sorti : le séjour en cours se termine
     * et le compteur repart à zéro. Sans effet sur la fonte, qui est définitive.
     */
    public void leaveBuilding() {
        hoursIndoors = 0;
    }

    /**
     * Indique si le bonhomme de neige a fondu, c'est-à-dire s'il a passé
     * trop de temps à l'intérieur.
     *
     * @return {@code true} s'il a fondu.
     */
    public boolean isMelted() {
        return melted;
    }
}