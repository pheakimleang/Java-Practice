package SQLconnection;

import java.sql.*;

public class JDBCSQL {
    public static void main(String[] args) {
        try {
            Connection connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/sv20_db",
                    "root",
                    "Annko2007"
            );
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery("SELECT * FROM students");
            System.out.println("-".repeat(50));
            System.out.printf("%-3s %-20s %-30s %-35s %-5s%n",
                    "ID", "Name", "Email", "Major", "GPA");
            System.out.println("-".repeat(50));
            while (resultSet.next()) {
                System.out.printf("%-3d %-20s %-30s %-35s %-5.2f%n",
                        resultSet.getInt("id"),
                        resultSet.getString("name"),
                        resultSet.getString("email"),
                        resultSet.getString("major"),
                        resultSet.getDouble("gpa"));
            }
            System.out.println("-".repeat(50));
            resultSet.close();
            statement.close();
            connection.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}