package statement.HotelManagementSystem;

import java.sql.*;
import java.util.Scanner;

public class HotelManagement {

    private static final String url = "jdbc:mysql://127.0.0.1:3306/hotel";
    private static final String username = "root";
    private static final String password = "admin@123";


    public static void main(String[] args) throws InterruptedException{
        Scanner scanner = new Scanner(System.in);

        try{
            Connection connection = DriverManager.getConnection(url,username,password);

            Statement statement = connection.createStatement();

            while(true){
                System.out.println("=====Welcome to Hotel Reservation management System=====");
                System.out.println("1.Reserve a Room.");
                System.out.println("2.View Reservation.");
                System.out.println("3.Get a Room.");
                System.out.println("4.Update Reservation.");
                System.out.println("5.Delete Reservation.");
                System.out.println("6.Exit");
                System.out.println("=========================================================");

                System.out.print("Select above option: ");
                int choice = scanner.nextInt();

                switch (choice){
                    case 1 : reserveRoom(statement,scanner);
                        break;
                    case 2 : viewReservation(statement);
                        break;
                    case 3: getRoom(statement,scanner);
                        break;
                    case 4: updateReservation(statement,scanner);
                        break;
                    case 5: deleteReservation(statement,scanner);
                        break;
                    case 6: exitMsg();
                        statement.close();
                        connection.close();
                        scanner.close();
                        return;
                    default:
                        System.out.println("Enter Valid Choice......!");
                }
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void exitMsg() throws InterruptedException {
        System.out.print("Thanks For Booking.");
        for(int i=0;i<5;i++){
            Thread.sleep(500);
            System.out.print(".");
        }
    }

    private static void deleteReservation(Statement statement, Scanner scanner) throws SQLException {
        System.out.print("Enter Room No: ");
        int roomnnumber = scanner.nextInt();

        String query = "DELETE FROM reservation WHERE room_number = '"+roomnnumber+"'";

        try{
            int row_affected = statement.executeUpdate(query);
            if(row_affected>0){
                System.out.println("Reservation Deleted Successfully.");
            }else {
                System.out.println("Failed to Delete.");
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void updateReservation(Statement statement, Scanner scanner) {
        System.out.print("Enter Room No: ");
        int roomnnumber = scanner.nextInt();
        System.out.print("Enter Guest Name: ");
        scanner.nextLine();
        String name = scanner.nextLine();
        System.out.print("Enter Contact Number: ");
        long contact_number = scanner.nextLong();

        String query =
                "UPDATE reservation SET guest_name = '"+name+
                        "', contact_number = '"+contact_number+
                        "' WHERE room_number = '"+roomnnumber+"'";

        try{
            int row_affected = statement.executeUpdate(query);

            if(row_affected>0){
                System.out.printf("Welcome Mr/Ms %s your room is booked....%n",name);
                System.out.println("Thanks For Booking");
            }else {
                System.out.println("Room is not book...");
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }


    }

    private static void getRoom(Statement statement, Scanner scanner) {

        System.out.print("Plz Provide Room Number: ");
        int room_number = scanner.nextInt();
        String query = "SELECT * FROM reservation WHERE room_number = '"+room_number+"'";

        try{
            ResultSet resultSet = statement.executeQuery(query);
            System.out.println("Current Reservation: ");
            System.out.println("_______________________________________________________________________________________________________");
            while (resultSet.next()){
                int room = resultSet.getInt("room_number");
                String name = resultSet.getString("guest_name");
                long contact = resultSet.getLong("contact_number");
                Timestamp timeStamp = resultSet.getTimestamp("reservation_date");
                System.out.printf("Room Number: %d | Name: %s | contact: %d | Reservation Time: %tc %n%n",room,name,contact,timeStamp);
                System.out.println("_______________________________________________________________________________________________________");
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void viewReservation(Statement statement) {

        String query = "SELECT * FROM reservation;";

        try{
            ResultSet resultSet = statement.executeQuery(query);
            System.out.println("Current Reservation: ");
            System.out.println("_______________________________________________________________________________________________________");
            while (resultSet.next()){
                int room = resultSet.getInt("room_number");
                String name = resultSet.getString("guest_name");
                long contact = resultSet.getLong("contact_number");
                Timestamp timeStamp = resultSet.getTimestamp("reservation_date");
                System.out.printf("Room Number: %d | Name: %s | contact: %d | Reservation Time: %tc %n%n",room,name,contact,timeStamp);
                System.out.println("_______________________________________________________________________________________________________");
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void reserveRoom(Statement statement, Scanner scanner) {
        System.out.print("Enter Guest Name: ");
        scanner.nextLine();
        String name = scanner.nextLine();
        System.out.print("Enter Room Number: ");
        int room_number = scanner.nextInt();
        System.out.print("Enter Contact Number: ");
        long contact_number = scanner.nextLong();

        String query =
                "INSERT INTO reservation(guest_name, room_number, contact_number) " +
                        "VALUES ('"+name+"', '"+room_number+"', '"+contact_number+"')";

        try{
            int row_affected = statement.executeUpdate(query);

            if(row_affected>0){
                System.out.printf("Welcome Mr/Ms %s your room is booked....%n",name);
                System.out.println("Thanks For Booking");
            }else {
                System.out.println("Room is not book...");
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
