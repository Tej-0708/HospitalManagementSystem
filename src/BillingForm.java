import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;

public class BillingForm extends JFrame implements ActionListener {

    JLabel l1, l2, l3, l4;
    JTextField t1, t2, t3;
    JButton b1, b2, b3;

    public BillingForm() {

        l1 = new JLabel(" BILLING ");
        l2 = new JLabel(" Bill ID ");
        l3 = new JLabel(" Patient ID ");
        l4 = new JLabel(" Amount ");

        t1 = new JTextField(20);
        t2 = new JTextField(20);
        t3 = new JTextField(20);

        b1 = new JButton(" SAVE ");
        b2 = new JButton(" RESET ");
        b3 = new JButton(" BACK ");

        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);

        setLayout(new GridLayout(5, 1));

        JPanel p;

        p = new JPanel(); p.add(l1); add(p);
        p = new JPanel(); p.add(l2); p.add(t1); add(p);
        p = new JPanel(); p.add(l3); p.add(t2); add(p);
        p = new JPanel(); p.add(l4); p.add(t3); add(p);

        p = new JPanel();
        p.add(b1);
        p.add(b2);
        p.add(b3);
        add(p);

        setTitle("Billing");
        setSize(600, 500);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == b2) {
            t1.setText("");
            t2.setText("");
            t3.setText("");
        }

        else if (ae.getSource() == b3) {
            setVisible(false);
            new EmployeeScreen().setVisible(true);
        }

        else if (ae.getSource() == b1) {

            String bid = t1.getText();
            String pid = t2.getText();
            String amount = t3.getText();

            try {
                DriverManager.registerDriver(new oracle.jdbc.driver.OracleDriver());
                Connection con = DriverManager.getConnection(
                        "jdbc:oracle:thin:@localhost:1521:XE",
                        "system",
                        "123"
                );

                Statement st = con.createStatement();

                int x = st.executeUpdate(
                        "insert into billing values('" + bid + "','" + pid + "','" + amount + "')"
                );

                if (x > 0) {
                    JOptionPane.showMessageDialog(this, "Bill Saved!");
                } else {
                    JOptionPane.showMessageDialog(this, "Error Saving Bill!");
                }

                st.close();
                con.close();

            } catch (Exception e) {
                System.out.println("Error: " + e);
            }
        }
    }

    public static void main(String[] args) {
        new BillingForm();
    }
}
