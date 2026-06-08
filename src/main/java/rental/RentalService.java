package rental;

import java.util.ArrayList;
import java.util.List;

/**
 * Holds the inventory and all reservations and contains the business rules:
 * - you can only reserve equipment that exists and is available
 * - number of days must be positive
 * - you can only return a reservation that exists and is not returned yet
 */
public class RentalService {

    private final List<Equipment> inventory = new ArrayList<>();
    private final List<Reservation> reservations = new ArrayList<>();
    private int nextReservationId = 1;

    public void addEquipment(Equipment equipment) {
        inventory.add(equipment);
    }

    public List<Equipment> getInventory() {
        return inventory;
    }

    public List<Reservation> getReservations() {
        return reservations;
    }

    public Equipment findEquipment(int id) {
        for (Equipment e : inventory) {
            if (e.getId() == id) {
                return e;
            }
        }
        return null;
    }

    public Reservation findReservation(int id) {
        for (Reservation r : reservations) {
            if (r.getId() == id) {
                return r;
            }
        }
        return null;
    }

    public Reservation createReservation(String customer, int equipmentId, int days) {
        if (days <= 0) {
            throw new IllegalArgumentException("Number of days must be greater than 0.");
        }
        Equipment equipment = findEquipment(equipmentId);
        if (equipment == null) {
            throw new IllegalArgumentException("No equipment with id " + equipmentId + ".");
        }
        if (!equipment.isAvailable()) {
            throw new IllegalStateException(equipment.getName() + " is already rented.");
        }
        equipment.setAvailable(false);
        Reservation reservation = new Reservation(nextReservationId++, customer, equipment, days);
        reservations.add(reservation);
        return reservation;
    }

    public Reservation returnEquipment(int reservationId) {
        Reservation reservation = findReservation(reservationId);
        if (reservation == null) {
            throw new IllegalArgumentException("No reservation with id " + reservationId + ".");
        }
        if (reservation.isReturned()) {
            throw new IllegalStateException("Reservation #" + reservationId + " is already returned.");
        }
        reservation.markReturned();
        reservation.getEquipment().setAvailable(true);
        return reservation;
    }

    /**
     * Prints any list of Reportable items. Because Equipment and Reservation
     * both implement Reportable, the same method handles both — practical
     * use of an interface.
     */
    public void printReport(List<? extends Reportable> items, String title) {
        System.out.println("=== " + title + " ===");
        if (items.isEmpty()) {
            System.out.println("  (nothing to show)");
        }
        for (Reportable item : items) {
            System.out.println("  " + item.reportLine());
        }
    }
}
