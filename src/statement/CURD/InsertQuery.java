package statement.CURD;

import java.sql.*;

public class InsertQuery {
    public static void main(String[] args) {
        String url = "jdbc:mysql://127.0.0.1:3306/jdbc";
        String username = "root";
        String password = "admin@123";

        String query = """
        INSERT INTO emp(id, name, job_title, salary) VALUES
        (111, 'Arjun', 'Cloud Engineer', 85000),
        (112, 'Meera', 'UI/UX Designer', 52000),
        (113, 'Sahil', 'Cyber Security Analyst', 78000),
        (114, 'Pooja', 'Data Analyst', 68000),
        (115, 'Yash', 'Machine Learning Engineer', 95000),
        (116, 'Kavya', 'Technical Support Engineer', 40000),
        (117, 'Nikhil', 'Android Developer', 62000),
        (118, 'Ritika', 'Business Analyst', 71000),
        (119, 'Aditya', 'Network Engineer', 56000),
        (120, 'Simran', 'Software Tester', 47000)
        """;


        try{
            Connection connection = DriverManager.getConnection(url,username,password);
            System.out.println("Connection Established Successfully.");

            Statement statement = connection.createStatement();
            int row_affected = statement.executeUpdate(query);

            if(row_affected>=1){
                System.out.println("Data inserted, "+row_affected+" row(s) affected.");
            }else{
                System.out.println("Datat insertion failed.");
            }

            statement.close();
            connection.close();

            System.out.println("Connection Closed Successfully.");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
