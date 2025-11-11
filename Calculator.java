import javax.swing.*;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
public class Calculator extends JFrame {

    JLabel l1,l2,l3;
    JTextField j1,j2;
    JButton b1;


    public void setComponent()
    {
        l1 = new JLabel("First number");
        l2 = new JLabel("Second number");
        l3 = new JLabel();

        j1 = new JTextField();
        j2 = new JTextField();

        b1 = new JButton("Add");

        add(l1);
        add(l2);
        add(l3);
        add(j1);
        add(j2);
        add(b1);
        
        setLayout(null);
        l1.setBounds(50, 50, 100, 20);
        j1.setBounds(180, 50, 100, 20);

        l2.setBounds(50, 100, 100, 20);
        j2.setBounds(180, 100, 100, 20);

        b1.setBounds(80, 150, 100, 40);
        l3.setBounds(50, 200, 100, 20);
    
        b1.addActionListener(new MyHandler());


    }

    public class MyHandler implements ActionListener{
        public void actionPerformed(ActionEvent e)
        {
            double a = Double.parseDouble(j1.getText());
            double b = Double.parseDouble(j2.getText());

            double c = a+b;

            l3.setText("The sum is "+ c);
        }
    }
    public static void main(String[] args) {
        Calculator cal = new Calculator();        
        cal.setVisible(true);
        cal.setSize(500,500);
        cal.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        cal.setComponent();
    }
}
