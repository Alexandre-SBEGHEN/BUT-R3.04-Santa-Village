package fr.univ_amu.iut.character.creature.lycanthrope.colony;

import java.util.HashSet;
import java.util.Set;

/**
 * Représente une colonie composée de plusieurs meutes.
 *
 * @author Kawthar CHAIB EDDOUR.
 */
public class Colony {
    private Set<Pack> packs = new HashSet<>();

    /**
     * Ajoute une meute à la colonie.
     *
     * @param pack la meute à ajouter
     * @throws NullPointerException si la meute est null
     */
    public void addPack(Pack pack) {
        packs.add(pack);
    }

    /**
     * Affiche les caractéristiques de tous les lycanthropes
     * appartenant aux meutes de la colonie.
     */
    public void showLycanthropes() {
        for (Pack pack : packs) {
            pack.showLycanthropes();
        }
    }

    /**
     * Fait évoluer les meutes de la colonie :
     * reproduction, évolution des rangs et désignation des omégas.
     */
    public void passTime() {
        for (Pack pack : packs) {
            pack.launchReproduction();
            pack.decreaseRanks();
            pack.declareOmegas();
        }
    }
}
