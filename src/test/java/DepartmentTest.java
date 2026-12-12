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

    @Test
    @DisplayName("isDepartmentNameValid: R&D")
    void testIsDepartmentNameValid_symbol() {
        String input = "R&D";
        boolean expResult = false;
        boolean result = Department.isDepartmentNameValid(input);
        assertEquals(expResult, result);
    }

    @Test
    @DisplayName("isDepartmentNameValid: empty string")
    void testIsDepartmentNameValid_emptyString() {
        String input = "";
        boolean expResult = true;
        boolean result = Department.isDepartmentNameValid(input);
        assertEquals(expResult, result);
    }

    @Test
    @DisplayName("isDepartmentNameValid: Math101")
    void testIsDepartmentNameValid_digits() {
        String input = "Math101";
        boolean expResult = false;
        boolean result = Department.isDepartmentNameValid(input);
        assertEquals(expResult, result);
    }
}
