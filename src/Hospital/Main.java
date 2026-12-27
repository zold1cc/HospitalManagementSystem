package Hospital;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Patient p1 = new Patient("Arman Serikov", 28, "Flu", 5000.0);
        Patient p2 = new Patient("Dana Nurpeisova", 34, "Gastritis", 0.0);
        Patient p3 = new Patient();
        p3.setName("Timur Akhmetov");
        p3.setAge(19);
        p3.setDiagnosis("Fracture");

        Doctor d1 = new Doctor("Dr. Aidarov", 45, "Cardiology", 450000.0);
        Doctor d2 = new Doctor("Dr. Smagulova", 39, "Therapy", 380000.0);
        Doctor d3 = new Doctor();
        d3.setName("Dr. Kim");
        d3.setAge(50);
        d3.setSpecialization("Surgery");
        d3.setSalary(520000.0);

        Patient[] patients = {p1, p2, p3};
        Doctor[] doctors = {d1, d2, d3};

        Department dept1 = new Department("Cardiology & Therapy", new Doctor[]{d1, d2});
        Department dept2 = new Department("Surgery", new Doctor[]{d3});
        Department[] departments = {dept1, dept2};

        Appointment a1 = new Appointment(p1, d1, "2026-12-28", "10:00", "101");
        Appointment a2 = new Appointment(p2, d2, "2026-12-28", "11:30", "204");
        Appointment a3 = new Appointment(p3, d3, "2026-12-29", "09:15", "305");
        Appointment[] appointments = {a1, a2, a3};

        System.out.println("=== Polymorphic displayInfo() ===");
        Person[] people = {p1, p2, p3, d1, d2, d3};
        for (Person person : people) {
            person.displayInfo();
        }

        System.out.println("\n=== Specialization update check ===");
        d1.setSpecialization("Interventional Cardiology");
        a1.displayInfo();

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            printMenu();
            int choice = readInt(scanner, "Choose option: ");

            switch (choice) {
                case 1 -> {
                    for (Patient p : patients) p.displayInfo();
                }
                case 2 -> {
                    for (Doctor d : doctors) d.displayInfo();
                }
                case 3 -> {
                    for (Department dept : departments) dept.displayInfo();
                }
                case 4 -> {
                    for (Appointment app : appointments) app.displayInfo();
                }
                case 5 -> {
                    int id = readInt(scanner, "Enter Person ID: ");
                    Person found = findPersonById(people, id);
                    if (found == null) {
                        System.out.println("Person with ID " + id + " not found.");
                    } else {
                        found.displayInfo();
                    }
                }
                case 6 -> {
                    int id = readInt(scanner, "Enter Patient ID: ");
                    Patient patient = findPatientById(patients, id);
                    if (patient == null) {
                        System.out.println("Patient not found.");
                    } else {
                        double amount = readDouble(scanner, "Charge amount: ");
                        if (patient.addCharge(amount)) {
                            System.out.println("Charge added. New balance: " + patient.getOutstandingBalance());
                        } else {
                            System.out.println("Invalid charge amount. Balance unchanged.");
                        }
                    }
                }
                case 7 -> {
                    int id = readInt(scanner, "Enter Patient ID: ");
                    Patient patient = findPatientById(patients, id);
                    if (patient == null) {
                        System.out.println("Patient not found.");
                    } else {
                        double amount = readDouble(scanner, "Payment amount: ");
                        if (patient.payBill(amount)) {
                            System.out.println("Payment accepted. New balance: " + patient.getOutstandingBalance());
                        } else {
                            System.out.println("Payment rejected. Balance unchanged.");
                        }
                    }
                }
                case 8 -> {
                    int id = readInt(scanner, "Enter Doctor ID: ");
                    Doctor doctor = findDoctorById(doctors, id);
                    if (doctor == null) {
                        System.out.println("Doctor not found.");
                    } else {
                        System.out.print("New specialization: ");
                        String spec = scanner.nextLine();
                        String oldSpec = doctor.getSpecialization();
                        doctor.setSpecialization(spec);
                        if (!oldSpec.equals(doctor.getSpecialization())) {
                            System.out.println("Specialization updated.");
                        } else {
                            System.out.println("Invalid specialization. Unchanged.");
                        }
                    }
                }
                case 0 -> {
                    running = false;
                    System.out.println("Exiting...");
                }
                default -> System.out.println("Invalid menu option.");
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n--- Hospital Menu ---");
        System.out.println("1 - Display all patients");
        System.out.println("2 - Display all doctors");
        System.out.println("3 - Display departments and their doctors");
        System.out.println("4 - Display appointments and their details");
        System.out.println("5 - Find a person by ID");
        System.out.println("6 - Add a patient charge");
        System.out.println("7 - Pay a patient bill");
        System.out.println("8 - Update a doctor's specialization");
        System.out.println("0 - Exit");
    }

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextInt()) {
                int val = scanner.nextInt();
                scanner.nextLine();
                return val;
            }
            System.out.println("Please enter a valid integer.");
            scanner.nextLine();
        }
    }

    private static double readDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextDouble()) {
                double val = scanner.nextDouble();
                scanner.nextLine();
                return val;
            }
            System.out.println("Please enter a valid number.");
            scanner.nextLine();
        }
    }

    private static Person findPersonById(Person[] people, int id) {
        for (Person p : people) {
            if (p.getId() == id) return p;
        }
        return null;
    }

    private static Patient findPatientById(Patient[] patients, int id) {
        for (Patient p : patients) {
            if (p.getId() == id) return p;
        }
        return null;
    }

    private static Doctor findDoctorById(Doctor[] doctors, int id) {
        for (Doctor d : doctors) {
            if (d.getId() == id) return d;
        }
        return null;
    }
}
