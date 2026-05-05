package Banking_System;

import javax.swing.*;
import java.awt.*;

public class MainWindow {

    JFrame frame;
    CardLayout cl; // 🔥 NEW: Layout to switch screens
    JPanel mainPanel; // 🔥 NEW: Container holding all screens

    LoginPage login;
    DashBoard dash;
    TransactionPage transactionPage;

    MainWindow() {
        frame = new JFrame("Banking System");
        frame.setSize(900, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);

        // Image Icon
        
        ImageIcon icon = new ImageIcon(
                MainWindow.class.getResource("/Banking_System/assets/Bank_logo.png"));
        frame.setIconImage(icon.getImage());
        
        frame.setIconImage(icon.getImage());

        // 🔥 NEW: CardLayout setup
        cl = new CardLayout();
        mainPanel = new JPanel(cl);

        // Create transaction page
        transactionPage = new TransactionPage(mainPanel, cl);

        // 🔥 Create dashboard first
        dash = new DashBoard(mainPanel, cl, transactionPage);

        // 🔥 Pass mainPanel + layout to login page
        login = new LoginPage(mainPanel, cl, dash);

        // 🔥 Add screens to main panel
        mainPanel.add(login.loginPanel, "login");
        mainPanel.add(dash.dashPanel, "dashboard");
        mainPanel.add(transactionPage.panel, "transactions");

        // cl.show(mainPanel, "dashboard"); // Show dashboard for testing (Temp)

        // 🔥 Add main panel to frame
        frame.add(mainPanel);

        frame.setVisible(true);
    }

    public static void main(String[] args) {
        new MainWindow();
    }
}