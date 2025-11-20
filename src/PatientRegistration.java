import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;

public class PatientRegistration extends JFrame implements ActionListener {

    JLabel l1, l2, l3, l4, l5;
    JTextField t1, t2, t3, t4;
    JButton b1, b2, b3;

    public PatientRegistration() {

        l1 = new JLabel(" PATIENT REGISTRATION ");
        l2 = new JLabel(" Patient ID ");
        l3 = new JLabel(" Patient Name ");
        l4 = new JLabel(" Age ");
        l5 = new JLabel(" Disease ");

        t1 = new JTextField(20);
        t2 = new JTextField(20);
        t3 = new JTextField(20);
        t4 = new JTextField(20);

        b1 = new JButton(" SAVE ");
        b2 = new JButton(" RESET ");
        b3 = new JButton(" BACK ");

        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);

        setLayout(new GridLayout(6, 1));

        JPanel p;

        p = new JPanel(); p.add(l1); add(p);
        p = new JPanel(); p.add(l2); p.add(t1); add(p);
        p = new JPanel(); p.add(l3); p.add(t2); add(p);
        p = new JPanel(); p.add(l4); p.add(t3); add(p);
        p = new JPanel(); p.add(l5); p.add(t4); add(p);

        p = new JPanel();
        p.add(b1); p.add(b2); p.add(b3);
        add(p);

        setTitle("Patient Registration");
        setSize(600, 500);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == b2) {
            t1.setText("");
            t2.setText("");
            t3.setText("");
            t4.setText("");
        }

        else if (ae.getSource() == b3) {
            setVisible(false);
            EmployeeScreen e = new EmployeeScreen();
            e.setVisible(true);
        }

        else if (ae.getSource() == b1) {

            String pid = t1.getText();
            String name = t2.getText();
            String age = t3.getText();
            String dis = t4.getText();

            try {
                DriverManager.registerDriver(new oracle.jdbc.driver.OracleDriver());
                Connection con = DriverManager.getConnection(
                        "jdbc:oracle:thin:@localhost:1521:XE",
                        "system", "123"
                );

                Statement st = con.createStatement();

                int x = st.executeUpdate(
                        "insert into patient values('" + pid + "','" + name + "','" + age + "','" + dis + "')"
                );

                if (x > 0)
                    JOptionPane.showMessageDialog(this, "Patient Registered!");
                else
                    JOptionPane.showMessageDialog(this, "Error!");

                st.close();
                con.close();

            } catch (Exception e) {
                System.out.println(e);
            }
        }
    }
}
