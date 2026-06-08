package rental;

/**
 * One rental of one piece of equipment by one customer.
 * The total price is computed in the constructor by calling
 * equipment.calculatePrice(days) — this is where polymorphism happens:
 * the same call returns a different result depending on the real type
 * of the equipment (HandTool / PowerTool / Vehicle).
 */
public class Reservation implements Reportable {

    private final int id;
    private final String customer;
    private final Equipment equipment;
    private final int days;
    private final double totalPrice;
    private boolean returned;

    public Reservation(int id, String customer, Equipment equipment, int days) {
        this.id = id;
        this.customer = customer;
        this.equipment = equipment;
        this.days = days;
        this.totalPrice = equipment.calculatePrice(days); // polymorphic call
        this.returned = false;
    }

    public int getId() {
        return id;
    }

    public Equipment getEquipment() {
        return equipment;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public boolean isReturned() {
        return returned;
    }

    public void markReturned() {
        this.returned = true;
    }

    @Override
    public String reportLine() {
        return String.format("Res#%d  %-10s  %-18s  %d day(s)  total %7.2f  %s",
                id, customer, equipment.getName(), days, totalPrice,
                returned ? "RETURNED" : "active");
    }
}
