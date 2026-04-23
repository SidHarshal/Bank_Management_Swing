package Banking_System;

import java.util.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginPage {

    JPanel loginPanel;
    JLabel lName, lPassword;
    JTextField tName;
    JPasswordField tPassword; // 🔥 FIXED: changed to JPasswordField for better security
    JButton bLogin, bRegister;
    JLabel heading;
    UserService userService;

    // UserID and Username
    public static int CurrentuserId;
    public static String CurrentUsername;

    // 🔥 NEW: Needed for screen switching
    CardLayout cl;
    JPanel mainPanel;
    DashBoard dash;

    // 🔥 MODIFIED constructor (receives mainPanel + layout)
    LoginPage(JPanel mainPanel, CardLayout cl, DashBoard dash) {
        this.mainPanel = mainPanel;
        this.cl = cl;
        this.dash = dash;

        loginPanel = new JPanel();
        loginPanel.setBounds(0, 0, 900, 600);
        loginPanel.setLayout(null);
        loginPanel.setBackground(new Color(100, 132, 179));

        // User Service
        userService = new UserService();

        // Heading
        heading = new JLabel(" Login Page");
        heading.setFont(new Font("Arial", Font.BOLD, 40));
        heading.setBounds(330, 90, 245, 60);
        heading.setBorder(BorderFactory.createLineBorder(new Color(230, 240, 255), 5));
        heading.setForeground(new Color(230, 240, 255));
        heading.setBackground(new Color(80, 101, 133));
        heading.setOpaque(true);
        loginPanel.add(heading);

        // Inner Panel
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBounds(250, 175, 400, 250);
        panel.setBackground(new Color(230, 240, 255));
        panel.setBorder(BorderFactory.createLineBorder(new Color(80, 101, 133), 7));

        // Labels
        lName = new JLabel("Username");
        lName.setBounds(40, 40, 100, 30);
        lName.setFont(new Font("Arial", Font.BOLD, 20));
        panel.add(lName);

        lPassword = new JLabel("Password");
        lPassword.setBounds(40, 100, 100, 30);
        lPassword.setFont(new Font("Arial", Font.BOLD, 20));
        panel.add(lPassword);

        // Text fields
        tName = new JTextField();
        tName.setBounds(150, 35, 200, 40);
        tName.setText("Enter username"); // 🔥 FIXED: removed extra spaces
        tName.setForeground(Color.GRAY);

        tName.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) {
                if (tName.getText().trim().equals("Enter username")) {
                    tName.setText("");
                    tName.setForeground(Color.BLACK);
                }
            }

            public void focusLost(FocusEvent e) {
                if (tName.getText().trim().isEmpty()) {
                    tName.setText("Enter username");
                    tName.setForeground(Color.GRAY);
                }
            }
        });
        panel.add(tName);

        tPassword = new JPasswordField();
        tPassword.setBounds(150, 95, 200, 40);
        tPassword.setText("Enter password");
        tPassword.setForeground(Color.GRAY);

        // 🔥 IMPORTANT: show text instead of **** initially
        tPassword.setEchoChar((char) 0);

        tPassword.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) {
                if (String.valueOf(tPassword.getPassword()).equals("Enter password")) {
                    tPassword.setText("");
                    tPassword.setForeground(Color.BLACK);

                    // 🔥 Enable masking again
                    tPassword.setEchoChar('•');
                }
            }

            public void focusLost(FocusEvent e) {
                if (tPassword.getPassword().length == 0) {
                    tPassword.setText("Enter password");
                    tPassword.setForeground(Color.GRAY);

                    // 🔥 Disable masking for placeholder
                    tPassword.setEchoChar((char) 0);
                }
            }
        });
        panel.add(tPassword);

        loginPanel.add(panel);

        // Buttons
        bLogin = new JButton("Login");
        bLogin.setBounds(80, 180, 120, 40);
        bLogin.setFont(new Font("Arial", Font.BOLD, 15));
        bLogin.setBackground(new Color(29, 88, 184));
        bLogin.setForeground(Color.WHITE);
        bLogin.setFocusable(false);
        bLogin.addActionListener(this::logFunc);
        panel.add(bLogin);

        bRegister = new JButton("Register");
        bRegister.setBounds(220, 180, 120, 40);
        bRegister.setFont(new Font("Arial", Font.BOLD, 15));
        bRegister.setBackground(new Color(41, 143, 84));
        bRegister.setForeground(Color.WHITE);
        bRegister.setFocusable(false);
        bRegister.addActionListener(this::regFunc);
        panel.add(bRegister);
    }

    // 🔥 FIXED login logic
    public void logFunc(ActionEvent e) {
        String username = tName.getText().trim();
        String password = tPassword.getText().trim();

        // 🔥 Proper empty + placeholder check
        if (username.isEmpty() || password.isEmpty()
                || username.equals("Enter username")
                || password.equals("Enter password")) {

            JOptionPane.showMessageDialog(loginPanel, "Fields cannot be empty");
            return;
        }

        int userId = userService.login(username, password);
        if (userId != -1) {
            JOptionPane.showMessageDialog(loginPanel, "Login Successful");

            CurrentuserId = userId;
            CurrentUsername = username;

            // System.out.println("Logged in UserID: " + CurrentuserId);
            // System.out.println("Logged in Username: " + CurrentUsername);

            // Switch the Screen to Dashboard
            cl.show(mainPanel, "dashboard");
            dash.updateWelcome(); // Update welcome message with username
            dash.loadBalance(); // Load and display current balance
        } else {
            JOptionPane.showMessageDialog(loginPanel, "Invalid username or password");
        }
    }

    public void regFunc(ActionEvent e) {
        String username = tName.getText().trim();
        String password = tPassword.getText().trim();

        // 🔥 Proper empty + placeholder check
        if (username.isEmpty() || password.isEmpty()
                || username.equals("Enter username")
                || password.equals("Enter password")) {

            JOptionPane.showMessageDialog(loginPanel, "Fields cannot be empty");
            return;
        }

        if (userService.register(username, password)) {
            JOptionPane.showMessageDialog(loginPanel,
                    "Registration Successful\nYou can now login with your credentials");
        } else {
            JOptionPane.showMessageDialog(loginPanel, "Username already exists");
        }

    }
}