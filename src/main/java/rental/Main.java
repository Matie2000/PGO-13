package rental;

import java.util.Scanner;

/**
 * Entry point. Loads sample data and runs a small console menu.
 * Keeps almost no logic itself — it only reads input and calls RentalService.
 */
public class Main {

    public static void main(String[] args) {
        RentalService service = new RentalService();
        loadSampleData(service);

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("=== Equipment Rental ===");
        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> service.printReport(service.getInventory(), "Inventory");
                case "2" -> createReservation(service, scanner);
                case "3" -> returnEquipment(service, scanner);
                case "4" -> service.printReport(service.getReservations(), "Reservations");
                case "0" -> running = false;
                default -> System.out.println("Unknown option, try again.");
            }
            System.out.println();
        }
        System.out.println("Bye!");
    }

    private static void loadSampleData(RentalService service) {
        service.addEquipment(new HandTool(1, "Hammer", 5.0));
        service.addEquipment(new HandTool(2, "Screwdriver set", 4.0));
        service.addEquipment(new PowerTool(3, "Drill", 15.0));
        service.addEquipment(new PowerTool(4, "Angle grinder", 18.0));
        service.addEquipment(new Vehicle(5, "Pickup truck", 90.0));
        service.addEquipment(new Vehicle(6, "Mini excavator", 250.0));
    }

    private static void printMenu() {
        System.out.println("1) Show inventory");
        System.out.println("2) Create reservation");
        System.out.println("3) Return equipment");
        System.out.println("4) Show reservations");
        System.out.println("0) Exit");
        System.out.print("> ");
    }

    private static void createReservation(RentalService service, Scanner scanner) {
        service.printReport(service.getInventory(), "Inventory");

        System.out.print("Customer name: ");
        String customer = scanner.nextLine().trim();
        if (customer.isEmpty()) {
            System.out.println("Customer name cannot be empty.");
            return;
        }

        Integer equipmentId = readInt(scanner, "Equipment id: ");
        if (equipmentId == null) {
            return;
        }
        Integer days = readInt(scanner, "Days: ");
        if (days == null) {
            return;
        }

        try {
            Reservation reservation = service.createReservation(customer, equipmentId, days);
            System.out.println("Created: " + reservation.reportLine());
        } catch (RuntimeException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }

    private static void returnEquipment(RentalService service, Scanner scanner) {
        service.printReport(service.getReservations(), "Reservations");

        Integer id = readInt(scanner, "Reservation id to return: ");
        if (id == null) {
            return;
        }
        try {
            Reservation reservation = service.returnEquipment(id);
            System.out.println("Returned: " + reservation.reportLine());
        } catch (RuntimeException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }

    private static Integer readInt(Scanner scanner, String prompt) {
        System.out.print(prompt);
        String line = scanner.nextLine().trim();
        try {
            return Integer.parseInt(line);
        } catch (NumberFormatException ex) {
            System.out.println("'" + line + "' is not a valid number.");
            return null;
        }
    }
}
