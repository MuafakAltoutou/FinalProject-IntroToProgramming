package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Assignment {
    private String assignmentId;
    private String assignmentName;
    private double weight;
    private List<Integer> scores;

    private static int nextId = 1;

    /**
     * generates a random score for every student in the assignment
     */
    public void generateRandomScore() {
        Random rand = new Random();

        for (int i = 0; i < scores.size(); i++) {
            int num = rand.nextInt(0, 11);      // [0, 10]

            int score = switch (num) {
                case 0 -> rand.nextInt(0, 60);
                case 1, 2 -> rand.nextInt(60, 70);
                case 3, 4 -> rand.nextInt(70, 80);
                case 5, 6, 7, 8 -> rand.nextInt(80, 90);
                default -> rand.nextInt(90, 101);       // 9 and 10
            };

            scores.set(i, score);
        }
    }

}
