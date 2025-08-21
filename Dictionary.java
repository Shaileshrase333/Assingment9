package Assingment9;

import java.util.TreeMap;

public class Dictionary {
    public static void main(String[] args) {
        TreeMap<String, String> dictionary = new TreeMap<>();

        dictionary.put("apple", "a fruit");
        dictionary.put("banana", "yellow fruit");
        dictionary.put("cat", "a pet animal");
        dictionary.put("dog", "another pet animal");

        System.out.println("Dictionary (Alphabetical Order):");
        for (var entry : dictionary.entrySet()) {
            System.out.println(entry.getKey() + " - " + entry.getValue());
        }
    }
}
