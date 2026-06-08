package rental;

/** Simple manual tool: price is just base price multiplied by days. */
public class HandTool extends Equipment {

    public HandTool(int id, String name, double basePricePerDay) {
        super(id, name, basePricePerDay);
    }

    @Override
    public double calculatePrice(int days) {
        return getBasePricePerDay() * days;
    }

    @Override
    public String getCategory() {
        return "Hand Tool";
    }
}
