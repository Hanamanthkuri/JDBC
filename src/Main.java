import java.sql.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        String url = "jdbc:mysql://127.0.0.1:3306/mydb";
        String username = "root";
        String password = "Hanamu@123";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }


        try {
            Connection connection = DriverManager.getConnection(url, username, password);

            String query = "INSERT INTO students(name, age, marks) VALUES (?, ?, ?)";
            PreparedStatement preparedStatement = connection.prepareStatement(query);

            Scanner scanner = new Scanner(System.in);

            while (true) {

                System.out.print("Enter name: ");
                String name = scanner.next();

                System.out.print("Enter age: ");
                int age = scanner.nextInt();

                System.out.print("Enter marks: ");
                double marks = scanner.nextDouble();

                preparedStatement.setString(1, name);
                preparedStatement.setInt(2, age);
                preparedStatement.setDouble(3, marks);

                preparedStatement.addBatch();   // ✅ Correct

                System.out.print("If you want to insert more data (Y/N): ");
                String choice = scanner.next();

                if (choice.equalsIgnoreCase("N")) {
                    break;
                }
            }

            int[] arr = preparedStatement.executeBatch();

            for (int i = 0; i < arr.length; i++) {
                System.out.println("Row " + (i + 1) + " inserted successfully.");
            }

            preparedStatement.close();
            connection.close();
            scanner.close();

        }catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}