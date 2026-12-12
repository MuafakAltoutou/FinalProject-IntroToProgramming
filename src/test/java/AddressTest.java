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

    
}
