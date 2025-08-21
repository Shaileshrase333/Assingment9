package Assingment9;

import java.util.HashMap;

public class CharFrequency {

    public static void main(String[] args) {
        String input = "JavaCollections";


        HashMap<Character, Integer> freqMap = new HashMap<>();


        for (char ch : input.toCharArray()) {
            if (freqMap.containsKey(ch)) {
                // agar already hai to value +1
                freqMap.put(ch, freqMap.get(ch) + 1);
            } else {

                freqMap.put(ch, 1);
            }
        }


        System.out.println("Character Frequency:");
        System.out.println(freqMap);
    }
}
