import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class pstmtinsertdata{
    public static void main(String[] args){
        String url ="jdbc:sqlite:c:/Users/prane/college.db";
        try {
            Connection con = DriverManager.getConnection(url);
            System.out.println("database connected succesfully");
            String sql = "insert into students values(?,?,?,?,?);";
            PreparedStatement pstmt = con.prepareStatement(sql);
            pstmt.setInt(1, 12);
            pstmt.setString(2, "phani");
            pstmt.setInt(3, 18);
            pstmt.setString(4, "ece");
            pstmt.setInt(5, 99);
            int rows = pstmt.executeUpdate();
            if(rows > 0){
                System.out.println("data inserted");
            }
            else{
                System.out.println("data not inserted");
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