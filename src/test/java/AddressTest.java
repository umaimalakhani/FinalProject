import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AddressTest {

    @Test
    void testIsPostalCodeValid_valid() {
        boolean result = Address.isPostalCodeValid("A1B2C3");
        boolean expected = true;

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsPostalCodeValid_invalidLength() {
        boolean result = Address.isPostalCodeValid("A1B2C");
        boolean expected = false;

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsPostalCodeValid_null() {
        boolean result = Address.isPostalCodeValid(null);
        boolean expected = false;

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsPostalCodeValid_onlyLetters() {
        boolean result = Address.isPostalCodeValid("ABCDEF");
        boolean expected = false;

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsPostalCodeValid_onlyNumbers() {
        boolean result = Address.isPostalCodeValid("123456");
        boolean expected = false;

        Assertions.assertEquals(expected, result);
    }
}