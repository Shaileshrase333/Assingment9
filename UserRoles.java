package Assingment9;

import java.util.LinkedHashMap;

public class UserRoles {

    public static void main(String[] args) {

        LinkedHashMap<String, String> userRoles = new LinkedHashMap<>();


        userRoles.put("admin", "Alice");
        userRoles.put("editor", "Bob");
        userRoles.put("viewer", "Charlie");
        userRoles.put("moderator", "David");


        System.out.println("User Roles (in insertion order):");
        for (var entry : userRoles.entrySet()) {
            System.out.println("Role: " + entry.getKey() + ", User: " + entry.getValue());
        }
    }
}
