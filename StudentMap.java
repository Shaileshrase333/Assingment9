package Assingment9;

import java.util.HashMap;

public class StudentMap {
    public static void main(String[] args) {
        HashMap<Integer, String> students = new HashMap<>();


        students.put(1, "Shailesh");
        students.put(2, "Ravi");
        students.put(3, "Pooja");
        students.put(4, "Aman");
        students.put(5, "Neha");


        for (var entry : students.entrySet()) {
            System.out.println("Roll No: " + entry.getKey() + " -> Name: " + entry.getValue());
        }
    }
}
