package com.skillswap.service;

import com.skillswap.dao.UserDao;
import com.skillswap.model.User;
import com.skillswap.util.PasswordUtil;

import java.sql.SQLException;

public class AuthService {
    private final UserDao userDao = new UserDao();

    public User register(String name, String email, String password, String confirm) {
        if (name == null || name.isBlank() || email == null || email.isBlank()) {
            throw new IllegalArgumentException("All fields are required.");
        }
        if (!email.matches("^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+$")) {
            throw new IllegalArgumentException("Enter a valid email address.");
        }
        if (password.length() < 6) {
            throw new IllegalArgumentException("Password must be at least 6 characters.");
        }
        if (!password.equals(confirm)) {
            throw new IllegalArgumentException("Passwords do not match.");
        }
        try {
            String cleanEmail = email.trim().toLowerCase();
            if (userDao.findByEmail(cleanEmail) != null) {
                throw new IllegalArgumentException("This email is already registered.");
            }
            User user = new User(0, name.trim(), cleanEmail, PasswordUtil.hash(password), "", "");
            user.setId(userDao.insert(user));
            return user;
        } catch (SQLException e) {
            throw new RuntimeException("Database error while registering.", e);
        }
    }

    public User login(String email, String password) {
        try {
            User user = userDao.findByEmail(email.trim().toLowerCase());
            if (user == null || !PasswordUtil.verify(password, user.getPasswordHash())) {
                throw new IllegalArgumentException("Invalid email or password.");
            }
            return user;
        } catch (SQLException e) {
            throw new RuntimeException("Database error while logging in.", e);
        }
    }
}