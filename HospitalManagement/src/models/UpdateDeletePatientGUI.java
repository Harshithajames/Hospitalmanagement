package models;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import models.Patient;
import models.PatientDAO;

public class UpdateDeletePatientGUI extends JFrame {
    private JTable patientTable;
    private JTextField nameField, ageField, genderField, symptomField;
    private DefaultTableModel model;

    public UpdateDeletePatientGUI() {
        setTitle("🩺 Update / Delete Patient");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel titleLabel = new JLabel("Update / Delete Patient", JLabel.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        panel.add(titleLabel, BorderLayout.NORTH);

        // Table model
        String[] columns = {"ID", "Name", "Age", "Gender", "Symptom"};
        model = new DefaultTableModel(columns, 0);
        patientTable = new JTable(model);
        patientTable.setRowHeight(25);
        loadPatients();

        patientTable.getSelectionModel().addListSelectionListener(e -> fillForm());

        JScrollPane scrollPane = new JScrollPane(patientTable);
        panel.add(scrollPane, BorderLayout.CENTER);

        // Form panel (for editing)
        JPanel formPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createTitledBorder("Edit Details"));

        formPanel.add(new JLabel("Name:"));
        nameField = new JTextField();
        formPanel.add(nameField);

        formPanel.add(new JLabel("Age:"));
        ageField = new JTextField();
        formPanel.add(ageField);

        formPanel.add(new JLabel("Gender:"));
        genderField = new JTextField();
        formPanel.add(genderField);

        formPanel.add(new JLabel("Symptom:"));
        symptomField = new JTextField();
        formPanel.add(symptomField);

        JButton updateBtn = new JButton("Update");
        JButton deleteBtn = new JButton("Delete");

        updateBtn.setBackground(new Color(0, 153, 76));
        updateBtn.setForeground(Color.WHITE);
        deleteBtn.setBackground(new Color(204, 0, 0));
        deleteBtn.setForeground(Color.WHITE);

        updateBtn.addActionListener(e -> updatePatient());
        deleteBtn.addActionListener(e -> deletePatient());

        formPanel.add(updateBtn);
        formPanel.add(deleteBtn);

        panel.add(formPanel, BorderLayout.SOUTH);

        add(panel);
    }

    private void loadPatients() {
        model.setRowCount(0);
        List<Patient> patients = PatientDAO.getAllPatients();
        for (Patient p : patients) {
            model.addRow(new Object[]{p.getId(), p.getName(), p.getAge(), p.getGender(), p.getSymptom()});
        }
    }

    private void fillForm() {
        int selectedRow = patientTable.getSelectedRow();
        if (selectedRow >= 0) {
            nameField.setText(model.getValueAt(selectedRow, 1).toString());
            ageField.setText(model.getValueAt(selectedRow, 2).toString());
            genderField.setText(model.getValueAt(selectedRow, 3).toString());
            symptomField.setText(model.getValueAt(selectedRow, 4).toString());
        }
    }

    private void updatePatient() {
        int selectedRow = patientTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Select a patient to update!");
            return;
        }

        int id = (int) model.getValueAt(selectedRow, 0);
        String name = nameField.getText();
        int age;
        try {
            age = Integer.parseInt(ageField.getText());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid age!");
            return;
        }
        String gender = genderField.getText();
        String symptom = symptomField.getText();

        Patient p = new Patient(id, name, age, gender, symptom);
        PatientDAO.updatePatient(p);
        JOptionPane.showMessageDialog(this, "✅ Patient updated successfully!");

        loadPatients();
    }

    private void deletePatient() {
        int selectedRow = patientTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Select a patient to delete!");
            return;
        }

        int id = (int) model.getValueAt(selectedRow, 0);
        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete this patient?", "Confirm Delete",
                JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            PatientDAO.deletePatient(id);
            JOptionPane.showMessageDialog(this, "🗑️ Patient deleted successfully!");
            loadPatients();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new UpdateDeletePatientGUI().setVisible(true));
    }
}

