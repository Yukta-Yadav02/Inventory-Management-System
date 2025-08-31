import java.sql.*;
import java.io.*;
class ImageSave{
 public static void main(String args[]){

  try{
      Class.forName("com.mysql.cj.jdbc.Driver");

      // creating a connection
      String url = "jdbc:mysql://localhost:3306/youtube?autoReconnect=true&useSSL=false";
      String username = "root";
      String password = "pari@321";
      Connection con = DriverManager.getConnection(url, username, password);

    String q="Insert into images(pic) value(?)";
    PreparedStatement pstmt=con.prepareStatement(q);
    FileInputStream fis = new FileInputStream();  // image path----
    pstmt.setBinaryStream(1,fis,fis.available());
    pstmt.executeUpdate();
    System.out.println("Done...");

   }
 catch(Exception e){
    System.out.println("Error..");
  }
}

}