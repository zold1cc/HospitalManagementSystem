# HospitalManagementSystem

Java console application for Assignment 2 (OOP): data abstraction, inheritance, encapsulation, validation, object relationships, and console menu.

## Run
Open in IntelliJ IDEA and run `Hospital.Main`.

## UML Diagram
See `docs/Hospital.drawio.png`.

## Test Scenarios
| Test scenario | Expected result | Actual result |
|---|---|---|
| Create patient and doctor objects | Unique IDs across both subclasses | Passed |
| Invalid name, age or salary | Safe constructor default or unchanged existing value | Passed |
| Charge 2000 to balance 5000 | Balance becomes 7000 | Passed |
| Pay 3000 from balance 7000 | Balance becomes 4000 | Passed |
| Pay 5000 from balance 4000 | Rejected; balance unchanged | Passed |
| Zero, negative or nonfinite amount | Rejected; balance unchanged | Passed |
| Update a doctor specialization | Appointment displays updated value | Passed |
| Display department / appointment | Correct linked objects and owned details | Passed |
| Unknown ID or invalid menu input | Error message; menu continues | Passed |
| Select Exit | Application terminates normally | Passed |
