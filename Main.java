
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        PatientDAO dao = new PatientDAO();

        int choice;

        do {
            System.out.println("\n===== HOSPITAL PATIENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Register Patient");
            System.out.println("2. Display All Patients");
            System.out.println("3. Search Patient");
            System.out.println("4. Update Doctor Assignment");
            System.out.println("5. Delete Patient");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Patient ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Patient Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Disease: ");
                    String disease = sc.nextLine();

                    System.out.print("Enter Doctor Name: ");
                    String doctorName = sc.nextLine();

                    System.out.print("Enter Consultation Fee: ");
                    double fee = sc.nextDouble();

                    Patient p = new Patient(
                        id, name, age, disease, doctorName, fee
                    );

                    dao.registerPatient(p);
                    break;

                case 2:
                    dao.displayAllPatients();
                    break;

                case 3:
                    System.out.print("Enter Patient ID to search: ");
                    int searchId = sc.nextInt();

                    dao.searchPatient(searchId);
                    break;

                case 4:
                    System.out.print("Enter Patient ID: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter New Doctor Name: ");
                    String newDoctorName = sc.nextLine();

                    System.out.print("Enter Doctor Age: ");
                    int doctorAge = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Doctor Specialization: ");
                    String specialization = sc.nextLine();

                    System.out.print("Enter Consultation Fee: ");
                    double newFee = sc.nextDouble();

                    Doctor doctor = new Doctor(
                        newDoctorName, doctorAge, specialization, newFee
                    );

                    dao.updateDoctorAssignment(updateId, doctor);
                    break;

                case 5:
                    System.out.print("Enter Patient ID to delete: ");
                    int deleteId = sc.nextInt();

                    dao.deletePatient(deleteId);
                    break;

                case 6:
                    System.out.println("Exiting Hospital Management System...");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 6);

        sc.close();
    }
}
