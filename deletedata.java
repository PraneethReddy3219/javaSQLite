import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class deletedata{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String url ="jdbc:sqlite:c:/Users/prane/college.db";
        try {
            Connection con = DriverManager.getConnection(url);
            System.out.println("database connected succesfully");
            String sql = " delete from students where id=?;";
            PreparedStatement pstmt = con.prepareStatement(sql);
            System.out.println("enter the student id to delete from table");
            int id=sc.nextInt();
            pstmt.setInt(1,id);
            int rows = pstmt.executeUpdate();

            if(rows > 0){
                System.out.println("data deleted in "+rows+" rows");
            }
            else{
                System.out.println("data not deleted");
            }
            pstmt.close();
            con.close();
        }
        catch(Exception e){
            System.out.println("connection not eshtablished");
            System.out.println(e.getMessage());
        }
    }
}