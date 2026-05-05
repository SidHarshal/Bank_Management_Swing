package Banking_System;

import java.util.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginPage {

    JPanel loginPanel;
    JLabel lName, lPassword;
    JTextField tName;
    JPasswordField tPassword; // FIXED: changed to JPasswordField for better security
    JButton bLogin, bRegister;
    JLabel heading;
    UserService userService;
    JLabel loadingLabel;

    // UserID and Username
    public static int CurrentuserId;
    public static String CurrentUsername;

    // Needed for screen switching
    CardLayout cl;
    JPanel mainPanel;
    DashBoard dash;

    // MODIFIED constructor (receives mainPanel + layout)

    LoginPage(JPanel mainPanel, CardLayout cl, DashBoard dash) {
        this.mainPanel = mainPanel;
        this.cl = cl;
        this.dash = dash;

        loginPanel = new JPanel();
        loginPanel.setBounds(0, 0, 900, 600);
        loginPanel.setLayout(new GridLayout(1, 2)); // CHANGED: split layout

        // User Service
        userService = new UserService();

        // LEFT PANEL (IMAGE / BRANDING)

        JPanel leftPanel = new JPanel();
        leftPanel.setBackground(new Color(40, 75, 140));
        leftPanel.setLayout(null);

        JLabel appName = new JLabel("My Bank");
        appName.setBounds(80, 200, 250, 50);
        appName.setForeground(Color.WHITE);
        appName.setFont(new Font("Segoe UI", Font.BOLD, 32));

        JLabel tagline = new JLabel("Secure Banking System");
        tagline.setBounds(80, 260, 250, 30);
        tagline.setForeground(Color.WHITE);

        // image path
        ImageIcon icon = new ImageIcon(getClass().getResource("/Banking_System/assets/Bank_Login_Image.png"));

        // Scaling image to fit left panel properly
        Image img = icon.getImage().getScaledInstance(450, 600, Image.SCALE_SMOOTH);

        JLabel image = new JLabel(new ImageIcon(img));
        image.setBounds(0, 0, 450, 600);

        leftPanel.add(image);
        leftPanel.add(appName);
        leftPanel.add(tagline);

        // RIGHT PANEL (LOGIN FORM)
        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(null);
        rightPanel.setBackground(new Color(245, 247, 250));

        // Heading
        heading = new JLabel("Login");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 28));
        heading.setBounds(150, 80, 200, 40);
        rightPanel.add(heading);

        // Labels
        lName = new JLabel("Username");
        lName.setBounds(80, 150, 100, 30);
        lName.setFont(new Font("Arial", Font.BOLD, 16));
        rightPanel.add(lName);

        lPassword = new JLabel("Password");
        lPassword.setBounds(80, 220, 100, 30);
        lPassword.setFont(new Font("Arial", Font.BOLD, 16));
        rightPanel.add(lPassword);

        // Text fields
        tName = new JTextField();
        tName.setBounds(180, 145, 220, 40);
        tName.setText("Enter username");
        tName.setForeground(Color.GRAY);
        tName.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));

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
        rightPanel.add(tName);

        tPassword = new JPasswordField();
        tPassword.setBounds(180, 215, 220, 40);
        tPassword.setText("Enter password");
        tPassword.setForeground(Color.GRAY);
        tPassword.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));

        tPassword.setEchoChar((char) 0);

        tPassword.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) {
                if (String.valueOf(tPassword.getPassword()).equals("Enter password")) {
                    tPassword.setText("");
                    tPassword.setForeground(Color.BLACK);
                    tPassword.setEchoChar('•');
                }
            }

            public void focusLost(FocusEvent e) {
                if (tPassword.getPassword().length == 0) {
                    tPassword.setText("Enter password");
                    tPassword.setForeground(Color.GRAY);
                    tPassword.setEchoChar((char) 0);
                }
            }
        });
        rightPanel.add(tPassword);

        // BOTTOM INFO PANEL

        JPanel infoPanel = new JPanel();
        infoPanel.setBounds(80, 400, 320, 120);
        infoPanel.setBackground(new Color(230, 235, 245));
        infoPanel.setLayout(null);

        // Title
        JLabel infoTitle = new JLabel("Why choose us?");
        infoTitle.setBounds(10, 5, 200, 25);
        infoTitle.setFont(new Font("Segoe UI", Font.BOLD, 14));

        // Info text
        JLabel infoText = new JLabel(
                "<html>• Secure transactions<br>• Fast transfers<br>• Easy account management</html>");
        infoText.setBounds(10, 30, 300, 80);
        infoText.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        infoPanel.add(infoTitle);
        infoPanel.add(infoText);

        rightPanel.add(infoPanel);

        // Buttons
        bLogin = new JButton("Login");
        bLogin.setBounds(100, 300, 120, 40);
        bLogin.setFont(new Font("Arial", Font.BOLD, 15));
        bLogin.setBackground(new Color(40, 75, 140));
        bLogin.setForeground(Color.WHITE);
        bLogin.setFocusable(false);
        bLogin.addActionListener(this::logFunc);

        bRegister = new JButton("Register");
        bRegister.setBounds(240, 300, 120, 40);
        bRegister.setFont(new Font("Arial", Font.BOLD, 15));
        bRegister.setBackground(new Color(41, 143, 84));
        bRegister.setForeground(Color.WHITE);
        bRegister.setFocusable(false);
        bRegister.addActionListener(this::regFunc);

        loadingLabel = new JLabel("");
        loadingLabel.setBounds(100, 350, 300, 30);
        loadingLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        loadingLabel.setForeground(new Color(40, 75, 140));
        rightPanel.add(loadingLabel);

        rightPanel.add(bLogin);
        rightPanel.add(bRegister);

        // ======================
        // ADD PANELS
        // ======================
        loginPanel.add(leftPanel);
        loginPanel.add(rightPanel);
    }

    // FIXED login logic
    public void logFunc(ActionEvent e) {

        bLogin.setEnabled(false);
        loadingLabel.setText("Logging in...");

        new Thread(() -> {

            String username = tName.getText().trim();
            String password = String.valueOf(tPassword.getPassword()).trim();

            if (username.isEmpty() || password.isEmpty()
                    || username.equals("Enter username")
                    || password.equals("Enter password")) {

                SwingUtilities.invokeLater(() -> {
                    JOptionPane.showMessageDialog(loginPanel, "Fields cannot be empty");
                    loadingLabel.setText("");
                    bLogin.setEnabled(true);
                });
                return;
            }

            int userId = userService.login(username, password);

            SwingUtilities.invokeLater(() -> {

                loadingLabel.setText("");
                bLogin.setEnabled(true);

                if (userId != -1) {
                    JOptionPane.showMessageDialog(loginPanel, "Login Successful");

                    CurrentuserId = userId;
                    CurrentUsername = username;

                    cl.show(mainPanel, "dashboard");
                    dash.updateWelcome();
                    dash.loadBalance();

                } else {
                    JOptionPane.showMessageDialog(loginPanel, "Invalid username or password");
                }
            });

        }).start();
    }

    public void regFunc(ActionEvent e) {

        bRegister.setEnabled(false);
        loadingLabel.setText("Registering...");

        new Thread(() -> {

            String username = tName.getText().trim();
            String password = String.valueOf(tPassword.getPassword()).trim();

            if (username.isEmpty() || password.isEmpty()
                    || username.equals("Enter username")
                    || password.equals("Enter password")) {

                SwingUtilities.invokeLater(() -> {
                    JOptionPane.showMessageDialog(loginPanel, "Fields cannot be empty");
                    loadingLabel.setText("");
                    bRegister.setEnabled(true);
                });
                return;
            }

            boolean success = userService.register(username, password);

            SwingUtilities.invokeLater(() -> {

                loadingLabel.setText("");
                bRegister.setEnabled(true);

                if (success) {
                    JOptionPane.showMessageDialog(loginPanel,
                            "Registration Successful\nYou can now login");
                } else {
                    JOptionPane.showMessageDialog(loginPanel, "Username already exists");
                }
            });

        }).start();
    }
}