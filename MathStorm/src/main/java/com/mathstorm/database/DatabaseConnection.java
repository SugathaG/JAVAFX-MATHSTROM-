package com.mathstorm.database;

import java.sql.*;

public class DatabaseConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/strom";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "root"; // Change this to your MySQL root password
    
    public static Connection getConnection() throws SQLException {
        String[] passwords = {"", "root", "password", "admin", "123456"};
        SQLException lastException = null;
        
        for (String pwd : passwords) {
            try {
                return DriverManager.getConnection(URL, USERNAME, pwd);
            } catch (SQLException e) {
                lastException = e;
                continue;
            }
        }
        throw lastException;
    }
    
    private static Connection getConnectionToServer() throws SQLException {
        String[] passwords = {"", "root", "password", "admin", "123456"};
        SQLException lastException = null;
        
        for (String pwd : passwords) {
            try {
                return DriverManager.getConnection("jdbc:mysql://localhost:3306/", USERNAME, pwd);
            } catch (SQLException e) {
                lastException = e;
                continue;
            }
        }
        throw lastException;
    }
    
    public static void initializeDatabase() {
        try {
            // First connect without specifying database to create it
            Connection conn = getConnectionToServer();
            Statement stmt = conn.createStatement();
            stmt.execute("CREATE DATABASE IF NOT EXISTS strom");
            stmt.close();
            conn.close();
            
            // Now connect to the strom database and create tables
            conn = getConnection();
            stmt = conn.createStatement();
            
            String createUsersTable = "CREATE TABLE IF NOT EXISTS users (" +
                "id INT AUTO_INCREMENT PRIMARY KEY," +
                "username VARCHAR(50) UNIQUE NOT NULL, " +
                "password VARCHAR(100) NOT NULL, " +
                "high_score INT DEFAULT 0)";
            
            String createScoresTable = "CREATE TABLE IF NOT EXISTS scores (" +
                "id INT AUTO_INCREMENT PRIMARY KEY, " +
                "user_id INT, " +
                "score INT, " +
                "date_achieved TIMESTAMP DEFAULT CURRENT_TIMESTAMP, " +
                "FOREIGN KEY (user_id) REFERENCES users(id))";
            
            stmt.execute(createUsersTable);
            stmt.execute(createScoresTable);
            stmt.close();
            conn.close();
        } catch (SQLException e) {
            System.out.println("Database setup failed: " + e.getMessage());
            e.printStackTrace();
        }
    }
}