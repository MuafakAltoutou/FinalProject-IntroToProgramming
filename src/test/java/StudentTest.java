import org.example.Course;
import org.example.Department;
import org.example.Student;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class StudentTest {

    @Test
    @DisplayName("registerCourse: the same course twice")
    void testRegisterCourse_sameCourseTwice() {
        Department department = new Department("Computer Science");
        Course course = new Course("Programming", 3, department);
        Student student = new Student("Muafak Altoutou", Student.Gender.MALE, null, department);

        student.registerCourse(course);

        boolean expResult = false;
        boolean result = student.registerCourse(course);

        assertEquals(expResult, result);
        assertEquals(1, student.getRegisteredCourses().size());
        assertEquals(1, course.getRegisteredStudents().size());
    }

    @Test
    @DisplayName("registerCourse: adds a null score for each assignment")
    void testRegisterCourse_nullScores() {
        Department department = new Department("Computer Science");
        Course course = new Course("Programming", 3, department);
        Student student = new Student("Muafak Altoutou", Student.Gender.MALE, null, department);

        course.addAssignment("Assignment01", 50);
        course.addAssignment("Exam01", 50);
        student.registerCourse(course);

        assertEquals(1, course.getAssignments().get(0).getScores().size());
        assertEquals(1, course.getAssignments().get(1).getScores().size());
        assertNull(course.getAssignments().get(0).getScores().get(0));
        assertNull(course.getAssignments().get(1).getScores().get(0));
        assertNull(course.getFinalScores().get(0));
    }

    @Test
    @DisplayName("dropCourse: a course that is not registered")
    void testDropCourse_notRegistered() {
        Department department = new Department("Computer Science");
        Course course = new Course("Programming", 3, department);
        Student student = new Student("Muafak Altoutou", Student.Gender.MALE, null, department);

        boolean expResult = false;
        boolean result = student.dropCourse(course);

        assertEquals(expResult, result);
        assertEquals(0, student.getRegisteredCourses().size());
    }


}
