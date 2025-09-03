import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;
import java.util.Date;

public class Fastcash extends JFrame implements ActionListener {

    JLabel l1;
    JButton b1, b2, b3, b4, b5, b6, b7;
    String pin;

    public Fastcash(String pin) {
        this.pin = pin;

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("Icon/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(850, 800, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel l2 = new JLabel(i3);
        l2.setBounds(0, 0, 850, 800);
        add(l2);

        l1 = new JLabel("Amount you need to Withdraw");
        l1.setForeground(Color.WHITE);
        l1.setFont(new Font("System", Font.BOLD, 16));

        b1 = new JButton("Rs 100");
        b2 = new JButton("Rs 200");
        b3 = new JButton("Rs 500");
        b4 = new JButton("Rs 1000");
        b5 = new JButton("Rs 2000");
        b6 = new JButton("Rs 5000");
        b7 = new JButton("EXIT");

        setLayout(null);

        l1.setBounds(210, 245, 400, 30);
        l2.add(l1);

        b1.setBounds(150, 290, 130, 30);
        l2.add(b1);

        b3.setBounds(150, 340, 130, 30);
        l2.add(b3);

        b5.setBounds(150, 390, 130, 30);
        l2.add(b5);

        b2.setBounds(320, 290, 160, 30);
        l2.add(b2);

        b4.setBounds(320, 340, 160, 30);
        l2.add(b4);

        b6.setBounds(320, 390, 160, 30);
        l2.add(b6);

        b7.setBounds(230, 440, 150, 30);
        l2.add(b7);

        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b4.addActionListener(this);
        b5.addActionListener(this);
        b6.addActionListener(this);
        b7.addActionListener(this);

        setSize(850, 800);
        setLocation(200, 0);
        setUndecorated(true);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        try {
            // Get amount from button text (skip "Rs ")
            String amount = ((JButton) ae.getSource()).getText().substring(3);
            Conn c = new Conn();

            // Fetch transactions for this pin
            ResultSet rs = c.s.executeQuery("SELECT * FROM bank WHERE pin = '" + pin + "'");
            int balance = 0;

            while (rs.next()) {
                String transactionType = rs.getString("type"); // ✅ use 'type' column
                int amt = Integer.parseInt(rs.getString("amount"));

                if (transactionType.equals("Deposit")) {
                    balance += amt;
                } else if (transactionType.equals("Withdrawl")) { // spelling matches your insert
                    balance -= amt;
                }
            }

            if (ae.getSource() == b7) {
                setVisible(false);
                new Transaction(pin).setVisible(true);
                return;
            }

            if (balance < Integer.parseInt(amount)) {
                JOptionPane.showMessageDialog(null, "Insufficient Balance");
                return;
            }

            // Perform withdrawal
            Date date = new Date();
            String query = "INSERT INTO bank(pin, date, type, amount) VALUES('"
                    + pin + "', '" + date + "', 'Withdrawl', '" + amount + "')";
            c.s.executeUpdate(query);

            JOptionPane.showMessageDialog(null, "Rs. " + amount + " Debited Successfully");

            setVisible(false);
            new Transaction(pin).setVisible(true);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new Fastcash("").setVisible(true);
    }
}
