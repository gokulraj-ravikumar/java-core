package com.gokul.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Modern JDBC Reference.
 * Covers: Try-With-Resources (Auto-closing) and PreparedStatement (Security).
 */
public class JdbcModernDemo {

    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/world";
        String user = "root";
        String pass = "1234";

        // We want to find a specific language safely
        String targetLanguage = "Tamil";

        // 1. Try-With-Resources
        // Any class declared inside these parentheses that implements 'AutoCloseable'
        // will automatically be closed by Java, even if it crashes! No 'finally' block needed.

        // 2. The SQL Query uses '?' as placeholders
        String sql = "SELECT CountryCode, Language FROM countrylanguage WHERE Language = ?";

        try (Connection conn = DriverManager.getConnection(url, user, pass);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            // 3. Bind the parameters safely (Prevents SQL Injection)
            pstmt.setString(1, targetLanguage); // The '1' means the 1st question mark

            try (ResultSet rs = pstmt.executeQuery()) {
                System.out.println("--- Countries with language: " + targetLanguage + " ---");

                while (rs.next()) {
                    System.out.println(rs.getString("CountryCode")
                            + " - " + rs.getString("Language"));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
