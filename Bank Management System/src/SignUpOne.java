import javax.swing.*;
import java.awt.*;
import java.util.*;
import java.awt.event.*;
import com.toedter.calendar.JDateChooser;

public class SignUpOne extends JFrame implements ActionListener {
    Random ran = new Random();
    long first4 = (ran.nextLong() % 9000L) + 1000L;
    String first = "" + Math.abs(first4);

    JTextField nameTextfield, fnameTextfield, emailTextfield, addTextfield, cityTextfield, stateTextfield, pcTextfield;
    JRadioButton male, female;
    JRadioButton married, unmarried, other;
    JDateChooser dateChooser;

    JLabel pincode, formno, personaldetails, fname, gender, email, name, dob, marital, address, city, state;

    SignUpOne() {
        setLayout(null);
        setTitle("NEW ACCOUNT APPLICATION FORM");

        formno = new JLabel(("Application Form No. " + first));
        formno.setFont(new Font("Raleway", Font.BOLD, 32));
        formno.setBounds(140, 20, 600, 40);
        add(formno);

        personaldetails = new JLabel("Page 1: Personal Details");
        personaldetails.setFont(new Font("Raleway", Font.BOLD, 22));
        personaldetails.setBounds(220, 80, 400, 30);
        add(personaldetails);

        name = new JLabel("Name");
        name.setFont(new Font("Raleway", Font.BOLD, 20));
        name.setBounds(100, 140, 150, 30);
        add(name);

        nameTextfield = new JTextField();
        nameTextfield.setFont(new Font("Raleway", Font.BOLD, 14));
        nameTextfield.setBounds(300, 140, 400, 30);
        add(nameTextfield);

        fname = new JLabel("Father's Name");
        fname.setFont(new Font("Raleway", Font.BOLD, 20));
        fname.setBounds(100, 190, 200, 30);
        add(fname);

        fnameTextfield = new JTextField();
        fnameTextfield.setFont(new Font("Raleway", Font.BOLD, 14));
        fnameTextfield.setBounds(300, 190, 400, 30);
        add(fnameTextfield);

        dob = new JLabel("Date of Birth");
        dob.setFont(new Font("Raleway", Font.BOLD, 20));
        dob.setBounds(100, 240, 200, 30);
        add(dob);

        dateChooser = new JDateChooser();
        dateChooser.setForeground(new Color(105, 105, 105));
        dateChooser.setBounds(300, 240, 400, 30);
        add(dateChooser);

        gender = new JLabel("Gender");
        gender.setFont(new Font("Raleway", Font.BOLD, 20));
        gender.setBounds(100, 290, 200, 30);
        add(gender);

        male = new JRadioButton("Male");
        male.setBounds(300, 290, 80, 30);
        male.setBackground(Color.white);
        add(male);

        female = new JRadioButton("Female");
        female.setBounds(450, 290, 100, 30);
        female.setBackground(Color.white);
        add(female);

        ButtonGroup buttonGroup = new ButtonGroup();
        buttonGroup.add(male);
        buttonGroup.add(female);

        email = new JLabel("Email");
        email.setFont(new Font("Raleway", Font.BOLD, 20));
        email.setBounds(100, 340, 200, 30);
        add(email);

        emailTextfield = new JTextField();
        emailTextfield.setFont(new Font("Raleway", Font.BOLD, 14));
        emailTextfield.setBounds(300, 340, 400, 30);
        add(emailTextfield);

        marital = new JLabel("Marital Status");
        marital.setFont(new Font("Raleway", Font.BOLD, 20));
        marital.setBounds(100, 390, 200, 30);
        add(marital);

        married = new JRadioButton("Married");
        married.setBounds(300, 390, 100, 30);
        married.setBackground(Color.white);
        add(married);

        unmarried = new JRadioButton("Unmarried");
        unmarried.setBounds(450, 390, 120, 30);
        unmarried.setBackground(Color.white);
        add(unmarried);

        other = new JRadioButton("Other");
        other.setBounds(630, 390, 100, 30);
        other.setBackground(Color.white);
        add(other);

        ButtonGroup maritalGroup = new ButtonGroup();
        maritalGroup.add(married);
        maritalGroup.add(unmarried);
        maritalGroup.add(other);

        address = new JLabel("Address");
        address.setFont(new Font("Raleway", Font.BOLD, 20));
        address.setBounds(100, 440, 200, 30);
        add(address);

        addTextfield = new JTextField();
        addTextfield.setFont(new Font("Raleway", Font.BOLD, 14));
        addTextfield.setBounds(300, 440, 400, 30);
        add(addTextfield);

        city = new JLabel("City");
        city.setFont(new Font("Raleway", Font.BOLD, 20));
        city.setBounds(100, 490, 200, 30);
        add(city);

        cityTextfield = new JTextField();
        cityTextfield.setFont(new Font("Raleway", Font.BOLD, 14));
        cityTextfield.setBounds(300, 490, 400, 30);
        add(cityTextfield);

        state = new JLabel("State");
        state.setFont(new Font("Raleway", Font.BOLD, 20));
        state.setBounds(100, 540, 200, 30);
        add(state);

        stateTextfield = new JTextField();
        stateTextfield.setFont(new Font("Raleway", Font.BOLD, 14));
        stateTextfield.setBounds(300, 540, 400, 30);
        add(stateTextfield);

        pincode = new JLabel("Pincode");
        pincode.setFont(new Font("Raleway", Font.BOLD, 20));
        pincode.setBounds(100, 590, 200, 30);
        add(pincode);

        pcTextfield = new JTextField();
        pcTextfield.setFont(new Font("Raleway", Font.BOLD, 14));
        pcTextfield.setBounds(300, 590, 400, 30);
        add(pcTextfield);

        JButton next = new JButton("Next");
        next.setBackground(Color.BLACK);
        next.setForeground(Color.WHITE);
        next.setBounds(620, 660, 80, 30);
        next.addActionListener(this);
        add(next);

        setSize(850, 800);
        setLocation(200, 50);
        setVisible(true);
        getContentPane().setBackground(Color.white);
    }

