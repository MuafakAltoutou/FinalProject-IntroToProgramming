import org.example.Address;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class AddressTest {

    @Test
    @DisplayName("isPostalCodeValid: A1B2C3")
    void testIsPostalCodeValid_upperCase() {
        String input = "A1B2C3";
        boolean expResult = true;
        boolean result = Address.isPostalCodeValid(input);
        assertEquals(expResult, result);
    }

    @Test
    @DisplayName("isPostalCodeValid: a1b2c3")
    void testIsPostalCodeValid_lowerCase() {
        String input = "a1b2c3";
        boolean expResult = true;
        boolean result = Address.isPostalCodeValid(input);
        assertEquals(expResult, result);
    }

    @Test
    @DisplayName("isPostalCodeValid: 123456")
    void testIsPostalCodeValid_onlyDigits() {
        String input = "123456";
        boolean expResult = false;
        boolean result = Address.isPostalCodeValid(input);
        assertEquals(expResult, result);
    }

    @Test
    @DisplayName("isPostalCodeValid: ABCDEF")
    void testIsPostalCodeValid_onlyLetters() {
        String input = "ABCDEF";
        boolean expResult = false;
        boolean result = Address.isPostalCodeValid(input);
        assertEquals(expResult, result);
    }

    @Test
    @DisplayName("isPostalCodeValid: A1B2C-")
    void testIsPostalCodeValid_symbol() {
        String input = "A1B2C-";
        boolean expResult = false;
        boolean result = Address.isPostalCodeValid(input);
        assertEquals(expResult, result);
    }

    @Test
    @DisplayName("isPostalCodeValid: empty string")
    void testIsPostalCodeValid_emptyString() {
        String input = "";
        boolean expResult = false;
        boolean result = Address.isPostalCodeValid(input);
        assertEquals(expResult, result);
    }
}
