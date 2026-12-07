package com.skillswap.util;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseInitializer {

    private static final String[] TABLES = {
            """
        CREATE TABLE IF NOT EXISTS users (
            id INTEGER PRIMARY KEY AUTOINCREMENT,
            name TEXT NOT NULL,
            email TEXT NOT NULL UNIQUE,
            password_hash TEXT NOT NULL,
            bio TEXT,
            languages TEXT
        )""",
            """
        CREATE TABLE IF NOT EXISTS user_skills (
            id INTEGER PRIMARY KEY AUTOINCREMENT,
            user_id INTEGER NOT NULL,
            skill TEXT NOT NULL,
            type TEXT NOT NULL,
            level TEXT,
            FOREIGN KEY (user_id) REFERENCES users(id)
        )""",
            """
        CREATE TABLE IF NOT EXISTS swaps (
            id INTEGER PRIMARY KEY AUTOINCREMENT,
            requester_id INTEGER NOT NULL,
            partner_id INTEGER NOT NULL,
            teach_skill TEXT NOT NULL,
            learn_skill TEXT NOT NULL,
            message TEXT,
            status TEXT NOT NULL DEFAULT 'PENDING',
            created_at TEXT,
            FOREIGN KEY (requester_id) REFERENCES users(id),
            FOREIGN KEY (partner_id) REFERENCES users(id)
        )""",
            """
        CREATE TABLE IF NOT EXISTS messages (
            id INTEGER PRIMARY KEY AUTOINCREMENT,
            swap_id INTEGER NOT NULL,
            sender_id INTEGER NOT NULL,
            text TEXT NOT NULL,
            sent_at TEXT,
            FOREIGN KEY (swap_id) REFERENCES swaps(id)
        )""",
            """
        CREATE TABLE IF NOT EXISTS sessions (
            id INTEGER PRIMARY KEY AUTOINCREMENT,
            swap_id INTEGER NOT NULL,
            created_by INTEGER NOT NULL,
            scheduled_at TEXT NOT NULL,
            duration_minutes INTEGER,
            topic TEXT,
            status TEXT NOT NULL DEFAULT 'PROPOSED',
            FOREIGN KEY (swap_id) REFERENCES swaps(id)
        )""",
            """
        CREATE TABLE IF NOT EXISTS reviews (
            id INTEGER PRIMARY KEY AUTOINCREMENT,
            swap_id INTEGER NOT NULL,
            reviewer_id INTEGER NOT NULL,
            reviewed_user_id INTEGER NOT NULL,
            rating INTEGER NOT NULL,
            comment TEXT,
            UNIQUE (swap_id, reviewer_id)
        )"""
    };

    public static void init() {
        try (Connection c = DbConnection.get(); Statement st = c.createStatement()) {
            for (String sql : TABLES) {
                st.execute(sql);
            }
            System.out.println("Database ready.");
        } catch (SQLException e) {
            throw new RuntimeException("Could not create tables", e);
        }
    }
}