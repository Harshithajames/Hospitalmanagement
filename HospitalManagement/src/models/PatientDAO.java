package models;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PatientDAO {

    // 1. Add a new patient
    public static void addPatient(Patient patient) {
        String sql = "INSERT INTO patients (name, age, gender, symptom) VALUES (?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, patient.getName());
            pstmt.setInt(2, patient.getAge());
            pstmt.setString(3, patient.getGender());
            pstmt.setString(4, patient.getSymptom());

            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println("✅ Patient added successfully!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 2. Get all patients
    public static List<Patient> getAllPatients() {
        List<Patient> patients = new ArrayList<>();
        String sql = "SELECT * FROM patients";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Patient patient = new Patient(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("gender"),
                        rs.getString("symptom")
                );
                patients.add(patient);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return patients;
    }

    // 3. Update a patient
    public static void updatePatient(Patient patient) {
        String sql = "UPDATE patients SET name = ?, age = ?, gender = ?, symptom = ? WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, patient.getName());
            pstmt.setInt(2, patient.getAge());
            pstmt.setString(3, patient.getGender());
            pstmt.setString(4, patient.getSymptom());
            pstmt.setInt(5, patient.getId());

            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println("✅ Patient updated successfully!");
            } else {
                System.out.println("⚠️ Patient ID not found!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 4. Delete a patient
    public static void deletePatient(int id) {
        String sql = "DELETE FROM patients WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);

            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println("🗑️ Patient deleted successfully!");
            } else {
                System.out.println("⚠️ Patient ID not found!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 5. ✅ Get one patient by ID (for waiting queue or appointment check)
    public static Patient getPatientById(int id) {
        Patient patient = null;
        String sql = "SELECT * FROM patients WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                patient = new Patient(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("gender"),
                        rs.getString("symptom")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return patient;
    }
}