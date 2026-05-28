package statement;

import java.sql.*;

public class connection {
    public static void main(String[] args) {
        try{
            Connection conn = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/jdbc","root","admin@123");
            System.out.println("Connection Established succesfully");
            System.out.println(conn);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

    }
}