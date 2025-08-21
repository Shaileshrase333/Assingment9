package Assingment9;

import java.util.LinkedHashMap;

public class ProductMap {
    public static void main(String[] args) {

        LinkedHashMap<Integer, String> products = new LinkedHashMap<>();


        products.put(103, "Keyboard");
        products.put(101, "Mouse");
        products.put(105, "Monitor");
        products.put(102, "Laptop");
        products.put(104, "Printer");


        products.put(101, "Wireless Mouse");


        System.out.println("Product ID -> Product Name:");
        for (var entry : products.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }    }
}
