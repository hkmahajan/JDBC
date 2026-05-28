package statement.CURD;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class UpdateQuery {
    public static void main(String[] args) {
        String url = "jdbc:mysql://127.0.0.1:3306/jdbc";
        String username = "root";
        String password = "admin@123";
        String query = "UPDATE emp SET salary = 100000 WHERE id = 1";

        try{
            Connection connection = DriverManager.getConnection(url,username,password);
            System.out.println("Connection Established Successfully.");

            Statement statement = connection.createStatement();

            int row_affected = statement.executeUpdate(query);

            if(row_affected>0){
                System.out.println("Data Successfully Updated. "+row_affected+" row(s) affected.");
            }else{
                System.out.println("Data Update Failed.");
            }

            statement.close();
            connection.close();

            System.out.println("Connection Closed Successfully.");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
