import java.sql.*;

class SelectJDBC {
    public static void main(String[] args) {
        try {

            // load the driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // creating a connection
            String url = "jdbc:mysql://localhost:3306/youtube?autoReconnect=true&useSSL=false";
            String username = "root";
            String password = "pari@321";
            Connection con = DriverManager.getConnection(url, username, password);

            //create a query
            String q="Select * from table1";
            Statement stmt=con.createStatement();
            ResultSet set=stmt.executeQuery(q);
            while(set.next()){
                int id=set.getInt(1);
                String name=set.getString(2);
                String city=set.getString(3);
                System.out.println(id+" : "+name+"  :  "+city);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}