    public void actionPerformed(ActionEvent ae) {
        String formno = first;
        String name = nameTextfield.getText();
        String fname = fnameTextfield.getText();
        String dob = ((JTextField) dateChooser.getDateEditor().getUiComponent()).getText();
        String gender = null;
        if (male.isSelected()) gender = "Male";
        else if (female.isSelected()) gender = "Female";

        String email = emailTextfield.getText();
        String marital = null;
        if (married.isSelected()) marital = "Married";
        else if (unmarried.isSelected()) marital = "Unmarried";
        else if (other.isSelected()) marital = "Other";

        String address = addTextfield.getText();
        String city = cityTextfield.getText();
        String pincode = pcTextfield.getText();
        String state = stateTextfield.getText();

        try {
            if (name.equals("") || fname.equals("") || dob.equals("") || gender == null ||
                    email.equals("") || marital == null || address.equals("") || city.equals("") ||
                    pincode.equals("") || state.equals("")) {

                JOptionPane.showMessageDialog(null, "⚠ Please fill all the required fields");

            } else {
                Conn c = new Conn();
                String q1 = "INSERT INTO signup(formno, name, fname, dob, gender, email, marital, address, city, pincode, state) " +
                        "VALUES('" + formno + "','" + name + "','" + fname + "','" + dob + "','" + gender + "','" + email + "','" + marital + "','" + address + "','" + city + "','" + pincode + "','" + state + "')";
                System.out.println(q1);
                int rows = c.s.executeUpdate(q1);
                System.out.println("Rows inserted: " + rows);

                // Try to open SignupTwo, if not available open dummy frame
                try {
                    new SignupTwo(formno).setVisible(true);
                } catch (Exception e) {
                    JFrame f = new JFrame("Signup Two (Dummy)");
                    f.setSize(400, 300);
                    f.add(new JLabel("SignupTwo screen here for form no: " + formno, SwingConstants.CENTER));
                    f.setLocationRelativeTo(null);
                    f.setVisible(true);
                }

                setVisible(false);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new SignUpOne().setVisible(true);
    }
}
