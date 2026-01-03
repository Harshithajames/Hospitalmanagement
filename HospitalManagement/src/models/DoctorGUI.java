package models;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class DoctorGUI extends JFrame {

    public DoctorGUI() {
        setTitle("👨‍⚕️ Doctor Management");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setResizable(false);

        // Main panel
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(240, 248, 255));

        // Header
        JLabel header = new JLabel("Doctor Management Module", SwingConstants.CENTER);
        header.setFont(new Font("Segoe UI", Font.BOLD, 22));
        header.setForeground(new Color(0, 102, 153));
        header.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        panel.add(header, BorderLayout.NORTH);

        // Buttons section
        JPanel btnPanel = new JPanel(new GridLayout(4, 1, 15, 15));
        btnPanel.setOpaque(false);
        btnPanel.setBorder(BorderFactory.createEmptyBorder(40, 120, 40, 120));

        // Buttons
        JButton btnAdd = createStyledButton("Add Doctor");
        JButton btnView = createStyledButton("View Doctors");
        JButton btnUpdateDelete = createStyledButton("Update/Delete Doctor");
        JButton btnBack = createStyledButton("Back");

        // Add actions
        btnAdd.addActionListener(e -> new AddDoctorGUI().setVisible(true));
        btnView.addActionListener(e -> new ViewDoctorsGUI().setVisible(true));
        btnUpdateDelete.addActionListener(e -> new UpdateDeleteDoctorGUI().setVisible(true));
        btnBack.addActionListener(e -> dispose());

        // Add buttons to panel
        btnPanel.add(btnAdd);
        btnPanel.add(btnView);
        btnPanel.add(btnUpdateDelete);
        btnPanel.add(btnBack);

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
        SwingUtilities.invokeLater(() -> new DoctorGUI().setVisible(true));
    }
}
