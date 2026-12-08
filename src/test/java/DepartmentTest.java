import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class DepartmentTest {

    @Test
    void testIsDepartmentNameValid_withSpace() {
        boolean result = Department.isDepartmentNameValid("Computer Science");
        boolean expected = true;

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsDepartmentNameValid_singleWord() {
        boolean result = Department.isDepartmentNameValid("Mathematics");
        boolean expected = true;

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsDepartmentNameValid_lowerCase() {
        boolean result = Department.isDepartmentNameValid("computer science");
        boolean expected = true;

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsDepartmentNameValid_containsDigits() {
        boolean result = Department.isDepartmentNameValid("computer123");
        boolean expected = false;

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsDepartmentNameValid_null() {
        boolean result = Department.isDepartmentNameValid(null);
        boolean expected = false;

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsDepartmentNameValid_onlySpaces() {
        boolean result = Department.isDepartmentNameValid("   ");
        boolean expected = false;

        Assertions.assertEquals(expected, result);
    }
}
