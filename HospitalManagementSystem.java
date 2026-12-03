package HospitalManagementSystem;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class HospitalManagementSystem {
    private  static  final String url = "jdbc:mysql://127.0.0.1:3306/hospital";

    private static final String username = "root";

    private static final String password = "Admin@123";

    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        Scanner scanner = new Scanner(System.in);
        try {
            Connection connection = DriverManager.getConnection(url, username, password);
            Patient patient = new Patient(connection, scanner);
            Doctor doctor = new Doctor(connection);
            while (true) {
                System.out.println("HOSPITAL MANAGEMENT SYSTEMS ");
                System.out.println("1. Add Patient");
                System.out.println("2. View Patients");
                System.out.println("3. View Doctors");
                System.out.println("4. Book Appoinment");
                System.out.println("5. Exit");
                System.out.println("Enter Your Choice: ");
                int choice = scanner.nextInt();

                switch (choice) {
                    case 1:
                        // add patient
                        patient.addPatient();
                    case 2:
                        //view patient
                        patient.viewPatient();
                    case 3:
                        // view doctors
                        doctor.viewDoctors();
                    case 4:
                        // book appoinment

                    case 5:
                        return;
                    default:
                        System.out.println("Enter valid choice!!!");
                }

            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    public static void bookAppoinment(Patient patient, Doctor doctor, Connection connection, Scanner scanner) {
        System.out.print("Enter Patient Id: ");
        int patientId = scanner.nextInt();
        System.out.print("Enter Doctor Id: ");
        int doctorId = scanner.nextInt();
        System.out.print("Enter Appoinment date (YYYY-MM-DD): ");
        String appoinmentDate = scanner.next();
        if (patient.getPatientById(patientId) && doctor.getDoctorById(doctorId)) {
            if (checkDoctorAvailability(doctorId, appoinmentDate)) {
                String appoinmentQuery = "INSERT INTO apponments(patient_id, doctor_id, appoinment_date) VALUES(?, ?, ?)";
                try {
                    PreparedStatement preparedStatement = connection.prepareStatement(appoinmentQuery);
                    preparedStatement.setInt(1, patientId);
                    preparedStatement.setInt(2, doctorId);
                    preparedStatement.setString(3, appoinmentDate);
                    int rowsAffected = preparedStatement.executeUpdate();
                    if (rowsAffected>0) {
                        System.out.println("Appoinment Booked!");
                    } else {
                        System.out.println("Failed to Book Appoinment!");
                    }
                } catch (SQLException e) {
                    e.printStackTrace();
                }

            } else {
                System.out.println("Doctor not available on this date!!!");
            }

        } else {
            System.out.println("Enter doctor or patient does't exist!!!");
        }


    }

    public boolean checkDoctorAvailability(int doctorId, String appoinmentDate, )
}

