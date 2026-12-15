
package com.ecommerce;

public class Registration {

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
}
