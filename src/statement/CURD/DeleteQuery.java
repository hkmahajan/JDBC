package statement.CURD;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DeleteQuery {
    public static void main(String[] args) {
        String url = "";
        String username = "";
        String password = "";
        String query = "DELETE FROM emp WHERE id BETWEEN 111 AND 120;";

        try{
            Connection connection = DriverManager.getConnection(url,username,password);
            System.out.println("Connection Established Successfully.");

            Statement statement = connection.createStatement();
            int row_affected = statement.executeUpdate(query);

            if(row_affected>=1){
                System.out.println("Successfully Deleted.");
            }else {
                System.out.println("Deletion Failed.");
            }

            statement.close();
            connection.close();

            System.out.println("Connection Closed Successfully");
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }
}
