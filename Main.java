import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Doctor> doctors = new ArrayList<>();
        ArrayList<Appointment> appointments = new ArrayList<>();

        doctors.add(new Doctor(1, "Dr. Sharma", "Cardiologist"));
        doctors.add(new Doctor(2, "Dr. Khan", "Dentist"));
        doctors.add(new Doctor(3, "Dr. Mehta", "Neurologist"));

        int choice;

        do {
            System.out.println("\n===== DOCTOR APPOINTMENT MANAGEMENT SYSTEM =====");
            System.out.println("1. View Doctors");
            System.out.println("2. Book Appointment");
            System.out.println("3. View Appointments");
            System.out.println("4. Cancel Appointment");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch(choice) {

                case 1:
                    System.out.println("\nAvailable Doctors:");
                    for(Doctor d : doctors) {
                        d.displayDoctor();
                    }
                    break;

                case 2:
                    System.out.print("Enter Patient Name: ");
                    String pname = sc.nextLine();

                    System.out.print("Enter Doctor ID: ");
                    int did = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Appointment Date: ");
                    String date = sc.nextLine();

                    appointments.add(new Appointment(pname, did, date));
                    System.out.println("Appointment Booked Successfully!");
                    break;

                case 3:
                    System.out.println("\nAppointment List:");
                    for(Appointment a : appointments) {
                        a.displayAppointment();
                    }
                    break;

                case 4:
                    System.out.print("Enter Patient Name to Cancel Appointment: ");
                    String cancelName = sc.nextLine();

                    boolean removed = false;
                    for(int i=0; i<appointments.size(); i++) {
                        if(appointments.get(i).patientName.equalsIgnoreCase(cancelName)) {
                            appointments.remove(i);
                            removed = true;
                            System.out.println("Appointment Cancelled Successfully!");
                            break;
                        }
                    }

                    if(!removed) {
                        System.out.println("Appointment Not Found!");
                    }
                    break;

                case 5:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while(choice != 5);
    }
}
