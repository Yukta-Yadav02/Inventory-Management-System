import java.sql.*;

class FirstJDBC {
  public static void main(String args[]) {
    try {
      // load the driver
      Class.forName("com.mysql.cj.jdbc.Driver");

      // creating a connection
      String url = "jdbc:mysql://localhost:3306/youtube?autoReconnect=true&useSSL=false";
      String username = "root";
      String password = "pari@321";
      Connection con = DriverManager.getConnection(url, username, password);
      if (con.isClosed()) {
        System.out.println("connection is closed");
      } else {
        System.out.println("connection is created...");

      }
    } catch (Exception e) {
      e.printStackTrace();
    }

  }
  
}
