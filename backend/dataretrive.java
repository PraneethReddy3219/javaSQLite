import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.ResultSet;

public class dataretrive{
    public static void main(String[] args){
        String url ="jdbc:sqlite:c:/Users/prane/college.db";
        try {
            Connection con = DriverManager.getConnection(url);
            System.out.println("database connected succesfully");
            Statement stmt = con.createStatement();
            String sql = "select * from students";
            ResultSet rs = stmt.executeQuery(sql);
            while(rs.next()){
                int id = rs.getInt("id");
                String name = rs.getString("name");
                int age = rs.getInt("age");
                String branch = rs.getString("branch");
                int marks = rs.getInt("marks");
                System.out.println(id +" "+ name +" "+ age +" "+ branch +" "+ marks);
            }
            stmt.close();
            rs.close();
            con.close();
        }
        catch(Exception e){
            System.out.println("connection not eshtablished");
            System.out.println(e.getMessage());

        }
    }
}