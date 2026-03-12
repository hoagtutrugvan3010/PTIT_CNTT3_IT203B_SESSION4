import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class b3 {

    private UserProcessor processor;

    @BeforeEach
    void setUp() {
        processor = new UserProcessor();
    }

    // --- Logic nghiệp vụ ---

    public boolean isValidUsername(String username) {
        if (username == null) return false;
        int length = username.length();
        return length >= 6 && length <= 20 && !username.contains(" ");
    }

    public boolean checkRegistrationAge(int age) {
        if (age < 0) throw new IllegalArgumentException();
        return age >= 18;
    }

    static class UserProcessor {
        public String processEmail(String email) {
            if (email == null || !email.contains("@") || email.endsWith("@")) {
                throw new IllegalArgumentException();
            }
            return email.toLowerCase();
        }
    }

    // --- Các bài kiểm thử ---

    @Test
    void TC01_UsernameValid() {
        String input = "user123";
        boolean result = isValidUsername(input);
        assertTrue(result);
    }

    @Test
    void TC02_UsernameTooShort() {
        String input = "abc";
        boolean result = isValidUsername(input);
        assertFalse(result);
    }

    @Test
    void TC03_UsernameHasSpace() {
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
        assertThrows(IllegalArgumentException.class, () -> checkRegistrationAge(age));
    }

    @Test
    void testValidEmailFormat() {
        String email = "user@gmail.com";
        String result = processor.processEmail(email);
        assertEquals("user@gmail.com", result);
    }

    @Test
    void testEmailMissingAtSign() {
        String email = "usergmail.com";
        assertThrows(IllegalArgumentException.class, () -> processor.processEmail(email));
    }

    @Test
    void testEmailMissingDomain() {
        String email = "user@";
        assertThrows(IllegalArgumentException.class, () -> processor.processEmail(email));
    }

    @Test
    void testEmailNormalization() {
        String email = "Example@Gmail.com";
        String result = processor.processEmail(email);
        assertEquals("example@gmail.com", result);
    }
}