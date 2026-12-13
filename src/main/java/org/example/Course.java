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
     * drops a course for this student, and removes the student's scores from the course
     * @param course the course to drop
     * @return true if the course was dropped, false if it was not registered
     */
    public boolean dropCourse(Course course) {
        if (!registeredCourses.contains(course)) {
            return false;
        }

        registeredCourses.remove(course);

        int idx = course.getRegisteredStudents().indexOf(this);

        for (Assignment assignment : course.getAssignments()) {
            assignment.getScores().remove(idx);
        }

        course.getFinalScores().remove(idx);
        course.getRegisteredStudents().remove(idx);

        return true;
    }

    /**
     * converts a student to a simple string with the id, name and department name
     * @return the simplified string
     */
    public String toSimplifiedString() {
        return "Student{" +
                "studentId='" + studentId + '\'' +
                ", studentName='" + studentName + '\'' +
                ", departmentName='" + department.getDepartmentName() + '\'' +
                '}';
    }

    @Override
    public String toString() {
        String message = "Student{" +
                "studentId='" + studentId + '\'' +
                ", studentName='" + studentName + '\'' +
                ", gender=" + gender +
                ", address=" + address +
                ", department=" + department +
                ", registeredCourses=[";

        for (Course course : registeredCourses) {
            message += course.toSimplifiedString() + ", ";
        }

        message += "]}";

        return message;
    }
}
