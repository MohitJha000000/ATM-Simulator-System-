import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class MiniStatement extends JFrame {

    MiniStatement(String pin) {
        setTitle("Mini Statement");
        setLayout(null);

        JLabel bank = new JLabel("Indian Bank");
        bank.setFont(new Font("System", Font.BOLD, 15));
        bank.setBounds(120, 20, 150, 20);
        add(bank);

        JLabel card = new JLabel();
        card.setBounds(20, 60, 300, 20);
        add(card);

        JLabel mini = new JLabel();
        mini.setBounds(20, 100, 400, 200);
        add(mini);

        JLabel balanceLabel = new JLabel();
        balanceLabel.setBounds(20, 320, 300, 20);
        add(balanceLabel);

        int balance = 0;

        try {
            Conn c = new Conn();

            // Masked card number
            ResultSet rs = c.s.executeQuery("SELECT * FROM login WHERE pin = '" + pin + "'");
            if (rs.next()) {
                String cardNumber = rs.getString("cardnumber");
                card.setText("Card Number: " + cardNumber.substring(0, 4) + "XXXXXXXX" + cardNumber.substring(12));
            }

            // Transactions
            rs = c.s.executeQuery("SELECT * FROM bank WHERE pin = '" + pin + "'");
            StringBuilder statement = new StringBuilder("<html>");
            while (rs.next()) {
                String date = rs.getString("date");
                String type = rs.getString("type"); // ✅ FIXED: was 'mode'
                String amount = rs.getString("amount");

                statement.append(date).append("&nbsp;&nbsp;&nbsp;").append(type).append("&nbsp;&nbsp;&nbsp;").append(amount).append("<br><br>");

                if (type.equals("Deposit")) {
                    balance += Integer.parseInt(amount);
                } else {
                    balance -= Integer.parseInt(amount);
                }
            }
            statement.append("</html>");
            mini.setText(statement.toString());

            balanceLabel.setText("Your current balance is Rs " + balance);

        } catch (Exception e) {
            e.printStackTrace();
        }

        setSize(400, 400);
        setLocation(350, 200);
        getContentPane().setBackground(Color.WHITE);
        setVisible(true);
    }

    public static void main(String[] args) {
        new MiniStatement("1234"); // test with a sample PIN
    }
}
