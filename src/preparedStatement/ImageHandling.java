package preparedStatement;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ImageHandling {
    public static void main(String[] args) {
        String url = "jdbc:mysql://127.0.0.1:3306/jdbc";
        String username = "root";
        String password = "admin@123";
        String image_path ="C:\\Users\\hkmah\\Downloads\\NarendraModiji-Abstract.png";
        String query = "INSERT INTO image_table(image_data) VALUES (?)";

        try{
            Connection connection = DriverManager.getConnection(url,username,password);
            System.out.println("Connection Established Successfully.");

            FileInputStream fileInputStream = new FileInputStream(image_path);
            byte[] image_data = new byte[fileInputStream.available()];
            fileInputStream.read(image_data);

            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setBytes(1,image_data);
            int row_affected = preparedStatement.executeUpdate();

            if(row_affected>0){
                System.out.println("Image inserted...");
            }else {
                System.out.println("Image is not inserted...");
            }

            preparedStatement.close();
            connection.close();

        } catch (SQLException | IOException e) {
            System.out.println(e.getMessage());
        }

    }
}
