package Banking_System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class DashBoard {

    JPanel dashPanel; // Main Panel for the dashboard
    JPanel contentPanel, sideBar; // Panel to hold buttons
    JButton bDeposit, bWithdraw, bTransfer, bTransactions, bLogout, bRefresh;
    JButton cDeposit, cWithdraw, cTransfer; // 🔥 Card buttons (separate)
    JLabel welcomeLabel, balanceLabel;
    JLabel time;
    AccountService accountService;

    JPanel mainPanel;
    CardLayout cl;
    TransactionPage transactionPage; // Reference to transaction page for refreshing

    DashBoard(JPanel mainPanel, CardLayout cl, TransactionPage transactionPage) {
        this.mainPanel = mainPanel;
        this.cl = cl;
        this.transactionPage = transactionPage;

        // Intializing services
        accountService = new AccountService();

        // MAIN PANEL
        dashPanel = new JPanel();
        dashPanel.setLayout(null);
        dashPanel.setBackground(new Color(230, 235, 245));

        // ======================
        // 🔵 SIDEBAR
        // ======================
        sideBar = new JPanel(); // ✅ FIXED NAME
        sideBar.setLayout(null);
        sideBar.setBounds(0, 0, 200, 600);
        sideBar.setBackground(new Color(40, 75, 140));

        JLabel title = new JLabel("My Bank");
        title.setBounds(40, 30, 120, 30);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        sideBar.add(title);

        // Buttons
        bDeposit = createSidebarButton("Deposit", 100);
        bWithdraw = createSidebarButton("Withdraw", 150);
        bTransfer = createSidebarButton("Transfer", 200);
        bTransactions = createSidebarButton("Transactions", 250);
        bLogout = createSidebarButton("Logout", 450);

        bDeposit.addActionListener(this::handleDeposit);
        bWithdraw.addActionListener(this::handleWithdraw);
        bTransfer.addActionListener(this::handleTransfer);

        sideBar.add(bDeposit);
        sideBar.add(bWithdraw);
        sideBar.add(bTransfer);
        sideBar.add(bTransactions);
        sideBar.add(bLogout);

        // ======================
        // ⚪ CONTENT PANEL
        // ======================
        contentPanel = new JPanel();
        contentPanel.setLayout(null);
        contentPanel.setBounds(200, 0, 700, 600);
        contentPanel.setBackground(new Color(230, 235, 245));

        // Welcome
        welcomeLabel = new JLabel("Welcome, " + LoginPage.CurrentUsername);
        welcomeLabel.setBounds(50, 30, 400, 30);
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 22));
        contentPanel.add(welcomeLabel);

        // Balance Box
        JPanel balancePanel = new JPanel();
        balancePanel.setBounds(50, 80, 600, 120);
        balancePanel.setBackground(new Color(50, 100, 180));
        balancePanel.setLayout(null);

        JLabel balText = new JLabel("Current Balance");
        balText.setBounds(20, 20, 200, 20);
        balText.setForeground(Color.WHITE);

        balanceLabel = new JLabel("₹ 0.00");
        balanceLabel.setBounds(20, 50, 300, 40);
        balanceLabel.setFont(new Font("Arial", Font.BOLD, 28));
        balanceLabel.setForeground(Color.WHITE);

        bRefresh = new JButton("Refresh");
        bRefresh.setBounds(450, 40, 100, 30);
        bRefresh.setFocusable(false);

        balancePanel.add(balText);
        balancePanel.add(balanceLabel);
        balancePanel.add(bRefresh);

        contentPanel.add(balancePanel);

        // ======================
        // ACTION BUTTONS (cards style)
        // ======================
        cDeposit = createCardButton("Deposit", 50);
        cWithdraw = createCardButton("Withdraw", 250);
        cTransfer = createCardButton("Transfer", 450);

        cDeposit.addActionListener(this::handleDeposit);
        cWithdraw.addActionListener(this::handleWithdraw);
        cTransfer.addActionListener(this::handleTransfer);

        // ======================
        // 🔽 BOTTOM INFO PANEL (fills empty space)
        // ======================
        JPanel bottomPanel = new JPanel();
        bottomPanel.setBounds(50, 410, 600, 120);
        bottomPanel.setBackground(new Color(210, 220, 235));
        bottomPanel.setLayout(null);

        // Left side info
        JLabel security = new JLabel("🔒 Your account is secure");
        security.setBounds(20, 20, 300, 25);
        security.setFont(new Font("Arial", Font.BOLD, 14));

        JLabel info = new JLabel("All transactions are encrypted and protected.");
        info.setBounds(20, 50, 350, 20);
        info.setFont(new Font("Arial", Font.PLAIN, 13));

        // Right side info
        JLabel date = new JLabel("Date: " + java.time.LocalDate.now());
        date.setBounds(400, 20, 180, 20);

        time = new JLabel();
        time.setBounds(400, 50, 180, 20);

        // Add to panel
        bottomPanel.add(security);
        bottomPanel.add(info);
        bottomPanel.add(date);
        bottomPanel.add(time);

        contentPanel.add(bottomPanel);

        contentPanel.add(cDeposit);
        contentPanel.add(cWithdraw);
        contentPanel.add(cTransfer);

        // ======================
        // LOGOUT ACTION
        // ======================
        // Action Events
        bLogout.addActionListener(e -> {
            cl.show(mainPanel, "login");
            LoginPage.CurrentuserId = 0;
            LoginPage.CurrentUsername = null;
        });

        bRefresh.addActionListener(e -> {
            loadBalance();
             transactionPage.refresh();
        });

        bTransactions.addActionListener(e -> {
            cl.show(mainPanel, "transactions");
            transactionPage.refresh();
        });

        // Start the clock
        startClock();

        // ======================
        // ADD TO MAIN PANEL
        // ======================
        dashPanel.add(sideBar);
        dashPanel.add(contentPanel);
    }

    // 🔹 Sidebar Button
    private JButton createSidebarButton(String text, int y) {
        JButton btn = new JButton(text);
        btn.setBounds(20, y, 160, 35);
        btn.setFocusPainted(false);
        btn.setFocusable(false);
        return btn;
    }

    // 🔹 Card Style Button
    private JButton createCardButton(String text, int x) {
        JButton btn = new JButton(text);
        btn.setFocusable(false);
        btn.setBounds(x, 250, 150, 100);
        btn.setFont(new Font("Arial", Font.BOLD, 14));
        return btn;
    }

    // Action Handlers (for card buttons)
    public void handleDeposit(ActionEvent e) {
        String input = JOptionPane.showInputDialog("Enter amount to deposit:");

        try {
            double amount = Double.parseDouble(input);

            if (accountService.deposit(LoginPage.CurrentuserId, amount)) {
                JOptionPane.showMessageDialog(null, "Deposit Successful");
                bRefresh.doClick();
            } else {
                JOptionPane.showMessageDialog(null, "Invalid Amount\nOR\nCould not process deposit");
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Invalid Input");
        }
    }

    public void handleWithdraw(ActionEvent e) {
        String input = JOptionPane.showInputDialog("Enter amount to withdraw:");

        try {
            double amount = Double.parseDouble(input);

            if (accountService.withdraw(LoginPage.CurrentuserId, amount)) {
                JOptionPane.showMessageDialog(null, "Withdrawal Successful");
                bRefresh.doClick();
            } else {
                JOptionPane.showMessageDialog(null, "Invalid Amount or Insufficient Balance");
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Invalid Input");
        }
    }

    public void handleTransfer(ActionEvent e) {

        JTextField recipientField = new JTextField();
        JTextField amountField = new JTextField();
        JPasswordField passwordField = new JPasswordField();

        Object[] message = {
                "Recipient Username:", recipientField,
                "Amount:", amountField,
                "Enter Password:", passwordField
        };

        int option = JOptionPane.showConfirmDialog(null, message, "Transfer Funds", JOptionPane.OK_CANCEL_OPTION);

        if (option == JOptionPane.OK_OPTION) {

            String recipient = recipientField.getText().trim();
            String amountStr = amountField.getText().trim();
            String password = new String(passwordField.getPassword());

            try {
                double amount = Double.parseDouble(amountStr);

                // 🔥 Verify password first
                UserService userService = new UserService();
                int check = userService.login(LoginPage.CurrentUsername, password);

                if (check == -1) {
                    JOptionPane.showMessageDialog(null, "Wrong Password");
                    return;
                }

                // 🔥 Perform transfer
                if (accountService.transfer(LoginPage.CurrentuserId, recipient, amount)) {
                    JOptionPane.showMessageDialog(null, "Transfer Successful");
                    bRefresh.doClick();
                } else {
                    JOptionPane.showMessageDialog(null, "Transfer Failed");
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Invalid Input");
            }
        }
    }

    public void updateWelcome() {
        welcomeLabel.setText("Welcome, " + LoginPage.CurrentUsername);
    }

    public void loadBalance() {

        new Thread(() -> {

            double balance = accountService.getBalance(LoginPage.CurrentuserId);

            SwingUtilities.invokeLater(() -> {
                balanceLabel.setText("₹ " + String.format("%.2f", balance));
            });

        }).start();
    }

    public void startClock() {
        javax.swing.Timer timer = new javax.swing.Timer(1000, e -> {
            String currentTime = java.time.LocalTime.now()
                    .format(java.time.format.DateTimeFormatter.ofPattern("hh:mm:ss a"));

            time.setText("Time: " + currentTime);
        });
        timer.start();
    }
}