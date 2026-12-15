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

                        System.out.println("enter id to insert into table");
                        int insertid = sc.nextInt();

                        System.out.println("enter name to insert into table");
                        String insertname = sc.next();

                        System.out.println("enter age to insert into table");
                        int insertage = sc.nextInt();

                        System.out.println("enter branch to insert into table");
                        String insertbranch = sc.next();

                        System.out.println("enter marks to insert into table");
                        int insertmarks = sc.nextInt();

                        String insertsql = "insert into students values(?,?,?,?,?);";
                        PreparedStatement insertpstmt = con.prepareStatement(insertsql);
                        insertpstmt.setInt(1, insertid);
                        insertpstmt.setString(2, insertname);
                        insertpstmt.setInt(3, insertage);
                        insertpstmt.setString(4, insertbranch);
                        insertpstmt.setInt(5, insertmarks);
                        int rows = insertpstmt.executeUpdate();
                        if(rows > 0){
                            System.out.println(rows+" inserted successfully");
                        }
                        else{
                            System.out.println("data not inserted");
                        }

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
