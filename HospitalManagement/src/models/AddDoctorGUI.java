package models;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class AddDoctorGUI extends JFrame {

    private JTextField nameField, specializationField, daysField, timeField;
    private JCheckBox activeCheckBox;

    public AddDoctorGUI() {
        setTitle("➕ Add Doctor");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setResizable(false);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(240, 248, 255));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel header = new JLabel("Add New Doctor", SwingConstants.CENTER);
        header.setFont(new Font("Segoe UI", Font.BOLD, 22));
        header.setForeground(new Color(0, 102, 153));

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(header, gbc);
        gbc.gridwidth = 1;

        // Name
        gbc.gridy++;
        panel.add(new JLabel("Name:"), gbc);
        gbc.gridx = 1;
        nameField = new JTextField(20);
        panel.add(nameField, gbc);

        // Specialization
        gbc.gridx = 0;
        gbc.gridy++;
        panel.add(new JLabel("Specialization:"), gbc);
        gbc.gridx = 1;
        specializationField = new JTextField(20);
        panel.add(specializationField, gbc);

        // Available Days
        gbc.gridx = 0;
        gbc.gridy++;
        panel.add(new JLabel("Available Days (e.g. Mon,Tue,Wed):"), gbc);
        gbc.gridx = 1;
        daysField = new JTextField(20);
        panel.add(daysField, gbc);

        // Available Time
        gbc.gridx = 0;
        gbc.gridy++;
        panel.add(new JLabel("Available Time (e.g. 10:00-16:00):"), gbc);
        gbc.gridx = 1;
        timeField = new JTextField(20);
        panel.add(timeField, gbc);

        // Active checkbox
        gbc.gridx = 0;
        gbc.gridy++;
        panel.add(new JLabel("Is Active:"), gbc);
        gbc.gridx = 1;
        activeCheckBox = new JCheckBox("Active");
        activeCheckBox.setSelected(true);
        panel.add(activeCheckBox, gbc);

        // Save button
        gbc.gridx = 0;
        gbc.gridy++;
        gbc.gridwidth = 2;
        JButton saveBtn = new JButton("💾 Save Doctor");
        saveBtn.setBackground(new Color(0, 102, 153));
        saveBtn.setForeground(Color.WHITE);
        saveBtn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        panel.add(saveBtn, gbc);

        saveBtn.addActionListener(e -> saveDoctor());

        add(panel);
    }

    private void saveDoctor() {
        String name = nameField.getText().trim();
        String specialization = specializationField.getText().trim();
        String availableDays = daysField.getText().trim();
        String availableTime = timeField.getText().trim();
        boolean isActive = activeCheckBox.isSelected();

        if (name.isEmpty() || specialization.isEmpty() || availableDays.isEmpty() || availableTime.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Update this as per your actual DB setup
        String url = "jdbc:mysql://localhost:3306/hospitaldb";
        String user = "root";
        String password = "root123";

        try (Connection con = DriverManager.getConnection(url, user, password);
             PreparedStatement ps = con.prepareStatement(
                     "INSERT INTO doctors (name, specialization, available_days, available_time, is_active) VALUES (?, ?, ?, ?, ?)")) {

            ps.setString(1, name);
            ps.setString(2, specialization);
            ps.setString(3, availableDays);
            ps.setString(4, availableTime);
            ps.setBoolean(5, isActive);
            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "Doctor added successfully!");
            dispose();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Database Error: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AddDoctorGUI().setVisible(true));
    }
}
