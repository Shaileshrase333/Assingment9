package Assingment9;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class VotingSystem {
    public static void main(String[] args) {
        HashMap<String, Integer> votes = new HashMap<>();
        Scanner sc = new Scanner(System.in);


        String[] allVotes = {"Shailesh", "Nilesh", "Radha", "Issue", "Abhimanyu", "shifan"};

        for (String name : allVotes) {
            votes.put(name, votes.getOrDefault(name, 0) + 1);
        }


        String winner = null;
        int maxVotes = 0;

        for (Map.Entry<String, Integer> entry : votes.entrySet()) {
            if (entry.getValue() > maxVotes) {
                maxVotes = entry.getValue();
                winner = entry.getKey();
            }
        }

        System.out.println("Vote Count: " + votes);
        System.out.println("Winner: " + winner + " with " + maxVotes + " votes");
    }
}
