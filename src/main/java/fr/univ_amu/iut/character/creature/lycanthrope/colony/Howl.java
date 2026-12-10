package fr.univ_amu.iut.character.creature.lycanthrope.colony;

import fr.univ_amu.iut.character.creature.lycanthrope.Lycanthrope;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;

/**
 * Représente un hurlement émis par un lycanthrope.
 * <p>
 * Il s'entend de partout.
 * Il ne cherche pas ses auditeurs :
 * le lycanthrope le renvoie, et la colonie le diffuse.
 * Une réponse ne se rediffuse pas.
 *
 * @author Alexandre SBEGHEN
 */
public class Howl {
    private final HowlType type;
    private final Lycanthrope emitter;

    /**
     * Crée un hurlement.
     *
     * @param type Le type du hurlement.
     * @param emitter Le lycanthrope qui l'émet.
     */
    @SuppressFBWarnings(
            value = "EI_EXPOSE_REP2",
            justification = "Le hurlement conserve son émetteur pour que la colonie puisse l'identifier."
    )
    public Howl(HowlType type, Lycanthrope emitter) {
        this.type = type;
        this.emitter = emitter;
    }

    /**
     * Retourne le type du hurlement.
     *
     * @return Le type du hurlement.
     */
    public HowlType getType() {
        return type;
    }

    /**
     * Retourne le lycanthrope qui a émis le hurlement.
     *
     * @return Le lycanthrope émetteur.
     */
    @SuppressFBWarnings(
            value = "EI_EXPOSE_REP",
            justification = "Le traitement du hurlement a besoin de la référence exacte de son émetteur."
    )
    public Lycanthrope getEmitter() {
        return emitter;
    }

    /**
     * Affiche le type du hurlement et son émetteur.
     */
    public void showCharacteristics() {
        System.out.println("Type de hurlement : " + this.type.getName());
        System.out.println("Hurleur : " + this.emitter.getName());
    }
}
