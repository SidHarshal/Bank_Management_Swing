package Banking_System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class DashBoard {
    JPanel dashPanel; // Main Panel for the dashboard
    JButton bWithdraw, bDeposit, bTransactions, bLogout, bBalance;
    JLabel welcomeLabel;

    DashBoard(){
        dashPanel = new JPanel();
        dashPanel.setBounds(0, 0, 900, 600);
        dashPanel.setLayout(null);
        dashPanel.setBackground(new Color(100, 132, 179));

        welcomeLabel = new JLabel("Welcome to the dashboard");
        welcomeLabel.setBounds(250, 50, 300, 30); // x, y, width, height

        dashPanel.add(welcomeLabel);


    }


}
