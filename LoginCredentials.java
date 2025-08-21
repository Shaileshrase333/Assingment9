package Assingment9;

import java.util.Hashtable;

public class LoginCredentials {

    public static void main(String[] args) {

        Hashtable<String, String> login = new Hashtable<>();


        login.put("user1", "pass1");
        login.put("user2", "pass2");
        login.put("admin", "admin123");



        // 1. Try adding null value
        // login.put("user3", null);

        // 2. Try adding null key
        // login.put(null, "nopass");

        // Entries print karte hai
        System.out.println("Login Credentials:");
        for (var entry : login.entrySet()) {
            System.out.println("Username: " + entry.getKey() + ", Password: " + entry.getValue());
        }
    }
}
