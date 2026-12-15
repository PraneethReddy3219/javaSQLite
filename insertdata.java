import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class insertdata{
    public static void main(String[] args){
        String url ="jdbc:sqlite:c:/Users/prane/college.db";
        try {
            Connection con = DriverManager.getConnection(url);
            System.out.println("database connected succesfully");
            Statement stmt = con.createStatement();
            String sql = "insert into students values(20,'Praveen',19,'cse',9   0);";
            int rows = stmt.executeUpdate(sql);
            if(rows > 0){
                System.out.println("data inserted");
            }
            else{
                System.out.println("data not inserted");
            }
            stmt.close();
            con.close();
        }
        catch(Exception e){
            System.out.println("connection not eshtablished");
            System.out.println(e.getMessage());
        }
    }
}