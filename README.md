# PGO ENG 13 – Equipment Rental (Java)

Small console app for renting equipment: make reservations, return them, see reports.

## Run
Open in IntelliJ (it's a Maven project) and run `Main`.
Or from terminal:
```
javac -d out src/main/java/rental/*.java
java -cp out rental.Main
```

## Classes
- **Equipment** – abstract base (id, name, price, availability). Has abstract `calculatePrice(days)`.
- **HandTool / PowerTool / Vehicle** – subclasses, each with its own price formula.
- **Reservation** – one rental (customer, equipment, days, total price, returned flag).
- **RentalService** – business logic: inventory, create reservation, return, reports.
- **Main** – sample data + menu + input validation.

## Interface
- **Reportable** (`reportLine()`) – implemented by both `Equipment` and `Reservation`.
  `RentalService.printReport()` takes a list of `Reportable`, so the same method prints
  inventory and reservations.

## Polymorphism
In `Reservation` the total is set with `equipment.calculatePrice(days)`.
The same call returns different results depending on the real type:
- HandTool → `price * days`
- PowerTool → `price * days + 20`
- Vehicle → `price * days * 1.2 + 50`

## Sample output
```
=== Inventory ===
  #3 Drill              [Power Tool]  15.00/day  available
  #5 Pickup truck       [Vehicle  ]  90.00/day  available
Created: Res#1  Kuba   Drill          2 day(s)  total   50.00  active
Created: Res#2  Magda  Pickup truck   3 day(s)  total  374.00  active
Returned: Res#1 Kuba   Drill          2 day(s)  total   50.00  RETURNED
```
