package fr.univ_amu.iut.building.unoccupiable;

import fr.univ_amu.iut.building.UniqueBuilding;
import fr.univ_amu.iut.time.Time;
import fr.univ_amu.iut.time.TimeStamp;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests de la classe ClockTower.
 *
 * @see ClockTower
 *
 * @author Manal BARTAL
 */
public class ClockTowerTest {

    /**
     * Vérifie que la magie totale est celle fournie par la source.
     */
    @Test
    void totalMagicGivesSuppliedValue(){
        ClockTower tower = new ClockTower(50, ()-> 42.0, ()-> null);

        assertEquals(42.0, tower.totalMagic());
    }

    /**
     * Vérifie que totalMagic relit la source à chaque appel
     * et renvoie sa valeur actualisée.
     */
    @Test
    void totalMagicFollowsSource(){
        double[] magic = {1.0};
        ClockTower tower = new ClockTower(50, ()-> magic[0], ()->null);

        assertEquals(1.0, tower.totalMagic());

        magic[0]= 7.5;

        assertEquals(7.5, tower.totalMagic());
    }

    /**
     * Vérifie que l'instant donné est celui fourni par la source de l'horloge.
     */
    @Test
    void timeGivesSuppliedInstant() {
        TimeStamp instant = new TimeStamp(3, 14);
        ClockTower tower = new ClockTower(50, () -> 0.0, () -> instant);

        assertEquals(instant, tower.time());
    }
    /**
     * Vérifie que la tour indique l'instant de l'horloge du village
     * et qu'il évolue quand le temps passe.
     */
    @Test
    void timeFollowsClock() {
        try {
            ClockTower tower = new ClockTower(50, () -> 0.0, () -> Time.get().getTimeStamp());

            assertEquals(new TimeStamp(0, 0), tower.time());

            Time.get().waitFor(1, 12);

            assertEquals(new TimeStamp(1, 12), tower.time());
        } finally {
            Time.destroy();
        }
    }

    /**
     * Vérifie qu'une source de magie nulle est refusée
     */
    @Test
    void createWithNullMagicSource(){
        assertThrows(NullPointerException.class,
                ()-> new ClockTower(50, null, ()-> null));
    }
    /**
     * Vérifie qu'une source d'horloge nulle est refusée.
     */
    @Test
    void createWithNullClock(){
        assertThrows(NullPointerException.class,
                ()-> new ClockTower(50, ()-> 0.0, null));
    }
    /**
     * Vérifie qu'une tour valide est fermée et qu'elle garde sa superficie.
     */
    @Test
    void createWithValidValues() {
        ClockTower tower = new ClockTower(50, () -> 0.0, () -> null);

        assertFalse(tower.isOpen());
        assertEquals(50, tower.getArea());
    }

    /**
     * Vérifie que la tour est marquée comme bâtiment unique :
     * c'est ce marquage que le village utilise pour refuser une deuxième tour.
     */
    @Test
    void isUniqueBuilding() {
        ClockTower tower = new ClockTower(50, () -> 0.0, () -> null);

        assertInstanceOf(UniqueBuilding.class, tower);
    }
}
