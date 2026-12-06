package fr.univ_amu.iut.time;

/**
 * Instant lu, composé d'un jour et d'une heure.
 * <p>
 * {@code Time} le produit avec {@code getTimeStamp()} et
 * {@code waitFor(int, int)}. La tour de l'horloge le renvoie aussi.
 * Les deux composantes sont gardées telles qu'elles sont fournies.
 *
 * @param day Le numéro du jour.
 * @param hour L'heure dans ce jour.
 *
 * @author Alexandre
 */
public record TimeStamp(int day, int hour) {
}
