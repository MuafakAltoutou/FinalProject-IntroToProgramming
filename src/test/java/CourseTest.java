import org.example.Course;
import org.example.Department;
import org.example.Student;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CourseTest {

    @Test
    @DisplayName("calcStudentsAverage: two students")
    void testCalcStudentsAverage_twoStudents() {
        Department department = new Department("Computer Science");
        Course course = new Course("Programming", 3, department);
        Student student1 = new Student("Muafak Altoutou", Student.Gender.MALE, null, department);
        Student student2 = new Student("Henry Smith", Student.Gender.MALE, null, department);

        course.registerStudent(student1);
        course.registerStudent(student2);
        course.addAssignment("Exam01", 100);
        course.getAssignments().get(0).getScores().set(0, 70);
        course.getAssignments().get(0).getScores().set(1, 90);

        int[] result = course.calcStudentsAverage();
        assertEquals(2, result.length);
        assertEquals(70, result[0]);
        assertEquals(90, result[1]);
    }

    


}
