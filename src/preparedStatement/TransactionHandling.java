package preparedStatement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class TransactionHandling {
    public static void main(String[] args) {

        String url = "jdbc:mysql://127.0.0.1:3306/jdbc";
        String username = "root";
        String password = "admin@123";
        String withdrawalQuery = "UPDATE acc SET bal = bal - ? WHERE acc_no = ? AND bal >= ?";
        String depositQuery = "UPDATE acc SET bal=bal+? WHERE acc_no = ?";

        try{
            Connection connection = DriverManager.getConnection(url,username,password);
            System.out.println("Connection Successfully Established.");
            connection.setAutoCommit(false);

            try{
                PreparedStatement withdrawal = connection.prepareStatement(withdrawalQuery);
                PreparedStatement deposit = connection.prepareStatement(depositQuery);

                withdrawal.setInt(1,2000);
                withdrawal.setString(2,"ACC01");
                withdrawal.setInt(3,2000);
                deposit.setInt(1,2000);
                deposit.setString(2,"ACC02");

                int rowAffectedWithdrawal = withdrawal.executeUpdate();
                int rowAffectedDeposit = deposit.executeUpdate();

                if(rowAffectedDeposit>0 && rowAffectedWithdrawal>0){
                    connection.commit();
                    System.out.println("Transaction Successful...");
                }else {
                    connection.rollback();
                    System.out.println("Transaction Failed...");
                }

                withdrawal.close();
                deposit.close();
            } catch (SQLException e) {
                connection.rollback();
                System.out.println(e.getMessage());
            }

            connection.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
