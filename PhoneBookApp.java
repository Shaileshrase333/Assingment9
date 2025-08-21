package Assingment9;

import java.util.Hashtable;
import java.util.Scanner;

public class PhoneBookApp {

    public static void main(String[] args) {

        Hashtable<String, String> phoneBook = new Hashtable<>();
        Scanner sc = new Scanner(System.in);


        phoneBook.put("Shailesh", "9876543210");
        phoneBook.put("Nilesh", "9123456789");
        phoneBook.put("Damini", "9988776655");


        while (true) {
            System.out.println("\nPhoneBook Menu:");
            System.out.println("1. Add Contact");
            System.out.println("2. Search Contact");
            System.out.println("3. Delete Contact");
            System.out.println("4. Show All Contacts");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter phone number: ");
                    String number = sc.nextLine();

                    if (name != null && number != null) {
                        phoneBook.put(name, number);
                        System.out.println("Contact added.");
                    } else {
                        System.out.println("Null values not allowed.");
                    }
                    break;

                case 2:
                    System.out.print("Enter name to search: ");
                    String searchName = sc.nextLine();
                    if (phoneBook.containsKey(searchName)) {
                        System.out.println("Phone Number: " + phoneBook.get(searchName));
                    } else {
                        System.out.println(" Contact not found.");
                    }
                    break;

                case 3:
                    System.out.print("Enter name to delete: ");
                    String deleteName = sc.nextLine();
                    if (phoneBook.containsKey(deleteName)) {
                        phoneBook.remove(deleteName);
                        System.out.println("Contact deleted.");
                    } else {
                        System.out.println("Contact not found.");
                    }
                    break;

                case 4:
                    System.out.println("All Contacts:");
                    for (var entry : phoneBook.entrySet()) {
                        System.out.println("Name: " + entry.getKey() + ", Phone: " + entry.getValue());
                    }
                    break;

                case 5:
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println(" Invalid choice. Try again.");
            }
        }
    }
}
