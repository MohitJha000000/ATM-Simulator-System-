import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Date;

public class Withdrawl extends JFrame implements ActionListener{

    JTextField amount;
    JButton withdraw,back;
    String pin;
    Withdrawl(String pin){
        this.pin = pin;
        ImageIcon I1 = new ImageIcon(ClassLoader.getSystemResource("Icon/atm.jpg"));
        Image I2 = I1.getImage().getScaledInstance(900,900,Image.SCALE_DEFAULT);
        ImageIcon I3 = new ImageIcon(I2);
        JLabel image = new JLabel(I3);
        image.setBounds(0,0,900,900);

        add(image);

        JLabel text = new JLabel("Enter the amount you want to withdraw");
        text.setForeground(Color.WHITE);
        text.setFont(new Font("System",Font.BOLD,16));
        text.setBounds(185,200,400,20);
        image.add(text);

        amount = new JTextField();
        amount.setFont(new Font("Raleway",Font.BOLD,22));
        amount.setBounds(170,250,320,20);
        image.add(amount);

        withdraw = new JButton("Withdrawl");
        withdraw.setBounds(330,385,150,25);
        withdraw.addActionListener(this);
        image.add(withdraw);

        back = new JButton("Back");
        back.setBounds(330,420,150,25);
        back.addActionListener(this);
        image.add(back);

        setSize(900,900);
        setLocation(300,0);
        setVisible(true);
    }
    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource()== withdraw){
            String number = amount.getText();
            Date date = new Date();
            if(number.equals("")){
                JOptionPane.showMessageDialog(null,"Please enter the amount you want to withdraw");
            }else {
                try{
                    Conn conn = new Conn();
                    String query = "Insert into bank values('"+pin+"', '"+date+"', 'Withdrawl', '"+ number+"')";
                    conn.s.executeUpdate(query);
                    JOptionPane.showMessageDialog(null,"Rs "+number +" withdrawl successfully");
                    setVisible(false);
                    new Transaction(pin).setVisible(true);
                }catch (Exception e){
                    System.out.println(e);
                }
            }
        }else if ((ae.getSource() == back)){
            setVisible(false);
            new Transaction(pin).setVisible(true);
        }
    }
    public static void main(String[] args) {
        new Withdrawl("");
    }

}