package fr.univ_amu.iut.building.unoccupiable;

import  fr.univ_amu.iut.building.Building;
import  fr.univ_amu.iut.building.UniqueBuilding;
import fr.univ_amu.iut.time.TimeStamp;

import java.util.Objects;
import java.util.function.DoubleSupplier;
import java.util.function.Supplier;

/**
 * Bâtiment de la tour de l'horloge.
 * <p>
 * La tour de l'horloge n'accueille aucun personnage.
 * <p>
 * Ce bâtiment est fermé.
 *
 * @see Building
 * @see UniqueBuilding
 * @see TimeStamp
 *
 * @author Manal BARTAL
 */
public class ClockTower extends Building implements UniqueBuilding {
    private final DoubleSupplier magicSource;
    private final Supplier<TimeStamp> clock;

    /**
     * Crée la tour de l'horloge.
     *
     * @param area Superficie (en mètres carrés) de la tour.
     * @param magicSource Source du total de magie des personnages du village.
     * @param clock Source de l'instant courant.
     * @throws NullPointerException Si {@code magicSource} ou {@code clock} est {@code null}.
     * @throws IllegalArgumentException Si {@code area} n'est pas strictement positive.
     */
    public ClockTower(double area, DoubleSupplier magicSource, Supplier<TimeStamp> clock) {
        super(false, area);
        this.magicSource = Objects.requireNonNull(magicSource, "La source de magie est obligatoire.");
        this.clock = Objects.requireNonNull(clock, "L'horloge est obligatoire.");
    }

    /**
     * Donne la magie totale des personnages présents dans le village.
     *
     * @return Le total de magie des personnages du village.
     */
    public double totalMagic() {
        return magicSource.getAsDouble();
    }

    /**
     * Donne l'instant indiqué par la tour.
     *
     * @return L'instant courant fourni par le village.
     */
    public TimeStamp time() {
        return clock.get();
    }
}
