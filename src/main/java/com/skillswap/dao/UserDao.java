package com.skillswap.dao;

import com.skillswap.model.User;
import com.skillswap.util.DbConnection;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class UserDao {

    public User findByEmail(String email) throws SQLException {
        String sql = "SELECT id, name, email, password_hash, bio, languages FROM users WHERE email = ?";
        try (PreparedStatement ps = DbConnection.get().prepareStatement(sql)) {
            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? map(rs) : null;
            }
        }
    }

    public int insert(User user) throws SQLException {
        String sql = "INSERT INTO users(name, email, password_hash, bio, languages) VALUES (?,?,?,?,?)";
        try (PreparedStatement ps = DbConnection.get().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, user.getName());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getPasswordHash());
            ps.setString(4, user.getBio());
            ps.setString(5, user.getLanguages());
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                return keys.next() ? keys.getInt(1) : -1;
            }
        }
    }

    private User map(ResultSet rs) throws SQLException {
        return new User(rs.getInt("id"), rs.getString("name"), rs.getString("email"),
                rs.getString("password_hash"), rs.getString("bio"), rs.getString("languages"));
    }
}