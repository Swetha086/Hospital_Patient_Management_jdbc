
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PatientDAO {

    public void registerPatient(Patient p) {

        String sql = "INSERT INTO patients VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, p.getPatientId());
            ps.setString(2, p.getName());
            ps.setInt(3, p.getAge());
            ps.setString(4, p.getDisease());
            ps.setString(5, p.getDoctorName());
            ps.setDouble(6, p.getConsultationFee());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Patient registered successfully!");
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void displayAllPatients() {

        String sql = "SELECT * FROM patients";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            boolean found = false;

            while (rs.next()) {
                found = true;

                System.out.println("\nPatient ID: " + rs.getInt("patientId"));
                System.out.println("Patient Name: " + rs.getString("patientName"));
                System.out.println("Age: " + rs.getInt("age"));
                System.out.println("Disease: " + rs.getString("disease"));
                System.out.println("Doctor: " + rs.getString("doctorName"));
                System.out.println("Consultation Fee: " + rs.getDouble("consultationFee"));
            }

            if (!found) {
                System.out.println("No patient records found.");
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void searchPatient(int patientId) {

        String sql = "SELECT * FROM patients WHERE patientId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, patientId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    System.out.println("\nPatient ID: " + rs.getInt("patientId"));
                    System.out.println("Patient Name: " + rs.getString("patientName"));
                    System.out.println("Age: " + rs.getInt("age"));
                    System.out.println("Disease: " + rs.getString("disease"));
                    System.out.println("Doctor: " + rs.getString("doctorName"));
                    System.out.println("Consultation Fee: " + rs.getDouble("consultationFee"));
                } else {
                    System.out.println("Patient not found.");
                }
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void updateDoctorAssignment(int patientId, Doctor doctor) {

        String sql = "UPDATE patients SET doctorName = ?, consultationFee = ? WHERE patientId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, doctor.getName());
            ps.setDouble(2, doctor.getConsultationFee());
            ps.setInt(3, patientId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Doctor assignment updated successfully!");
            } else {
                System.out.println("Patient not found.");
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void deletePatient(int patientId) {

        String sql = "DELETE FROM patients WHERE patientId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, patientId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Patient deleted successfully!");
            } else {
                System.out.println("Patient not found.");
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
