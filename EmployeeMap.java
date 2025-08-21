package Assingment9;

import java.util.TreeMap;

public class EmployeeMap {
    public static void main(String[] args) {

        TreeMap<Integer, String> employeeMap = new TreeMap<>();


        employeeMap.put(105, "Shailesh");
        employeeMap.put(102, "Ram");
        employeeMap.put(108, "Hanuman");
        employeeMap.put(101, "Nilesh");
        employeeMap.put(103, "Damini");


        System.out.println("Employee ID -> Name (Sorted by ID):");
        for (var entry : employeeMap.entrySet()) {
            System.out.println("ID: " + entry.getKey() + ", Name: " + entry.getValue());
        }

        int lowestId = employeeMap.firstKey();
        int highestId = employeeMap.lastKey();

        System.out.println("\nEmployee with Lowest ID:");
        System.out.println("ID: " + lowestId + ", Name: " + employeeMap.get(lowestId));

        System.out.println("\nEmployee with Highest ID:");
        System.out.println("ID: " + highestId + ", Name: " + employeeMap.get(highestId));
    }
}
