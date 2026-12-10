package fr.univ_amu.iut.character.creature.lycanthrope.colony;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertTrue;

import fr.univ_amu.iut.building.occupiable.OccupiableBuilding;
import fr.univ_amu.iut.character.Sex;
import fr.univ_amu.iut.character.creature.lycanthrope.AgeCategory;
import fr.univ_amu.iut.character.creature.lycanthrope.Lycanthrope;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;

/**
 * Test de la classe Colony.
 *
 * @see Colony
 *
 * @author Kawthar CHAIB EDDOUR.
 */
public class ColonyTest {
    /**
     * Bâtiment concret utilisé pour les tests.
     */
    private static final class TestBuilding extends OccupiableBuilding<Lycanthrope> {

        TestBuilding() {
            super(true, 100.0, 10);
        }

        @Override
        public void welcome(Lycanthrope character) {
            // Rien à faire dans les tests.
        }
    }

    /**
     * Crée une meute avec une saison des amours déterminée.
     *
     * @param loveSeason indique si c'est la saison des amours.
     * @return La meute créée.
     */
    private static Pack pack(boolean loveSeason) {
        return new Pack(new TestBuilding(), () -> loveSeason);
    }

    /**
     * Crée un lycanthrope adulte.
     *
     * @param name Le nom du lycanthrope.
     * @param sex Le sexe du lycanthrope.
     * @return Le lycanthrope créé.
     */
    private static Lycanthrope adult(String name, Sex sex) {
        Lycanthrope lycanthrope = new Lycanthrope(name, sex, 5);
        lycanthrope.setAgeCategory(AgeCategory.ADULT);
        lycanthrope.setForce(20);
        return lycanthrope;
    }

    /**
     * Crée une meute avec un couple alpha.
     *
     * @param loveSeason indique si c'est la saison des amours.
     * @param name Le préfixe des noms des membres.
     * @return La meute créée.
     */
    private static Pack packWithCouple(boolean loveSeason, String name) {
        Pack pack = pack(loveSeason);
        Lycanthrope male = adult(name + "-male", Sex.MALE);
        Lycanthrope female = adult(name + "-female", Sex.FEMALE);

        pack.add(male);
        pack.add(female);
        pack.formCouple(male);

        return pack;
    }

    /**
     * Vérifie qu'une colonie vide peut afficher ses lycanthropes
     * et passer le temps sans provoquer d'erreur.
     */
    @Test
    void emptyColonyDoesNotThrow() {
        Colony colony = new Colony();

        assertDoesNotThrow(() -> colony.showLycanthropes());
        assertDoesNotThrow(() -> colony.passTime());
    }

    /**
     * Vérifie que l'affichage contient les membres de toutes les meutes.
     */
    @Test
    void showLycanthropesDisplaysMembersOfAllPacks() {
        Colony colony = new Colony();

        Pack firstPack = pack(false);
        Pack secondPack = pack(false);

        firstPack.add(adult("Loup-A", Sex.MALE));
        secondPack.add(adult("Loup-B", Sex.FEMALE));

        colony.addPack(firstPack);
        colony.addPack(secondPack);

        PrintStream originalOut = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();

        try {
            System.setOut(new PrintStream(output, true, StandardCharsets.UTF_8));
            colony.showLycanthropes();
        } finally {
            System.setOut(originalOut);
        }

        String displayedText = output.toString(StandardCharsets.UTF_8);

        assertTrue(displayedText.contains("Loup-A"));
        assertTrue(displayedText.contains("Loup-B"));
    }

    /**
     * Vérifie que le passage du temps déclenche la reproduction
     * dans toutes les meutes lorsque c'est la saison des amours.
     */
    @Test
    void passTimeReproducesInAllPacks() {
        Colony colony = new Colony();

        Pack firstPack = packWithCouple(true, "Meute-A");
        Pack secondPack = packWithCouple(true, "Meute-B");

        colony.addPack(firstPack);
        colony.addPack(secondPack);

        colony.passTime();

        // Chaque meute avait deux adultes avant la reproduction.
        assertTrue(firstPack.getLycanthropes().size() > 2);
        assertTrue(secondPack.getLycanthropes().size() > 2);
    }
}
