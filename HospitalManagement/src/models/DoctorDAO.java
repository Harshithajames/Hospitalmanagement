package models;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DoctorDAO {

    // ✅ 1. Add doctor
    public static void addDoctor(Doctor doctor) {
        String sql = "INSERT INTO doctors (name, specialization, available_days, available_time, is_active) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, doctor.getName());
            pstmt.setString(2, doctor.getSpecialization());
            pstmt.setString(3, doctor.getAvailableDays());
            pstmt.setString(4, doctor.getAvailableTime());
            pstmt.setBoolean(5, doctor.isActive());

            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println("✅ Doctor added successfully!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ✅ 2. Get all doctors
    public static List<Doctor> getAllDoctors() {
        List<Doctor> doctors = new ArrayList<>();
        String sql = "SELECT * FROM doctors";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Doctor doctor = new Doctor(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("specialization"),
                        rs.getString("available_days"),
                        rs.getString("available_time"),
                        rs.getBoolean("is_active")
                );
                doctors.add(doctor);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return doctors;
    }

    // ✅ 3. Update doctor
    public static void updateDoctor(Doctor doctor) {
        String sql = "UPDATE doctors SET name = ?, specialization = ?, available_days = ?, available_time = ? WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, doctor.getName());
            pstmt.setString(2, doctor.getSpecialization());
            pstmt.setString(3, doctor.getAvailableDays());
            pstmt.setString(4, doctor.getAvailableTime());
            pstmt.setInt(5, doctor.getId());

            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println("✅ Doctor updated successfully!");
            } else {
                System.out.println("⚠ Doctor ID not found!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ✅ 4. Soft delete doctor (Mark inactive)
    public static void softDeleteDoctor(int id) {
        String sql = "UPDATE doctors SET is_active = FALSE WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);

            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println("🗑 Doctor soft-deleted!");
            } else {
                System.out.println("⚠ Doctor ID not found!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ✅ 5. Get doctor by ID (Fix for Main.java error)
    public static Doctor getDoctorById(int id) {
        Doctor doctor = null;
        String sql = "SELECT * FROM doctors WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                doctor = new Doctor(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("specialization"),
                        rs.getString("available_days"),
                        rs.getString("available_time"),
                        rs.getBoolean("is_active")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return doctor;
    }
}
