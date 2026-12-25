import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class studentmanagement{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String url = "jdbc:sqlite:C:/Users/prane/college.db";
        try{
            Connection con = DriverManager.getConnection(url);
            System.out.println("database connected successfully");
            int choice;
            do{
                System.out.println("----Student Management System");
                System.out.println("1.dispalydata");
                System.out.println("2.insertdata");
                System.out.println("3.updatedata");
                System.out.println("4.deletedata");
                System.out.println("5.searchdata");
                System.out.println("6.exit");
                System.out.println("enter choice");
                choice = sc.nextInt();
                switch(choice){
                    case 1:
                        System.out.println("display data");
                        String selectsql = "select * from students;";
                        PreparedStatement selectpstmt = con.prepareStatement(selectsql);
                        ResultSet rs = selectpstmt.executeQuery();
                        while(rs.next()){
                            int selectid = rs.getInt("id");
                            String selectname = rs.getString("name");
                            int selectage = rs.getInt("age");
                            String selectbranch = rs.getString("branch");
                            int selectmarks = rs.getInt("marks");
                            System.out.println(selectid +" "+ selectname +" "+ selectage +" "+ selectbranch +" "+ selectmarks);
                        }
                        selectpstmt.close();
                        break;
                    
                     case 2:
                        System.out.println("insert data");
                        System.out.println("enter data to insert into table");

                        

                        System.out.print("Enter Student ID: ");
                        int id = sc.nextInt();

                        // Check whether ID already exists
                        String checkSql = "SELECT id FROM students WHERE id = ?";
                        PreparedStatement checkStmt = con.prepareStatement(checkSql);

                        checkStmt.setInt(1, id);

                        ResultSet insertrs = checkStmt.executeQuery();

                        if (insertrs.next()) {
                            System.out.println("Student ID already exists!");
                        }
                        else {
                            System.out.print("Enter Name: ");
                            String name = sc.next();

                            System.out.print("Enter Age: ");
                            int age = sc.nextInt();

                            System.out.print("Enter Branch: ");
                            String branch = sc.next();

                            System.out.print("Enter Marks: ");
                            int marks = sc.nextInt();

                            String sql = "INSERT INTO students VALUES (?, ?, ?, ?, ?)";

                            PreparedStatement pstmt = con.prepareStatement(sql);

                            pstmt.setInt(1, id);
                            pstmt.setString(2, name);
                            pstmt.setInt(3, age);
                            pstmt.setString(4, branch);
                            pstmt.setInt(5, marks);

                            pstmt.executeUpdate();

                            System.out.println("Student inserted successfully!");

                            pstmt.close();
                        }

                        insertrs.close();
                        checkStmt.close();

                        break;

                    
                     case 3:
                        System.out.println("update data");

                        System.out.println("enter data to update in table");

                        System.out.println("enter id to select a row to update in table");
                        int updateid = sc.nextInt();

                        System.out.println("enter id to update a row in table");
                        int updateid2 = sc.nextInt();

                        System.out.println("enter name to update a row in table");
                        String updatename = sc.next();

                        System.out.println("enter age to update a row in table");
                        int updateage = sc.nextInt();

                        System.out.println("enter branch to update a row in table");
                        String updatebranch = sc.next();

                        System.out.println("enter marks to update a row in table");
                        int updatemarks = sc.nextInt();

                        String updatesql = "update students set id = ?, name = ?, age = ?, branch = ?, marks = ? where id = ?;";
                        PreparedStatement updatepstmt = con.prepareStatement(updatesql);
                        updatepstmt.setInt(1,updateid2);
                        updatepstmt.setString(2,updatename);
                        updatepstmt.setInt(3,updateage);
                        updatepstmt.setString(4,updatebranch);
                        updatepstmt.setInt(5,updatemarks);
                        updatepstmt.setInt(6,updateid);
                        int updaterows = updatepstmt.executeUpdate();
                        
                        if(updaterows > 0){
                            System.out.println(updaterows+" updated successfully");
                        }
                        else{
                            System.out.println("data not updated");
                        }

                        break;
                    
                     case 4:
                        System.out.println("delete data");

                        System.out.println("enter data to delete in table");

                        System.out.println("enter id to delete a row in table");
                        int deleteid = sc.nextInt();

                        String deletesql = "delete from students where id = ?;";
                        PreparedStatement deletepstmt = con.prepareStatement(deletesql);
                        deletepstmt.setInt(1, deleteid);
                        
                        int deleterows = deletepstmt.executeUpdate();

                        if(deleterows > 0){
                            System.out.println(deleterows+" deleted successfully");
                        }
                        else{
                            System.out.println("data not deleted");
                        }

                        break;
                    
                     case 5:
                        System.out.println("search by id");

                        System.out.println("enter data to search in table");

                        System.out.println("enter id to search the row in table");
                        int searchid = sc.nextInt();
                        String searchsql = "select * from students where id = ?;";
                        PreparedStatement searchpstmt = con.prepareStatement(searchsql);
                        searchpstmt.setInt(1, searchid);
                        ResultSet searchrs = searchpstmt.executeQuery();
                        while(searchrs.next()){
                            int searchid2 = searchrs.getInt("id");
                            String searchname = searchrs.getString("name");
                            int searchage = searchrs.getInt("age");
                            String searchbranch = searchrs.getString("branch");
                            int searchmarks = searchrs.getInt("marks");
                            System.out.println(searchid2 +" "+ searchname +" "+ searchage +" "+ searchbranch +" "+ searchmarks);
                        }
                        searchrs.close();
                        searchpstmt.close();
                        break;

                     case 6:
                        System.out.println("exiting application");
                        break;
                    
                    default:
                        System.out.println("inavlid option");
                        break;
                }

            }while(choice!=6);
            con.close();
        }
        catch(Exception e){
            System.out.println("exception occured while connecting database");
            System.out.println(e.getMessage());
        }
    }
}
