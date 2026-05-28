package preparedStatement;

import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.*;

public class ImageHandling2 {
    public static void main(String[] args) {

        String url = "jdbc:mysql://127.0.0.1:3306/jdbc";
        String username = "root";
        String password = "admin@123";
        String Folder_path = "D:\\Image\\";
        String query = "SELECT image_data FROM image_table WHERE image_id = ?";
        String image_path = Folder_path+"extractedImage.png";

        try{
            Connection connection = DriverManager.getConnection(url,username,password);
            System.out.println("Connection Established Successfully.");

            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setInt(1,1);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()){
                byte[] image_data = resultSet.getBytes("image_data");
                FileOutputStream fileOutputStream = new FileOutputStream(image_path);
                fileOutputStream.write(image_data);
                System.out.println("Image Successfully extracted.");
            }else {
                System.out.println("Failed...");
            }

            resultSet.close();
            preparedStatement.close();
            connection.close();

        } catch (SQLException | IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
