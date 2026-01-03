package models;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class ViewDoctorsGUI extends JFrame {

    private JTable doctorTable;
    private DefaultTableModel tableModel;

    public ViewDoctorsGUI() {
        setTitle("👨‍⚕️ View Doctors");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setResizable(false);

        // Header
        JLabel headerLabel = new JLabel("Doctor Details", SwingConstants.CENTER);
        headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        headerLabel.setForeground(new Color(0, 102, 153));
        headerLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        add(headerLabel, BorderLayout.NORTH);

        // Table
        tableModel = new DefaultTableModel();
        doctorTable = new JTable(tableModel);
        doctorTable.setRowHeight(25);
        doctorTable.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        doctorTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 15));
        doctorTable.getTableHeader().setBackground(new Color(0, 102, 153));
        doctorTable.getTableHeader().setForeground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(doctorTable);
        add(scrollPane, BorderLayout.CENTER);

        // Load data from MySQL
        loadDoctorData();
    }

    private void loadDoctorData() {
        String url = "jdbc:mysql://localhost:3306/hospitaldb"; // your DB name
        String user = "root"; // your MySQL username
        String password = "root123"; // your MySQL password (if any)

        try (Connection con = DriverManager.getConnection(url, user, password);
             Statement st = con.createStatement()) {

            String query = "SELECT id, name, specialization, available_days,available_time FROM doctors";
            ResultSet rs = st.executeQuery(query);

            // Set table columns
            tableModel.setColumnIdentifiers(new Object[]{
                    "Doctor ID", "Name", "Specialization", "available_days", "available_time"
            });

            // Add rows
            tableModel.setRowCount(0);
            while (rs.next()) {
                tableModel.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("specialization"),
                        rs.getString("available_days"),
                        rs.getString("available_time")
                });
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                    "Error loading doctor data:\n" + e.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ViewDoctorsGUI().setVisible(true));
    }
}
