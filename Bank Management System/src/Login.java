import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;

public class Login extends JFrame implements ActionListener{

JButton login,clear,signup;
JTextField cardTextfield;
JPasswordField pinTextfield;
    Login(){
            setLayout(null);

         setTitle("ATM");
        setSize(600,500);
        setVisible(true);
        setLocation(300,200);


        ImageIcon I1 = new ImageIcon(ClassLoader.getSystemResource("Icon/logo.jpg"));
        Image I2 = I1.getImage().getScaledInstance(100,100,Image.SCALE_DEFAULT);
        ImageIcon I3 = new ImageIcon(I2);
        JLabel label = new JLabel(I3);

        label.setBounds(70, 10, 100, 100);
        add (label);


         JLabel text = new JLabel("Welcome to ATM");
         text.setFont(new Font("osward",Font.BOLD,30));
         text.setBounds(200,40,450,40);
         add(text);

        JLabel cardno = new JLabel("Card No.");
        cardno.setFont(new Font("raleway",Font.BOLD,24));
        cardno.setBounds(125,150,375,30);
        add(cardno);

        cardTextfield = new JTextField();
        cardTextfield.setBounds(300,150,230,30);
        cardTextfield.setFont(new Font("Arial", Font.BOLD, 14));
        add(cardTextfield);

        JLabel pin = new JLabel("PIN");
        pin.setFont(new Font("raleway",Font.BOLD,24));
        pin.setBounds(125,220,375,30);
        add(pin);

        pinTextfield = new JPasswordField();
        pinTextfield.setBounds(300,220,230,30);
            pinTextfield.setFont(new Font("Arial", Font.BOLD, 14));
        add(pinTextfield);

        login = new JButton("Login");
        login.setBounds(300,300,100,30);
            login.setBackground(Color.BLACK);
            login.setForeground(Color.white);
            login.addActionListener(this);
            add(login);

            clear = new JButton("Clear");
            clear.setBounds(430,300,100,30);
            clear.setBackground(Color.BLACK);
            clear.setForeground(Color.white);
            clear.addActionListener(this);
            add(clear);

            signup = new JButton("SignUp");
            signup.setBounds(300,350,230,30);
            signup.setBackground(Color.BLACK);
            signup.setForeground(Color.white);
            signup.addActionListener(this);
            add(signup);

        getContentPane().setBackground(Color.white);

    }
        public void actionPerformed(ActionEvent ae){
            if (ae.getSource() == login ){
                    Conn conn = new Conn();
                    String cardnumber = cardTextfield.getText();
                    String pin = pinTextfield.getText();
                String query  = "select * from login where cardnumber = '"+cardnumber+"' and pin = '"+pin+"'";
            try{
                ResultSet rs = conn.s.executeQuery(query);
                if (rs.next()){
                    setVisible(false);
                    new Transaction(pin).setVisible(true);
                }else {
                    JOptionPane.showMessageDialog(null,"Incorrect card Number or PIN");
                }
            }catch (Exception e){
                System.out.println(e);
            }
            } else if (ae.getSource() == clear) {
                    cardTextfield.setText("");
                    pinTextfield.setText("");
            } else if (ae.getSource() == signup) {
                setVisible(false);
                new SignUpOne().setVisible(true);
            }
     }


     public static void main(String[] args) {

        new Login().setVisible(true);
    }
}
