package rental;

/**
 * Anything that can describe itself as one line in a console report.
 * Implemented by both Equipment and Reservation, so the report printer
 * can work with either of them through the same type.
 */
public interface Reportable {
    String reportLine();
}
