package Banking_System;

import java.util.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginPage {
    JPanel loginPanel;
    JLabel lName, lPassword;
    JTextField tName, tPassword;
    JButton bLogin, bRegister;

    LoginPage() {
        // Main Window Panel
        loginPanel = new JPanel();
        loginPanel.setBounds(0, 0, 900, 600);
        loginPanel.setLayout(null);

        // Login Panel
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBounds(250, 175, 400, 250);
        panel.setBackground(Color.GRAY);

        // labels
        lName = new JLabel("Username");
        lName.setBounds(40, 40, 100, 30);
        lName.setFont(new Font("Arial", Font.BOLD, 20));
        panel.add(lName);

        lPassword = new JLabel("Password");
        lPassword.setBounds(40, 100, 100, 30);
        lPassword.setFont(new Font("Arial", Font.BOLD, 20));
        panel.add(lPassword);

        // text fields
        tName = new JTextField();
        tName.setBounds(150, 40, 200, 30);
        tName.setText("Enter username");
        tName.setForeground(Color.GRAY);
        tName.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) {
                if (tName.getText().equals("Enter username")) {
                    tName.setText("");
                    tName.setForeground(Color.BLACK);
                }
            }

            public void focusLost(FocusEvent e) {
                if (tName.getText().isEmpty()) {
                    tName.setText("Enter username");
                    tName.setForeground(Color.GRAY);
                }
            }
        });
        panel.add(tName);

        tPassword = new JTextField();
        tPassword.setBounds(150, 100, 200, 30);
        tPassword.setText("Enter password");
        tPassword.setForeground(Color.GRAY);
        tPassword.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) {
                if (tPassword.getText().equals("Enter password")) {
                    tPassword.setText("");
                    tPassword.setForeground(Color.BLACK);
                }
            }

            public void focusLost(FocusEvent e) {
                if (tPassword.getText().isEmpty()) {
                    tPassword.setText("Enter password");
                    tPassword.setForeground(Color.GRAY);
                }
            }
        });
        panel.add(tPassword);

        loginPanel.add(panel);

        loginPanel.setFocusable(true);

        SwingUtilities.invokeLater(() -> {
            loginPanel.requestFocusInWindow();
        });
    }
}