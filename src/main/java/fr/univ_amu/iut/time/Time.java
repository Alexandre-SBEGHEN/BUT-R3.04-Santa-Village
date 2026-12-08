package fr.univ_amu.iut.time;

/**
 * Horloge unique du village.
 * <p>
 * Le temps part du jour 0 et de l'heure 0.
 * Il n'avance que par {@link #waitFor(int, int)}.
 *
 * @author Alexandre SBEGHEN
 */
public class Time {
    private static Time instance;

    private int day;
    private int hour;

    /**
     * Crée l'horloge au jour 0 et à l'heure 0.
     */
    private Time() {
        this.day = 0;
        this.hour = 0;
    }

    /**
     * Permet d'obtenir l'horloge du village.
     * <p>
     * Le premier appel la crée. Les suivants renvoient la même.
     *
     * @return L'horloge unique.
     */
    public static synchronized Time get() {
        if (instance == null)
            instance = new Time();
        return instance;
    }

    /**
     * Oublie l'horloge courante.
     * <p>
     * Le prochain {@link #get()} en crée une nouvelle,
     * au jour 0 et à l'heure 0.
     */
    public static synchronized void destroy() {
        instance = null;
    }

    /**
     * Permet d'obtenir l'instant courant.
     *
     * @return Le jour et l'heure de l'horloge.
     */
    public synchronized TimeStamp getTimeStamp() {
        return new TimeStamp(this.day, this.hour);
    }

    /**
     * Avance l'horloge d'une durée.
     * <p>
     * Les heures au-delà de 24 sont reportées sur les jours.
     * L'instant renvoyé est la durée demandée, ramenée ainsi,
     * et non le nouvel instant de l'horloge.
     *
     * @param days Nombre de jours à attendre.
     * @param hours Nombre d'heures à attendre.
     * @return La durée, avec une heure entre 0 et 23.
     * @throws IllegalArgumentException Si {@code days} ou {@code hours} est négatif.
     */
    public synchronized TimeStamp waitFor(int days, int hours) {
        if (days < 0 || hours < 0)
            throw new IllegalArgumentException("On ne peut pas remonter dans le temps");

        this.hour += hours;
        this.day = this.day + days + this.hour / 24;
        this.hour %= 24;
        return new TimeStamp(days + hours / 24, hours % 24);
    }
}
