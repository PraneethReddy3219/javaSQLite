import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseTest{
    public static void main(String[] args){
        String url ="jdbc:sqlite:c:/Users/prane/college.db";
        try {
            Connection con = DriverManager.getConnection(url);
            System.out.println("database connected succesfully");
            con.close();
        }
        catch(Exception e){
            System.out.println("connection not eshtablished");
            System.out.println(e.getMessage());

        }
    }
}