package Hospital;

public class Appointment {
    private final Patient patient;
    private final Doctor doctor;
    private final AppointmentDetails details;

    public Appointment(Patient patient, Doctor doctor, String date, String time, String room) {
        this.patient = patient;
        this.doctor = doctor;
        this.details = new AppointmentDetails(date, time, room);
    }

    public Patient getPatient() {
        return patient;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public AppointmentDetails getDetails() {
        return details;
    }

    public void displayInfo() {
        String pInfo = (patient != null)
                ? patient.getName() + " (ID " + patient.getId() + ")"
                : "None";
        String dInfo = (doctor != null)
                ? doctor.getName() + " (ID " + doctor.getId() + ", spec: " + doctor.getSpecialization() + ")"
                : "None";
        System.out.println("Appointment: " + details + " | Patient: " + pInfo + " | Doctor: " + dInfo);
    }
}
