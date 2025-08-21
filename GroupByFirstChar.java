package Assingment9;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class GroupByFirstChar {
    public static void main(String[] args) {
        String[] input = {"apple", "banana", "apricot", "blueberry"};
        HashMap<Character, List<String>> grouped = new HashMap<>();

        for (String word : input) {
            char firstChar = word.charAt(0);


            grouped.putIfAbsent(firstChar, new ArrayList<>());


            grouped.get(firstChar).add(word);
        }


        System.out.println("Grouped by first character:");
        System.out.println(grouped);
    }
}
