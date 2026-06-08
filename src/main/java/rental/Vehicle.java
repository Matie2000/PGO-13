package rental;

/** Vehicle: more expensive — daily rate has a multiplier plus flat insurance. */
public class Vehicle extends Equipment {

    private static final double RATE_MULTIPLIER = 1.2;
    private static final double INSURANCE = 50.0;

    public Vehicle(int id, String name, double basePricePerDay) {
        super(id, name, basePricePerDay);
    }

    @Override
    public double calculatePrice(int days) {
        return getBasePricePerDay() * days * RATE_MULTIPLIER + INSURANCE;
    }

    @Override
    public String getCategory() {
        return "Vehicle";
    }
}
