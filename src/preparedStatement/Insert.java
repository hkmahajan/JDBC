package preparedStatement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;


public class Insert {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        String url = "jdbc:mysql://127.0.0.1:3306/jdbc";
        String username = "root";
        String password = "admin@123";

        String query = "INSERT INTO emp(id,name,job_title,salary) VALUES (?,?,?,?)";

        try{
            Connection connection = DriverManager.getConnection(url,username,password);
            System.out.println("Connection Established Successfully.");

            PreparedStatement preparedStatement = connection.prepareStatement(query);
            System.out.println("Enter the data to be inserted.....");
            System.out.print("Enter emp id: ");
            preparedStatement.setInt(1,scanner.nextInt());scanner.nextLine();
            System.out.print("Enter emp name: ");
            preparedStatement.setString(2,scanner.nextLine());
            System.out.print("Enter emp job title: ");
            preparedStatement.setString(3,scanner.nextLine());
            System.out.print("Enter emp salary: ");
            preparedStatement.setDouble(4,scanner.nextDouble());

            int row_affected = preparedStatement.executeUpdate();

            if(row_affected>0){
                System.out.println("Data Inserted...");
            }else {
                System.out.println("Failed...");
            }

            preparedStatement.close();
            connection.close();
            System.out.println("Connection Closed Successfully.");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
