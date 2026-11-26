import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SimpleCalculator extends JFrame implements ActionListener
{
    JLabel l1, l2, l3;
    JTextField t1, t2, t3;
    JButton b1, b2, b3, b4, b5;

    SimpleCalculator()
    {
        setTitle("Simple Calculator");
        setSize(400, 350);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        getContentPane().setBackground(Color.LIGHT_GRAY);

        l1 = new JLabel("Enter First Number:");
        l1.setBounds(40, 40, 150, 30);
        add(l1);

        t1 = new JTextField();
        t1.setBounds(200, 40, 150, 30);
        add(t1);

        l2 = new JLabel("Enter Second Number:");
        l2.setBounds(40, 90, 150, 30);
        add(l2);

        t2 = new JTextField();
        t2.setBounds(200, 90, 150, 30);
        add(t2);

        l3 = new JLabel("Result:");
        l3.setBounds(40, 140, 150, 30);
        add(l3);

        t3 = new JTextField();
        t3.setBounds(200, 140, 150, 30);
        t3.setEditable(false);
        add(t3);

        b1 = new JButton("+");
        b1.setBounds(30, 210, 60, 40);
        add(b1);

        b2 = new JButton("-");
        b2.setBounds(110, 210, 60, 40);
        add(b2);

        b3 = new JButton("*");
        b3.setBounds(190, 210, 60, 40);
        add(b3);

        b4 = new JButton("/");
        b4.setBounds(270, 210, 60, 40);
        add(b4);

        b5 = new JButton("Clear");
        b5.setBounds(130, 270, 100, 30);
        add(b5);

        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b4.addActionListener(this);
        b5.addActionListener(this);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e)
    {
        if(e.getSource() == b5)
        {
            t1.setText("");
            t2.setText("");
            t3.setText("");
        }
        else
        {
            try
            {
                double a = Double.parseDouble(t1.getText());
                double b = Double.parseDouble(t2.getText());
                double result = 0;

                if(e.getSource() == b1)
                {
                    result = a + b;
                }
                else if(e.getSource() == b2)
                {
                    result = a - b;
                }
                else if(e.getSource() == b3)
                {
                    result = a * b;
                }
                else if(e.getSource() == b4)
                {
                    if(b == 0)
                    {
                        JOptionPane.showMessageDialog(this,
                        "Cannot divide by zero!");
                        return;
                    }
                    result = a / b;
                }

                t3.setText(String.valueOf(result));
            }
            catch(NumberFormatException ex)
            {
                JOptionPane.showMessageDialog(this,
                "Please enter valid numbers!");
            }
        }
    }

    public static void main(String args[])
    {
        new SimpleCalculator();
    }
}
