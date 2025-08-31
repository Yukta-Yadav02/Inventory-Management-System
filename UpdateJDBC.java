import java.sql.*;
import java.io.*;
class UpdateJDBC{
    public static void main(String[] args) {
        try{
             // load the driver
      Class.forName("com.mysql.cj.jdbc.Driver");

      // creating a connection
      String url = "jdbc:mysql://localhost:3306/youtube?autoReconnect=true&useSSL=false";
      String username = "root";
      String password = "pari@321";
      Connection con = DriverManager.getConnection(url, username, password);
      
      //create a query
      String q= "update  table1 set tName=? , tCity=? where tId=?";
      BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
      System.out.print("Enter new name: ");
      String name = br.readLine();
      System.out.print("enter new city: ");
      String city = br.readLine();
      System.out.print("Enter the student Id: ");
      int id=Integer.parseInt(br.readLine());

      PreparedStatement pstmt=con.prepareStatement(q);
      pstmt.setString(1, name);
      pstmt.setString(2, city);
      pstmt.setInt(3,id);
      pstmt.executeUpdate();
      System.out.println("done........");
      con.close();
        }
        catch(Exception e){
           e.printStackTrace();
        }
    }
}