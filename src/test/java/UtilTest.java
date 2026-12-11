import org.example.Util;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class UtilTest {

    @Test
    @DisplayName("toTitleCase: muafak altoutou")
    void testToTitleCase_lowerCase() {
        String input = "muafak altoutou";
        String expResult = "Muafak Altoutou";
        String result = Util.toTitleCase(input);
        assertEquals(expResult, result);
    }

    @Test
    @DisplayName("toTitleCase: Muafak Altoutou")
    void testToTitleCase_alreadyTitleCase() {
        String input = "Muafak Altoutou";
        String expResult = "Muafak Altoutou";
        String result = Util.toTitleCase(input);
        assertEquals(expResult, result);
    }

    @Test
    @DisplayName("toTitleCase: MUAFAK ALTOUTOU")
    void testToTitleCase_upperCase() {
        String input = "MUAFAK ALTOUTOU";
        String expResult = "Muafak Altoutou";
        String result = Util.toTitleCase(input);
        assertEquals(expResult, result);
    }

    @Test
    @DisplayName("toTitleCase: a")
    void testToTitleCase_oneLetter() {
        String input = "a";
        String expResult = "A";
        String result = Util.toTitleCase(input);
        assertEquals(expResult, result);
    }

    @Test
    @DisplayName("toTitleCase: empty string")
    void testToTitleCase_emptyString() {
        String input = "";
        String expResult = "";
        String result = Util.toTitleCase(input);
        assertEquals(expResult, result);
    }

    @Test
    @DisplayName("toTitleCase: muafak  altoutou (two spaces)")
    void testToTitleCase_twoSpaces() {
        String input = "muafak  altoutou";
        String expResult = "Muafak  Altoutou";
        String result = Util.toTitleCase(input);
        assertEquals(expResult, result);
    }
}

