package preparedStatement;

import java.sql.*;

public class Select {
    public static void main(String[] args) {

        String url = "jdbc:mysql://127.0.0.1:3306/jdbc";
        String username = "root";
        String password = "admin@123";
        String query = "SELECT * FROM emp WHERE id = ? AND salary = ?";

        try{
            Connection connection = DriverManager.getConnection(url,username,password);
            System.out.println("Connection Established Successfully.");

            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setInt(1,1);
            preparedStatement.setDouble(2,100000.0);

            ResultSet resultSet = preparedStatement.executeQuery();

            System.out.println("______________________________________________________________");
            while (resultSet.next()){
                int id = resultSet.getInt("id");
                String name = resultSet.getString("name");
                String job = resultSet.getString("job_title");
                double salary = resultSet.getDouble("salary");

                System.out.println(String.format("Id: %d | name: %s | Position: %s | salary: %f",id,name,job,salary));
                System.out.println("______________________________________________________________");
            }

            resultSet.close();
            preparedStatement.close();
            connection.close();
            System.out.println("Connection Closed Successfully.");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
