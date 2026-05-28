package statement.CURD;

import java.sql.*;

public class SelectQuery {
    public static void main(String[] args) {

        String url = "jdbc:mysql://127.0.0.1:3306/jdbc";
        String username = "root";
        String password = "admin@123";
        String query = "SELECT * FROM EMP;";
        try{
            Connection conn = DriverManager.getConnection(url,username,password);
            System.out.println("Connection Established Successfully.");

            Statement stmt = conn.createStatement();

            ResultSet resultSet = stmt.executeQuery(query);

            System.out.println("==========Employee Details==========");
            while (resultSet.next()){
                int id = resultSet.getInt("id");
                String name = resultSet.getString("name");
                String job = resultSet.getString("job_title");
                double salary = resultSet.getDouble("salary");
                System.out.println("________________________________________________________________________________");
                System.out.println(String.format("ID: %d | Name: %s | Job_Title: %s | Salary: %f",id,name,job,salary));
            }
                System.out.println("________________________________________________________________________________");
            resultSet.close();
            stmt.close();
            conn.close();

            System.out.println("Connection Closed Successfully.");

        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }
}
