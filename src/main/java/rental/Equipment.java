package rental;

/**
 * Base class for every rentable item. Keeps shared state (id, name, price,
 * availability) and forces every subclass to define its own price formula.
 */
public abstract class Equipment implements Reportable {

    private final int id;
    private final String name;
    private final double basePricePerDay;
    private boolean available;

    public Equipment(int id, String name, double basePricePerDay) {
        this.id = id;
        this.name = name;
        this.basePricePerDay = basePricePerDay;
        this.available = true;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getBasePricePerDay() {
        return basePricePerDay;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    /** Each subclass decides how the final price is calculated. */
    public abstract double calculatePrice(int days);

    /** Short category label used in reports. */
    public abstract String getCategory();

    @Override
    public String reportLine() {
        return String.format("#%d %-18s [%-9s] %6.2f/day  %s",
                id, name, getCategory(), basePricePerDay,
                available ? "available" : "RENTED");
    }
}
