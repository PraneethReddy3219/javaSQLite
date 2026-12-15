import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class scannerinsertdata{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String url ="jdbc:sqlite:c:/Users/prane/college.db";
        try {
            Connection con = DriverManager.getConnection(url);
            System.out.println("database connected succesfully");

            System.out.println("enter id to insert data into table");
            int id = sc.nextInt();
            System.out.println("enter name to insert data into table");
            String name = sc.next();
            System.out.println("enter age to insert data into table");
            int age = sc.nextInt();
            System.out.println("enter branch to insert data into table");
            String branch = sc.next();
            System.out.println("enter marks to insert data into table");
            int marks = sc.nextInt();

            String sql = "insert into students values(?,?,?,?,?);";
            PreparedStatement pstmt = con.prepareStatement(sql);
            pstmt.setInt(1, id);
            pstmt.setString(2, name);
            pstmt.setInt(3, age);
            pstmt.setString(4, branch);
            pstmt.setInt(5, marks);
            int rows = pstmt.executeUpdate();
            if(rows > 0){
                System.out.println(rows +" rows inserted");
            }
            else{
                System.out.println("row not inserted");
            }
            pstmt.close();
            con.close();
        }
        catch(Exception e){
            System.out.println("connection not eshtablished");
            System.out.println(e.getMessage());
        }
        sc.close();
    }
}