package models;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class PatientGUI extends JFrame {

    public PatientGUI() {
        setTitle("🧑‍⚕️ Patient Management");
        setSize(700, 500);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // Background panel
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(245, 250, 255));

        // Header label
        JLabel header = new JLabel("Patient Management Module", SwingConstants.CENTER);
        header.setFont(new Font("Segoe UI", Font.BOLD, 26));
        header.setForeground(new Color(0, 102, 153));
        header.setBorder(BorderFactory.createEmptyBorder(30, 0, 20, 0));
        panel.add(header, BorderLayout.NORTH);

        // Buttons section
        JPanel btnPanel = new JPanel(new GridLayout(4, 1, 18, 18));
        btnPanel.setOpaque(false);
        btnPanel.setBorder(BorderFactory.createEmptyBorder(40, 180, 40, 180));

        // Only 4 options now (no separate Delete)
        String[] actions = {"Add Patient", "View Patients", "Update/Delete Patient", "Back"};
        for (String text : actions) {
            JButton btn = createStyledButton(text);
            btnPanel.add(btn);
        }

        // Add button functionality
        Component[] comps = btnPanel.getComponents();
        ((JButton) comps[0]).addActionListener(e -> new AddPatientGUI().setVisible(true)); // Add Patient
        ((JButton) comps[1]).addActionListener(e -> new ViewPatientsGUI().setVisible(true)); // View
        ((JButton) comps[2]).addActionListener(e -> new UpdateDeletePatientGUI().setVisible(true)); // Update/Delete
        ((JButton) comps[3]).addActionListener(e -> dispose()); // Back

        panel.add(btnPanel, BorderLayout.CENTER);
        add(panel);
    }

    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 16));
        button.setBackground(Color.WHITE);
        button.setForeground(new Color(0, 102, 153));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createLineBorder(new Color(0, 102, 153), 2));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(200, 50));

        // Hover effect
        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                button.setBackground(new Color(0, 102, 153));
                button.setForeground(Color.WHITE);
            }

            public void mouseExited(MouseEvent e) {
                button.setBackground(Color.WHITE);
                button.setForeground(new Color(0, 102, 153));
            }
        });

        return button;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new PatientGUI().setVisible(true);
        });
    }
}
