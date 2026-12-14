package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@EqualsAndHashCode
public class Course {
    private String courseId;
    private String courseName;
    private double credits;
    private Department department;
    private List<Assignment> assignments;
    private List<Student> registeredStudents;
    private List<Integer> finalScores;

    static int nextId = 1;

    public Course(String courseName, double credits, Department department) {
        this.courseId = "C-" + department.getId() + "-" + String.format("%02d", nextId++);
        this.courseName = courseName;
        this.credits = credits;
        this.department = department;
        this.assignments = new ArrayList<>();
        this.registeredStudents = new ArrayList<>();
    }

    /**
     * checks if the sum of the weights of all assignments equals 100
     * @return true if the sum of the weights is 100, otherwise false
     */
    public boolean isAssignmentWeightValid() {
        double sum = 0;

        for (Assignment assignment : assignments) {
            sum += assignment.getWeight();
        }

        return Math.abs(sum - 100) < 0.00001;
    }

    /**
     * registers a student, and adds a null score for the student in every assignment and in the final scores
     * @param student the student to register
     * @return true after the student is registered
     */
    public boolean registerStudent(Student student) {
        Student.add(student);

        for (Assignment assignment : assignments) {
            assignment.getScores().add(null);
        }

        finalScores.add(null);

        return true;
    }

    /**
     * calculates the weighted average score of every student, a missing score counts as 0
     * @return an array with the weighted average of each student, in the order of registeredStudents
     */
    public int[] calcStudentsAverage() {
        int[] averages = new int[registeredStudents.size()];

        for (int i = 0; i < registeredStudents.size(); i++) {
            double sum = 0;

            for (Assignment assignment : assignments) {
                Integer score = assignment.getScores().get(i);

                if (score != null) {
                    sum += score * assignment.getWeight() / 100;
                }
            }

            averages[i] = (int) Math.round(sum);
        }

        return averages;
    }

    /**
     * adds a new assignment to the course, with a null score for every registered student
     * @param assignmentName the name of the assignment
     * @param weight the weight of the assignment
     * @return true after the assignment is added
     */
    public boolean addAssignment(String assignmentName, double weight) {
        Assignment assignment = new Assignment(assignmentName, weight);

        for (int i = 0; i < registeredStudents.size(); i++) {
            assignment.getScores().add(null);
        }

        assignments.add(assignment);

        return true;
    }

    /**
     * generates random scores for each assignment and student, and calculates the final score of each student
     */
    public void generateScores() {
        for (Assignment assignment : assignments) {
            assignment.generateRandomScore();
        }

        int[] averages = calcStudentsAverage();

        for (int i = 0; i < averages.length; i++) {
            finalScores.set(i, averages[i]);
        }
    }

    /**
     * displays the scores of the course, with the average of each assignment and the average of the final scores
     */
    public void displayScores() {
        System.out.printf("Course: %s(%s)\n", courseName, courseId);

        System.out.printf("%-20s", "");
        for (Assignment assignment : assignments) {
            System.out.printf("%15s", assignment.getAssignmentName());
        }
        System.out.printf("%15s\n", "Final");

        for (int i = 0; i < registeredStudents.size(); i++) {
            System.out.printf("%-20s", registeredStudents.get(i).getStudentName());

            for (Assignment assignment : assignments) {
                System.out.printf("%15s", scoreToString(assignment.getScores().get(i)));
            }

            System.out.printf("%15s\n", scoreToString(finalScores.get(i)));
        }

        System.out.printf("%-20s", "Average");
        for (Assignment assignment : assignments) {
            System.out.printf("%15.0f", assignment.calcAssignmentAvg());
        }
        System.out.printf("%15.0f\n", calcFinalAvg());
    }

    /**
     * calculates the average of the final scores, ignoring students without a final score
     * @return the average final score, or 0 if there are no final scores
     */
    private double calcFinalAvg() {
        double sum = 0;
        int count = 0;

        for (Integer score : finalScores) {
            if (score != null) {
                sum += score;
                count++;
            }
        }

        if (count == 0) {
            return 0;
        }

        return sum / count;
    }


    /**
     * converts a score to a string, a missing score is shown as a dash
     * @param score the score to convert
     * @return the score as a string, or "-" if the score is null
     */
    private static String scoreToString(Integer score) {
        if (score == null) {
            return "-";
        }

        return "" + score;
    }

    public String toSimplifiedString() {
        return "Course{" +
                "courseId='" + courseId + '\'' +
                ", courseName='" + courseName + '\'' +
                ", credits=" + credits +
                ", departmentName='" + department.getDepartmentName() + '\'' +
                '}';
    }

    @Override
    public String toString() {
        String message = "Course{" +
                "courseId='" + courseId + '\'' +
                ", courseName='" + courseName + '\'' +
                ", credits=" + credits +
                ", departmentName='" + department.getDepartmentName() + '\'' +
                ", assignments=[";

        for (Assignment assignment : assignments) {
            message += assignment + ", ";
        }

        message += "], registeredStudents=[";

        for (Student student : registeredStudents) {
            message += student.toSimplifiedString() + ", ";
        }

        message += "]}\nisAssignmentWeightValid=" + isAssignmentWeightValid();

        return message;
    }

}
