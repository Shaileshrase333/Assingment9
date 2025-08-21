package Assingment9;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class MapCopyExample {

    public static TreeMap<String, String> copyAndSort(Map<String, String> sourceMap) {

        TreeMap<String, String> sortedMap = new TreeMap<>();
        sortedMap.putAll(sourceMap);  // Copy all entries
        return sortedMap;
    }

    public static void main(String[] args) {

        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("C", "Cat");
        hashMap.put("A", "Ant");
        hashMap.put("B", "Bat");


        TreeMap<String, String> treeMap = copyAndSort(hashMap);


        System.out.println("Original HashMap (Unordered):");
        System.out.println(hashMap);

        System.out.println("\nCopied TreeMap (Sorted by Key):");
        System.out.println(treeMap);
    }
}
