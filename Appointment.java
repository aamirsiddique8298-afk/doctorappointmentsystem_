public class Appointment {
    String patientName;
    int doctorId;
    String appointmentDate;

    Appointment(String patientName, int doctorId, String appointmentDate) {
        this.patientName = patientName;
        this.doctorId = doctorId;
        this.appointmentDate = appointmentDate;
    }

    public void displayAppointment() {
        System.out.println("Patient Name: " + patientName);
        System.out.println("Doctor ID: " + doctorId);
        System.out.println("Appointment Date: " + appointmentDate);
        System.out.println("--------------------------");
    }
}
