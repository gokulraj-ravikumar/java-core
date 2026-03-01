package com.gokul.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;

/**
 * Basic JDBC Reference for Beginners.
 * Note: This shows the explicit steps. In production, we use try-with-resources.
 */
public class JdbcBasicDemo {

    public static void main(String[] args) {

        // 1. The Connection Details
        // Format: jdbc:<database_type>://<host>:<port>/<database_name>
        String url = "jdbc:mysql://localhost:3306/world";
        String username = "root";
        String password = "1234";

        // Declare resources outside the try block so they can be closed in 'finally'
        Connection connection = null;
        Statement statement = null;
        ResultSet resultSet = null;

        try {
            // 2. Establish the Connection
            System.out.println("Connecting to database...");
            connection = DriverManager.getConnection(url, username, password);
            System.out.println("Connection successful!\n");

            // 3. Create the Statement
            statement = connection.createStatement();
            String sql = "SELECT * FROM city limit 10";


            // 4. Execute the Query
            resultSet = statement.executeQuery(sql);

            // 5. Process the Results
            // The ResultSet acts like a cursor pointing to the current row.
            // rs.next() moves the cursor to the 1st row, then 2nd row, etc.
            while (resultSet.next()) {
                // Retrieve data by column name (or column index like getInt(1))
                int id = resultSet.getInt("id");
                String name = resultSet.getString("name");
                String countryCode = resultSet.getString("countrycode");

                System.out.printf("ID: %d | Name: %s | Country Code: %s%n", id, name, countryCode);
//                System.out.println("ID: " + id + " | Name: " + name + " | Country Code: " + countrycode);
            }

        } catch (SQLException e) {
            System.out.println("Database error occurred!");
            e.printStackTrace();
        } finally {
            // 6. Close Resources (Must be done in reverse order of creation)
            try {
                if (resultSet != null) resultSet.close();
                if (statement != null) statement.close();
                if (connection != null) connection.close();
                System.out.println("\nConnections closed safely.");
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}