package com.kdelectronics.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseConnection {

    private static final String URL = "jdbc:sqlite:kd_electronics.db";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    public static void initializeDatabase() {
        String sql = "CREATE TABLE IF NOT EXISTS products (" +
                     "code TEXT PRIMARY KEY," +
                     "name TEXT NOT NULL," +
                     "description TEXT," +
                     "base_price REAL NOT NULL," +
                     "sale_price REAL NOT NULL," +
                     "category TEXT," +
                     "quantity INTEGER NOT NULL," +
                     "active INTEGER NOT NULL DEFAULT 1" +
                     ")";

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
            System.out.println("Database initialized successfully.");
        } catch (SQLException e) {
            System.out.println("Error initializing database: " + e.getMessage());
        }
    }
}
