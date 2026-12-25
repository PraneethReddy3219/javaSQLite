import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class updatedata{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String url ="jdbc:sqlite:c:/Users/prane/college.db";
        try {
            Connection con = DriverManager.getConnection(url);
            System.out.println("database connected succesfully");
            String sql = "update students set branch = ? where id=?;";
            PreparedStatement pstmt = con.prepareStatement(sql);
            System.out.println("enter the student id");
            int id=sc.nextInt();
            System.out.println("enter branch to update");
            String branch=sc.next();
            pstmt.setString(1,branch);
            pstmt.setInt(2,id);
            int rows = pstmt.executeUpdate();

            if(rows > 0){
                System.out.println("data updated in "+rows+" rows");
            }
            else{
                System.out.println("data not updated");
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