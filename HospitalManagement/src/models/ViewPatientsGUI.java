package models;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import models.Patient;
import models.PatientDAO;

public class ViewPatientsGUI extends JFrame {

    private JTable patientTable;

    public ViewPatientsGUI() {
        setTitle("👥 View All Patients");
        setSize(700, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        // Layout
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel titleLabel = new JLabel("List of Patients", JLabel.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        panel.add(titleLabel, BorderLayout.NORTH);

        // Table
        String[] columns = {"ID", "Name", "Age", "Gender", "Symptom"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        patientTable = new JTable(model);
        patientTable.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        patientTable.setRowHeight(25);

        // Fetch data
        loadPatientData(model);

        JScrollPane scrollPane = new JScrollPane(patientTable);
        panel.add(scrollPane, BorderLayout.CENTER);

        JButton closeBtn = new JButton("Close");
        closeBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        closeBtn.addActionListener(e -> dispose());
        panel.add(closeBtn, BorderLayout.SOUTH);

        add(panel);
    }

    private void loadPatientData(DefaultTableModel model) {
        List<Patient> patients = PatientDAO.getAllPatients();
        for (Patient p : patients) {
            model.addRow(new Object[]{
                    p.getId(),
                    p.getName(),
                    p.getAge(),
                    p.getGender(),
                    p.getSymptom()
            });
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ViewPatientsGUI().setVisible(true));
    }
}
