package models;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import models.Patient;
import models.PatientDAO;

public class AddPatientGUI extends JFrame {

    private JTextField nameField, ageField, genderField, symptomField;

    public AddPatientGUI() {
        setTitle("➕ Add New Patient");
        setSize(400, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(6, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        JLabel nameLabel = new JLabel("Name:");
        nameField = new JTextField();

        JLabel ageLabel = new JLabel("Age:");
        ageField = new JTextField();

        JLabel genderLabel = new JLabel("Gender:");
        genderField = new JTextField();

        JLabel symptomLabel = new JLabel("Symptom:");
        symptomField = new JTextField();

        JButton saveBtn = new JButton("Save");
        JButton cancelBtn = new JButton("Cancel");

        // Add Action
        saveBtn.addActionListener(e -> savePatient());
        cancelBtn.addActionListener(e -> dispose());

        panel.add(nameLabel); panel.add(nameField);
        panel.add(ageLabel); panel.add(ageField);
        panel.add(genderLabel); panel.add(genderField);
        panel.add(symptomLabel); panel.add(symptomField);
        panel.add(saveBtn); panel.add(cancelBtn);

        add(panel);
    }

    private void savePatient() {
        try {
            String name = nameField.getText().trim();
            int age = Integer.parseInt(ageField.getText().trim());
            String gender = genderField.getText().trim();
            String symptom = symptomField.getText().trim();

            if (name.isEmpty() || gender.isEmpty() || symptom.isEmpty()) {
                JOptionPane.showMessageDialog(this, "⚠️ Please fill all fields!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Patient newPatient = new Patient(0, name, age, gender, symptom);
            PatientDAO.addPatient(newPatient);

            JOptionPane.showMessageDialog(this, "✅ Patient added successfully!");
            dispose();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "⚠️ Invalid age format!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AddPatientGUI().setVisible(true));
    }
}

