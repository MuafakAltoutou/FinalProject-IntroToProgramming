package org.example;

import java.util.ArrayList;
import java.util.List;


public class Course {
    private String courseId;
    private String courseName;
    private double credits;
    private Department department;
    private List<Assignment> assignments;

    static int nextId = 1;

    /**
     * checks if the sum of the weights of all assignments equals 100
     * @return true if the sum of the weights is 100, otherwise false
     */
    boolean isAssignmentWeightValid() {
        double sum = 0;

        for (Assignment assignment : assignments) {
            sum += assignment.getWeight();
        }

        return Math.abs(sum - 100) < 0.00001;
    }
}
