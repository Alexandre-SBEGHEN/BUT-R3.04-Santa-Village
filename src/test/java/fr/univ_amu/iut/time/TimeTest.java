package fr.univ_amu.iut.time;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test de la classe Time.
 *
 * @see Time
 *
 * @author Alexandre SBEGHEN
 */
public class TimeTest {

    /**
     * Vérifie que deux appels successifs
     * à {@code get()} renvoient vers la
     * même instance.
     */
    @Test
    void getReturnsSameInstance() {
        Time i1 = Time.get();
        Time i2 = Time.get();
        assertSame(i1, i2);
    }

    /**
     * Vérifie qu'une attente nulle ne déplace pas l'horloge.
     * Le {@code TimeStamp} renvoyé est cette durée nulle.
     */
    @Test
    void waitForZeroDuration() {
        Time time = Time.get();

        TimeStamp current = time.getTimeStamp();
        assertEquals(new TimeStamp(0, 0), time.waitFor(0, 0));
        assertEquals(current, time.getTimeStamp());

        Time.destroy();
    }

    /**
     * Vérifie qu'une attente de quelques heures,
     * sans atteindre 24, avance l'horloge de ces heures.
     * Le {@code TimeStamp} renvoyé est cette durée.
     */
    @Test
    void waitForHoursWithinTheDay() {
        Time time = Time.get();

        assertEquals(new TimeStamp(0, 5), time.waitFor(0, 5));
        assertEquals(new TimeStamp(0, 5), time.getTimeStamp());

        Time.destroy();
    }

    /**
     * Vérifie qu'une attente de 24 heures exactement
     * avance l'horloge d'un jour.
     * Le {@code TimeStamp} renvoyé est un jour et zéro heure.
     */
    @Test
    void waitForExactlyOneDay() {
        Time time = Time.get();

        assertEquals(new TimeStamp(1, 0), time.waitFor(0, 24));
        assertEquals(new TimeStamp(1, 0), time.getTimeStamp());

        Time.destroy();
    }

    /**
     * Vérifie qu'une attente de plusieurs jours
     * et de plus de 24 heures reporte le surplus sur les jours.
     * L'heure renvoyée reste entre 0 et 23.
     * L'horloge avance de la même durée.
     */
    @Test
    void waitForWithDayCarry() {
        Time time = Time.get();

        assertEquals(new TimeStamp(2, 1), time.waitFor(1, 25));
        assertEquals(new TimeStamp(2, 1), time.getTimeStamp());

        Time.destroy();
    }

    /**
     * Vérifie que l'horloge additionne
     * deux attentes successives.
     */
    @Test
    void waitForTwice() {
        Time time = Time.get();

        time.waitFor(1, 12);
        time.waitFor(0, 12);
        assertEquals(new TimeStamp(2, 0), time.getTimeStamp());

        Time.destroy();
    }

    /**
     * Vérifie qu'une attente négative est refusée.
     * L'horloge ne bouge pas.
     */
    @Test
    void waitForNegativeDuration() {
        Time time = Time.get();

        assertDoesNotThrow(() -> time.waitFor(0, 0));
        assertThrows(IllegalArgumentException.class, () -> time.waitFor(-1, 0));
        assertThrows(IllegalArgumentException.class, () -> time.waitFor(0, -1));
        assertThrows(IllegalArgumentException.class, () -> time.waitFor(-1, -1));
        assertEquals(new TimeStamp(0, 0), time.getTimeStamp());

        Time.destroy();
    }
}
