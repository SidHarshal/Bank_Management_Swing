package Banking_System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class DashBoard {
    JPanel dashPanel;

    DashBoard(){
        dashPanel = new JPanel();
        dashPanel.setBounds(0, 0, 900, 600);
        dashPanel.setLayout(null);
        dashPanel.setBackground(new Color(100, 132, 179));
    }
}
