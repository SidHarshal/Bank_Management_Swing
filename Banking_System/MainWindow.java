package Banking_System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MainWindow{
    LoginPage login = new LoginPage();
    
    MainWindow(){
        JFrame frame = new JFrame("Banking System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(900,600);
        frame.setResizable(false);
        frame.setLayout(null);

        // Login Page
        frame.add(login.loginPanel);

        frame.setVisible(true);
    }

    public static void main(String[] args) {
        new MainWindow();
    }
}
