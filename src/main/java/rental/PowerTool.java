package rental;

/** Electric tool: base price per day plus a one-time service/safety fee. */
public class PowerTool extends Equipment {

    private static final double SERVICE_FEE = 20.0;

    public PowerTool(int id, String name, double basePricePerDay) {
        super(id, name, basePricePerDay);
    }

    @Override
    public double calculatePrice(int days) {
        return getBasePricePerDay() * days + SERVICE_FEE;
    }

    @Override
    public String getCategory() {
        return "Power Tool";
    }
}
