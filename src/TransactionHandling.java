import java.sql.*;
import java.util.Scanner;

public class TransactionHandling {
    public static void main(String[] args) {

        String url = "jdbc:mysql://127.0.0.1:3306/emp";
        String username = "root";
        String password = "Hanamu@123";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        try {
            Connection connection = DriverManager.getConnection(url, username, password);
            connection.setAutoCommit(false);

            String debit_query = "UPDATE accounts SET balance = balance - ? WHERE account_number= ?";
            String credit_query = "UPDATE accounts SET balance = balance + ? WHERE account_number = ?";
            PreparedStatement debitPreparedStatement = connection.prepareStatement(debit_query);
            PreparedStatement creditPreparedStatement = connection.prepareStatement(credit_query);
            Scanner scanner = new Scanner(System.in);
            System.out.print("Enter account no :");
            int account_number = scanner.nextInt();
            System.out.print("Enter amount :");
            double amount = scanner.nextDouble();
            debitPreparedStatement.setDouble(1, amount);
            debitPreparedStatement.setInt(2, account_number);
            creditPreparedStatement.setDouble(1, amount);
            creditPreparedStatement.setInt(2, 101);

            debitPreparedStatement.executeUpdate();
            creditPreparedStatement.executeUpdate();
            if (isSufficient(connection, account_number, amount)) {

                debitPreparedStatement.executeUpdate();
                creditPreparedStatement.executeUpdate();

                connection.commit();

                System.out.println("Transaction Successful");

            } else {

                connection.rollback();

                System.out.println("Insufficient Balance");
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }

    static boolean isSufficient(Connection connection, int account_number, double amount) {
        try {
            String query = "SELECT balance FROM accounts WHERE account_number = ?";

            PreparedStatement preparedStatement = connection.prepareStatement(query);

            preparedStatement.setInt(1, account_number);

            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                double current_balance = resultSet.getDouble("balance");

                if (current_balance >= amount) {
                    return true;
                } else {
                    return false;
                }
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return false;
    }
}