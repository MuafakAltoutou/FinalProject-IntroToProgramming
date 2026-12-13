import org.example.Course;
import org.example.Department;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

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

    


}
