package com.skillswap.util;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConnection {                        // Singleton: one goalkeeper only
    private static final String URL = "jdbc:sqlite:skillswap.db";
    private static Connection connection;

    private DbConnection() { }                     // nobody can create a second one

    public static Connection get() throws SQLException {
        if (connection == null || connection.isClosed()) {
            connection = DriverManager.getConnection(URL);
        }
        return connection;
    }
}