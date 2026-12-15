
package com.ecommerce;

public class User {

    // Login method
    public static boolean login(String username, String password) {

        if (username == null || password == null) {
            return false;
        }

        if (username.isEmpty() || password.isEmpty()) {
            return false;
        }

        return username.equals("admin") &&
               password.equals("1234");
    }

    // Registration method
    public static boolean register(String name, String email,
                                   String password) {

        if (name == null || email == null || password == null) {
            return false;
        }

        if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
            return false;
        }

        if (!email.contains("@") || !email.contains(".")) {
            return false;
        }

        if (password.length() < 6) {
            return false;
        }

        return !email.equals("existing@gmail.com");
    }

    // Logout method
    public static boolean logout(boolean loggedIn) {

        if (loggedIn) {
            return true;
        }

        return false;
    }
}
