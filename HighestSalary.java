package Assingment9;

import java.util.HashMap;
import java.util.Map;

public class HighestSalary {
    public static void main(String[] args) {
        HashMap<String, Integer> salaries = new HashMap<>();
        salaries.put("Shailesg", 50000);
        salaries.put("Nilesh", 70000);
        salaries.put("Pawan", 70000);
        salaries.put("Shifan", 45000);

        int maxSalary = Integer.MIN_VALUE;


        for (int salary : salaries.values()) {
            if (salary > maxSalary) {
                maxSalary = salary;
            }
        }


        System.out.println("Employee(s) with highest salary:");
        for (Map.Entry<String, Integer> entry : salaries.entrySet()) {
            if (entry.getValue() == maxSalary) {
                System.out.println(entry.getKey() + " -> " + entry.getValue());
            }
        }
    }
}