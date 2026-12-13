import org.example.Course;
import org.example.Department;
import org.example.Student;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CourseTest {

    @Test
    @DisplayName("isAssignmentWeightValid: weights 33.3, 33.3 and 33.4")
    void testIsAssignmentWeightValid_decimalWeights() {
        Course course = new Course("Programming", 3, new Department("Computer Science"));
        course.addAssignment("Assignment01", 33.3);
        course.addAssignment("Assignment02", 33.3);
        course.addAssignment("Exam01", 33.4);

        boolean expResult = true;
        boolean result = course.isAssignmentWeightValid();
        assertEquals(expResult, result);
    }

    @Test
    @DisplayName("calcStudentsAverage: weights 30 and 70, scores 100 and 50")
    void testCalcStudentsAverage_differentWeights() {
        Department department = new Department("Computer Science");
        Course course = new Course("Programming", 3, department);
        Student student = new Student("Yi Wang", Student.Gender.MALE, null, department);

        course.registerStudent(student);
        course.addAssignment("Assignment01", 30);
        course.addAssignment("Exam01", 70);
        course.getAssignments().get(0).getScores().set(0, 100);
        course.getAssignments().get(1).getScores().set(0, 50);

        int expResult = 65;
        int[] result = course.calcStudentsAverage();
        assertEquals(expResult, result[0]);
    }

    @Test
    @DisplayName("registerStudent: adds a null score for each assignment and the final score")
    void testRegisterStudent_addsNullScores() {
        Department department = new Department("Computer Science");
        Course course = new Course("Programming", 3, department);
        Student student = new Student("Muafak Altoutou", Student.Gender.MALE, null, department);

        course.addAssignment("Assignment01", 50);
        course.addAssignment("Exam01", 50);
        boolean result = course.registerStudent(student);

        assertTrue(result);
        assertEquals(1, course.getRegisteredStudents().size());
        assertEquals(1, course.getFinalScores().size());
        assertNull(course.getFinalScores().get(0));
        assertNull(course.getAssignments().get(0).getScores().get(0));
        assertNull(course.getAssignments().get(1).getScores().get(0));
    }

    
}
