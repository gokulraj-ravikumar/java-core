package com.gokul.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Complete JDBC CRUD Reference.
 * Demonstrates Create, Read, Update, and Delete operations using PreparedStatement.
 */
public class JdbcCrudDemo {

    // Database credentials
    private static final String URL = "jdbc:mysql://localhost:3306/company_db";
    private static final String USER = "root";
    private static final String PASS = "password123";

    public static void main(String[] args) {
        // Execute the full CRUD lifecycle
        insertEmployee("Gokul", "QA Analyst");
        getEmployee(1); // The "Read" operation
        updateEmployeeRole(1, "Software Development Engineer");
        deleteEmployee(2);
    }

    /**
     * C: CREATE (Insert)
     */
    public static void insertEmployee(String name, String role) {
        System.out.println("--- CREATE ---");
        String sql = "INSERT INTO employees (name, role) VALUES (?, ?)";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, name);
            pstmt.setString(2, role);

            // executeUpdate() is used for INSERT, UPDATE, DELETE
            int rowsAffected = pstmt.executeUpdate();
            System.out.println("Inserted safely. Rows affected: " + rowsAffected);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * R: READ (Select)
     */
    public static void getEmployee(int id) {
        System.out.println("\n--- READ ---");
        String sql = "SELECT id, name, role FROM employees WHERE id = ?";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);

            // executeQuery() is used ONLY for SELECT statements. It returns a ResultSet.
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) { // Move cursor to the first matching row
                    String name = rs.getString("name");
                    String role = rs.getString("role");
                    System.out.println("Found Employee -> ID: " + id + " | Name: " + name + " | Role: " + role);
                } else {
                    System.out.println("No employee found with ID: " + id);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * U: UPDATE
     */
    public static void updateEmployeeRole(int id, String newRole) {
        System.out.println("\n--- UPDATE ---");
        String sql = "UPDATE employees SET role = ? WHERE id = ?";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, newRole);
            pstmt.setInt(2, id);

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Employee ID " + id + " updated to: " + newRole);
            } else {
                System.out.println("No employee found with ID " + id);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * D: DELETE
     */
    public static void deleteEmployee(int id) {
        System.out.println("\n--- DELETE ---");
        String sql = "DELETE FROM employees WHERE id = ?";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Deleted successfully. Rows affected: " + rowsAffected);
            } else {
                System.out.println("No employee found to delete with ID " + id);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}