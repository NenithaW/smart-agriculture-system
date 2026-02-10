package com.smartagri.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static DBConnection dbConnection;
    private Connection connection;

    private DBConnection() throws ClassNotFoundException, SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            try {
                Class.forName("com.mysql.jdbc.Driver");
            } catch (ClassNotFoundException ex) {
                throw new ClassNotFoundException("MySQL JDBC Driver not found. Please add mysql-connector-j.jar to lib folder.");
            }
        }
        
        // Connect to mysql server without DB to create it
        try (Connection tempConn = DriverManager.getConnection("jdbc:mysql://localhost:3306/?useSSL=false&allowPublicKeyRetrieval=true", "root", "")) {
            try (java.sql.Statement stmt = tempConn.createStatement()) {
                stmt.executeUpdate("CREATE DATABASE IF NOT EXISTS smart_agriculture_db");
            }
        }

        // Connect to the actual database
        connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/smart_agriculture_db?useSSL=false&allowPublicKeyRetrieval=true", "root", "");
        
        // Initialize tables
        try (java.sql.Statement stmt = connection.createStatement()) {
            
            // 1. Users
            String createUsers = "CREATE TABLE IF NOT EXISTS users (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY," +
                    "username VARCHAR(50) NOT NULL UNIQUE," +
                    "password VARCHAR(50) NOT NULL," +
                    "role VARCHAR(20) NOT NULL" +
                    ")";
            stmt.executeUpdate(createUsers);
            
            // 2. Seasons
            String createSeasons = "CREATE TABLE IF NOT EXISTS seasons (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY," +
                    "name VARCHAR(50) NOT NULL," +
                    "start_date DATE," +
                    "end_date DATE" +
                    ")";
            stmt.executeUpdate(createSeasons);
            
            // 3. Crops
            String createCrops = "CREATE TABLE IF NOT EXISTS crops (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY," +
                    "farmer_id INT," +
                    "season_id INT," +
                    "crop_name VARCHAR(100) NOT NULL," +
                    "land_area DOUBLE NOT NULL," +
                    "expected_harvest_date DATE," +
                    "expected_quantity DOUBLE," +
                    "FOREIGN KEY (farmer_id) REFERENCES users(id) ON DELETE SET NULL," +
                    "FOREIGN KEY (season_id) REFERENCES seasons(id) ON DELETE SET NULL" +
                    ")";
            stmt.executeUpdate(createCrops);
            
            // Default Data
            
            // Admin User
            // Admin User
            stmt.executeUpdate("INSERT INTO users (username, password, role) " +
                    "SELECT * FROM (SELECT 'admin' AS u, 'admin' AS p, 'Administrator' AS r) AS tmp " +
                    "WHERE NOT EXISTS (SELECT username FROM users WHERE username = 'admin') LIMIT 1");
            
            // Default Season (ID 1)
             stmt.executeUpdate("INSERT INTO seasons (id, name, start_date, end_date) " +
                    "SELECT * FROM (SELECT 1 AS id, 'Default Season (2026)' AS n, '2026-01-01' AS s, '2026-12-31' AS e) AS tmp " +
                    "WHERE NOT EXISTS (SELECT id FROM seasons WHERE id = 1) LIMIT 1");
        }
    }

    public static DBConnection getInstance() throws ClassNotFoundException, SQLException {
        if (dbConnection == null) {
            dbConnection = new DBConnection();
        } else if (dbConnection.getConnection().isClosed()) {
            dbConnection = new DBConnection();
        }
        return dbConnection;
    }

    public Connection getConnection() {
        return connection;
    }
}
