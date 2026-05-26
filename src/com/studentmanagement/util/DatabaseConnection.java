package com.studentmanagement.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Database Connection Utility Class
 * Handles JDBC connection establishment and management
 * Implements Singleton pattern for single database connection
 */
public class DatabaseConnection {
    
    // Database Configuration
    private static final String DB_URL = "jdbc:mysql://localhost:3306/student_management_db";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "root";
    private static final String DB_DRIVER = "com.mysql.cj.jdbc.Driver";
    
    // Singleton instance
    private static Connection connection = null;
    
    /**
     * Private constructor to prevent instantiation
     */
    private DatabaseConnection() {
    }
    
    /**
     * Get database connection
     * Establishes connection if not already connected
     * 
     * @return Connection object
     * @throws SQLException if connection fails
     */
    public static Connection getConnection() throws SQLException {
        try {
            // Load JDBC Driver
            Class.forName(DB_DRIVER);
            
            // Create new connection if connection is null or closed
            if (connection == null || connection.isClosed()) {
                connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
                System.out.println("✓ Database connection established successfully!");
            }
        } catch (ClassNotFoundException e) {
            System.err.println("✗ MySQL JDBC Driver not found!");
            System.err.println("  Please add mysql-connector-java-X.X.X.jar to your classpath");
            throw new SQLException("Driver not found: " + e.getMessage(), e);
        } catch (SQLException e) {
            System.err.println("✗ Failed to connect to database!");
            System.err.println("  URL: " + DB_URL);
            System.err.println("  Error: " + e.getMessage());
            throw e;
        }
        
        return connection;
    }
    
    /**
     * Close database connection
     * Should be called when application terminates
     */
    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("✓ Database connection closed successfully!");
            }
        } catch (SQLException e) {
            System.err.println("✗ Error closing database connection: " + e.getMessage());
        }
    }
    
    /**
     * Test database connectivity
     * 
     * @return true if connection is successful, false otherwise
     */
    public static boolean testConnection() {
        try {
            Connection conn = getConnection();
            return conn != null && !conn.isClosed();
        } catch (SQLException e) {
            System.err.println("Connection test failed: " + e.getMessage());
            return false;
        }
    }
}
