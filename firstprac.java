import java.util.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class TheFrame{
    JLabel l1;
    JButton b1, b2;

    public TheFrame(){
        JFrame frame = new JFrame("My First Frame");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 500);
        frame.setResizable(false);
        frame.setLayout(null);


        l1 = new JLabel("This is the Label");
        l1.setBounds(50, 50, 200, 30);
        frame.add(l1);

        b1 = new JButton("You Should Click Me");
        b1.setBounds(200, 50, 200, 30);
        b1.addActionListener(this:: clicked);
        frame.add(b1);

        b2 = new JButton("Don't Click Me");
        b2.setBounds(200, 100, 200, 30);
        b2.addActionListener(this:: clicked);
        frame.add(b2);

        frame.setVisible(true);
    }
    public void clicked(ActionEvent e){
        if(e.getSource() == b1){
            l1.setText("You Clicked the Button");
        }
        else{
            l1.setText("You didn't Click the Me :(");
        }
    }
}

public class firstprac {
    public static void main(String[] args) {
        TheFrame theFrame = new TheFrame();
    }
}

