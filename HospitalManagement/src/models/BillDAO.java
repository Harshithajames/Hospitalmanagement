package models;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class BillDAO {

    // 1. Add new bill
    public static void addBill(Bill bill) {
        String sql = "INSERT INTO billing (patient_id, doctor_id, total_amount, billing_date) VALUES (?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, bill.getPatientId());
            pstmt.setInt(2, bill.getDoctorId());
            pstmt.setDouble(3, bill.getTotalAmount());

            // ✅ Convert LocalDate to java.sql.Date
            java.sql.Date sqlDate = java.sql.Date.valueOf(bill.getBillingDate());
            pstmt.setDate(4, sqlDate);

            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println("✅ Billing record added successfully!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 2. View all bills
    public static List<Bill> getAllBills() {
        List<Bill> bills = new ArrayList<>();
        String sql = "SELECT * FROM billing";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                Bill bill = new Bill(
                        rs.getInt("id"),
                        rs.getInt("patient_id"),
                        rs.getInt("doctor_id"),
                        rs.getDouble("total_amount"),
                        rs.getDate("billing_date").toLocalDate() // ✅ Convert SQL Date to LocalDate
                );
                bills.add(bill);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return bills;
    }

    // 3. Delete bill
    public static void deleteBill(int id) {
        String sql = "DELETE FROM billing WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            int rows = pstmt.executeUpdate();

            if (rows > 0) {
                System.out.println("🧾 Bill deleted successfully!");
            } else {
                System.out.println("⚠️ Bill ID not found!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
