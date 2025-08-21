package Assingment9;

import java.util.HashMap;
import java.util.Hashtable;
import java.util.LinkedHashMap;
import java.util.TreeMap;

public class MapComparison {
    public static void main(String[] args) {

        String[][] data = {
                {"C", "Cat"},
                {"B", "Bat"},
                {"A", "Ant"}
        };


        HashMap<String, String> hashMap = new HashMap<>();


        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<>();


        TreeMap<String, String> treeMap = new TreeMap<>();


        Hashtable<String, String> hashtable = new Hashtable<>();


        for (String[] entry : data) {
            hashMap.put(entry[0], entry[1]);
            linkedHashMap.put(entry[0], entry[1]);
            treeMap.put(entry[0], entry[1]);
            hashtable.put(entry[0], entry[1]);
        }


        hashMap.put(null, "NullKey");
        hashMap.put("NullValue", null);
        linkedHashMap.put(null, "NullKey");
        linkedHashMap.put("NullValue", null);


        treeMap.put("NullValue", null);

        // hashtable.put(null, "NullKey");
        // hashtable.put("NullValue", null);


        System.out.println("\nHashMap: (Unordered, allows null key/value)");
        System.out.println(hashMap);

        System.out.println("\nLinkedHashMap: (Insertion order, allows null key/value)");
        System.out.println(linkedHashMap);

        System.out.println("\nTreeMap: (Sorted by key, null key , null value )");
        System.out.println(treeMap);

        System.out.println("\nHashtable: (Unordered, null key/value )");
        System.out.println(hashtable);
    }
}
