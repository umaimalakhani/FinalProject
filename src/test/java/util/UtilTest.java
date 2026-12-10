package util;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class UtilTest {

    @Test
    void testToTitleCase_lowercase() {
        String result = Util.toTitleCase("computer science");
        String expected = "Computer Science";

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testToTitleCase_uppercase() {
        String result = Util.toTitleCase("COMPUTER SCIENCE");
        String expected = "Computer Science";

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testToTitleCase_mixedCase() {
        String result = Util.toTitleCase("cOmPuTeR sCiEnCe");
        String expected = "Computer Science";

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testToTitleCase_singleWord() {
        String result = Util.toTitleCase("mathematics");
        String expected = "Mathematics";

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testToTitleCase_emptyString() {
        String result = Util.toTitleCase("");
        String expected = "";

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testToTitleCase_null() {
        String result = Util.toTitleCase(null);

        Assertions.assertNull(result);
    }
}
