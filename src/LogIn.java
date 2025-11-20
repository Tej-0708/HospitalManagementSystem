import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;

public class LogIn extends JFrame implements ActionListener {

    JLabel a1, a2, a3;
    JTextField t1;
    JPasswordField t2;
    JButton b1, b2, b3, b4;
    Boolean loginSuccess = false;

    public LogIn() {

        a1 = new JLabel(" USER LOGIN ");
        a2 = new JLabel(" EMPLOYEE ID ");
        a3 = new JLabel(" PASSWORD ");

        t1 = new JTextField(20);
        t2 = new JPasswordField(20);

        b1 = new JButton(" OK ");
        b2 = new JButton(" RESET ");
        b3 = new JButton(" NEW USER ");
        b4 = new JButton(" EXIT ");

        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b4.addActionListener(this);

        setLayout(new GridLayout(5, 1));

        JPanel p;

        p = new JPanel();
        p.add(a1);
        add(p);

        p = new JPanel();
        p.add(a2); p.add(t1);
        add(p);

        p = new JPanel();
        p.add(a3); p.add(t2);
        add(p);

        p = new JPanel();
        p.add(b1); p.add(b2); p.add(b3); p.add(b4);
        add(p);

        setTitle("Login");
        setSize(600, 600);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == b2) {
            t1.setText("");
            t2.setText("");
        }

        else if (ae.getSource() == b4) {
            System.exit(0);
        }

        else if (ae.getSource() == b3) {
            setVisible(false);
            registration r = new registration();   // UPDATED
            r.setVisible(true);
        }

        else if (ae.getSource() == b1) {

            String emp = t1.getText();
            String pass = t2.getText();

            try {
                DriverManager.registerDriver(new oracle.jdbc.driver.OracleDriver());
                Connection con = DriverManager.getConnection(
                        "jdbc:oracle:thin:@localhost:1521:XE",
                        "system",
                        "123"
                );

                Statement st = con.createStatement();

                ResultSet rs = st.executeQuery(
                        "select 1 from reg where emp_id='" + emp + "' and password='" + pass + "'"
                );

                while (rs.next()) {
                    if (rs.getString(1).equals("1")) {
                        loginSuccess = true;
                    }
                }

                st.close();
                con.close();

            } catch (Exception e) {
                System.out.println("Exception: " + e);
            }

            if (loginSuccess) {
                setVisible(false);
                EmployeeScreen es = new EmployeeScreen();
                es.setVisible(true);
            } else {
                JOptionPane.showMessageDialog(this, "Invalid Employee ID or Password!");
            }
        }
    }

    public static void main(String args[]) {
        new LogIn();
    }
}
