package com.payroll;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL = System.getenv().getOrDefault(
            "DB_URL", "jdbc:mysql://localhost:3306/payroll_management");
    private static final String USER = requiredEnvironmentVariable("DB_USERNAME");
    private static final String PASSWORD = requiredEnvironmentVariable("DB_PASSWORD");

    private static String requiredEnvironmentVariable(String name) {
        String value = System.getenv(name);
        if (value == null || value.isBlank()) {
            throw new IllegalStateException("Required environment variable is not set: " + name);
        }
        return value;
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static void main(String[] args) {
        try (Connection connection = getConnection()) {
            System.out.println("=================================");
            System.out.println("DATABASE CONNECTION SUCCESSFUL");
            System.out.println("Payroll Management System");
            System.out.println("=================================");
        } catch (SQLException e) {
            System.err.println("DATABASE CONNECTION FAILED: " + e.getMessage());
        }
    }
}
