import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class b2 {

    public boolean isValidUsername(String username) {
        if (username == null) {
            return false;
        }
        int length = username.length();
        boolean isRightLength = length >= 6 && length <= 20;
        boolean hasNoSpace = !username.contains(" ");

        return isRightLength && hasNoSpace;
    }

    public boolean checkRegistrationAge(int age) {
        if (age < 0) {
            throw new IllegalArgumentException();
        }
        return age >= 18;
    }

    @Test
    void TC01() {
        String input = "user123";
        boolean result = isValidUsername(input);
        assertTrue(result);
    }

    @Test
    void TC02() {
        String input = "abc";
        boolean result = isValidUsername(input);
        assertFalse(result);
    }

    @Test
    void TC03() {
        String input = "user name";
        boolean result = isValidUsername(input);
        assertFalse(result);
    }

    @Test
    void testAgeEighteen() {
        int age = 18;
        boolean result = checkRegistrationAge(age);
        assertEquals(true, result);
    }

    @Test
    void testAgeSeventeen() {
        int age = 17;
        boolean result = checkRegistrationAge(age);
        assertEquals(false, result);
    }

    @Test
    void testNegativeAge() {
        int age = -1;
        assertThrows(IllegalArgumentException.class, () -> {
            checkRegistrationAge(age);
        });
    }
}