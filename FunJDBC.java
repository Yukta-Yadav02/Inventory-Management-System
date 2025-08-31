//Prepared statement:insert

import java.sql.*;
import java.io.*;

class FunJDBC {
  public static void main(String args[]) {

    try {
      // load the driver
      Class.forName("com.mysql.cj.jdbc.Driver");

      // creating a connection
      String url = "jdbc:mysql://localhost:3306/youtube?autoReconnect=true&useSSL=false";
      String username = "root";
      String password = "pari@321";
      Connection con = DriverManager.getConnection(url, username, password);

      // create a query
      String q = "Insert into table1(tName,tCity) value(?,?)";

      // get the preparedStatement object
      PreparedStatement pstmt = con.prepareStatement(q);

      BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
      System.out.print("Enter name: ");
      String name = br.readLine();
      System.out.print("Enter city: ");
      String city =br.readLine();

      // set the values to query
      pstmt.setString(1, name);
      pstmt.setString(2, city);
      pstmt.executeUpdate();
      System.out.println("inserted...");
      con.close();

    } catch (Exception e) {
      e.printStackTrace();
    }

  }

}