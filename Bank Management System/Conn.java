import java.sql.*;

public class Conn {
    Connection c;
    Statement s;
    public conn(){
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            c = DriverManager.getConnection("jdbc:mysql:///BankManagementSystem","root","1234");
            s = c.createStatement();
        }catch (Exception e){
            System.out.println(e);
        }
    }
}
