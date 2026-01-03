package models;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class UpdateDeleteDoctorGUI extends JFrame {

    private JTable doctorTable;
    private DefaultTableModel tableModel;
    private JTextField txtName, txtSpecialization,  txtAvailableDays, txtAvailableTime;
    private JButton btnUpdate, btnDelete;
    private int selectedDoctorId = -1;

    public UpdateDeleteDoctorGUI() {
        setTitle("🩺 Update/Delete Doctor");
        setSize(950, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(mainPanel);

        // ======= Table =======
        tableModel = new DefaultTableModel();
        doctorTable = new JTable(tableModel);
        tableModel.setColumnIdentifiers(new Object[]{
                "Doctor ID", "Name", "Specialization",  "Available Days", "Available Time", "Active"
        });
        loadDoctorData();

        JScrollPane scrollPane = new JScrollPane(doctorTable);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // ======= Form Panel =======
        JPanel formPanel = new JPanel(new GridLayout(7, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createTitledBorder("Update Doctor Info"));
        formPanel.setBackground(new Color(240, 248, 255));

        formPanel.add(new JLabel("Name:"));
        txtName = new JTextField();
        formPanel.add(txtName);

        formPanel.add(new JLabel("Specialization:"));
        txtSpecialization = new JTextField();
        formPanel.add(txtSpecialization);


        formPanel.add(new JLabel("Available Days:"));
        txtAvailableDays = new JTextField();
        formPanel.add(txtAvailableDays);

        formPanel.add(new JLabel("Available Time:"));
        txtAvailableTime = new JTextField();
        formPanel.add(txtAvailableTime);

        btnUpdate = new JButton("Update");
        btnDelete = new JButton("Delete");
        formPanel.add(btnUpdate);
        formPanel.add(btnDelete);

        mainPanel.add(formPanel, BorderLayout.SOUTH);

        // ======= Table Click Listener =======
        doctorTable.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = doctorTable.getSelectedRow();
                if (row != -1) {
                    selectedDoctorId = (int) tableModel.getValueAt(row, 0);
                    txtName.setText(tableModel.getValueAt(row, 1).toString());
                    txtSpecialization.setText(tableModel.getValueAt(row, 2).toString());
                    txtAvailableDays.setText(tableModel.getValueAt(row, 4).toString());
                    txtAvailableTime.setText(tableModel.getValueAt(row, 5).toString());
                }
            }
        });

        // ======= Button Actions =======
        btnUpdate.addActionListener(e -> updateDoctor());
        btnDelete.addActionListener(e -> deleteDoctor());
    }

    // ======= Load Data from Database =======
    private void loadDoctorData() {
        tableModel.setRowCount(0);
        String url = "jdbc:mysql://localhost:3306/hospitaldb";
        String user = "root";
        String password = "root123";

        try (Connection con = DriverManager.getConnection(url, user, password);
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM doctors WHERE is_active = 1")) {

            while (rs.next()) {
                tableModel.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("specialization"),
                        rs.getString("available_days"),
                        rs.getString("available_time"),
                        rs.getBoolean("is_active") ? "Yes" : "No"
                });
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                    "Error loading doctors: " + e.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // ======= Update Doctor =======
    private void updateDoctor() {
        if (selectedDoctorId == -1) {
            JOptionPane.showMessageDialog(this, "Please select a doctor to update.");
            return;
        }

        String url = "jdbc:mysql://localhost:3306/hospitaldb";
        String user = "root";
        String password = "root123";

        String query = "UPDATE doctors SET  name=?, specialization=?,  available_days=?, available_time=? WHERE id=?";

        try (Connection con = DriverManager.getConnection(url, user, password);
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, txtName.getText());
            ps.setString(2, txtSpecialization.getText());
            ps.setString(3, txtAvailableDays.getText());
            ps.setString(4, txtAvailableTime.getText());
            ps.setInt(5, selectedDoctorId);

            int rows = ps.executeUpdate();
            if (rows > 0) {
                JOptionPane.showMessageDialog(this, "✅ Doctor details updated successfully!");
                loadDoctorData();
            } else {
                JOptionPane.showMessageDialog(this, "⚠️ No doctor found with this ID.");
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                    "Error updating doctor: " + e.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // ======= Delete Doctor =======
    private void deleteDoctor() {
        if (selectedDoctorId == -1) {
            JOptionPane.showMessageDialog(this, "Please select a doctor to delete.");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete this doctor?",
                "Confirm Deletion", JOptionPane.YES_NO_OPTION);

        if (confirm != JOptionPane.YES_OPTION) return;

        String url = "jdbc:mysql://localhost:3306/hospitaldb";
        String user = "root";
        String password = "root123";

        String query = "UPDATE doctors SET is_active = 0 WHERE id=?";

        try (Connection con = DriverManager.getConnection(url, user, password);
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, selectedDoctorId);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "🗑️ Doctor deleted successfully!");
            loadDoctorData();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                    "Error deleting doctor: " + e.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new UpdateDeleteDoctorGUI().setVisible(true));
    }
}
