package com.skillswap.util;

import com.skillswap.model.User;

public class SessionManager {
    private static User currentUser;

    private SessionManager() { }

    public static User getCurrentUser() { return currentUser; }
    public static void login(User user) { currentUser = user; }
    public static void logout() { currentUser = null; }
}