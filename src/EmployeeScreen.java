import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class EmployeeScreen extends JFrame implements ActionListener {

    JLabel l1;
    JButton b1, b2, b3, b4, b5;

    public EmployeeScreen() {

        l1 = new JLabel(" HOSPITAL MANAGEMENT SYSTEM ");

        b1 = new JButton(" PATIENT REGISTRATION ");
        b2 = new JButton(" DOCTOR DETAILS ");
        b3 = new JButton(" APPOINTMENTS ");
        b4 = new JButton(" BILLING ");
        b5 = new JButton(" LOGOUT ");

        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b4.addActionListener(this);
        b5.addActionListener(this);

        setLayout(new GridLayout(6, 1));

        JPanel p;

        p = new JPanel();
        p.add(l1);
        add(p);

        p = new JPanel();
        p.add(b1);
        add(p);

        p = new JPanel();
        p.add(b2);
        add(p);

        p = new JPanel();
        p.add(b3);
        add(p);

        p = new JPanel();
        p.add(b4);
        add(p);

        p = new JPanel();
        p.add(b5);
        add(p);

        setSize(600, 600);
        setTitle("Hospital Menu");
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == b1) {
            setVisible(false);
            new PatientRegistration().setVisible(true);
        }

        else if (ae.getSource() == b2) {
            setVisible(false);
            new DoctorDetails().setVisible(true);
        }

        else if (ae.getSource() == b3) {
            setVisible(false);
            new AppointmentForm().setVisible(true);
        }

        else if (ae.getSource() == b4) {
            setVisible(false);
            new BillingForm().setVisible(true);
        }

        else if (ae.getSource() == b5) {
            setVisible(false);
            new LogIn().setVisible(true);
        }
    }

    public static void main(String[] args) {
        new EmployeeScreen();
    }
}
