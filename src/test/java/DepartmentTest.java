import org.example.Department;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DepartmentTest {

    @Test
    @DisplayName("isDepartmentNameValid: Math")
    void testIsDepartmentNameValid_onlyLetters() {
        String input = "Math";
        boolean expResult = true;
        boolean result = Department.isDepartmentNameValid(input);
        assertEquals(expResult, result);
    }

    
}
