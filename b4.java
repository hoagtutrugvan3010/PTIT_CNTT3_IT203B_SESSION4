import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class b4 {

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

    public String evaluatePasswordStrength(String password) {
        if (password == null || password.length() < 8) return "Yếu";

        boolean hasUpper = password.matches(".*[A-Z].*");
        boolean hasLower = password.matches(".*[a-z].*");
        boolean hasDigit = password.matches(".*[0-9].*");
        boolean symbols = password.matches(".*[!@#$%^&*(),.?\":{}|<>].*");

        if (hasUpper && hasLower && hasDigit && symbols) return "Mạnh";

        int criteriaMet = 0;
        if (hasUpper) criteriaMet++;
        if (hasLower) criteriaMet++;
        if (hasDigit) criteriaMet++;
        if (symbols) criteriaMet++;

        return criteriaMet >= 3 ? "Trung bình" : "Yếu";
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
    void testPasswordStrength() {
        assertAll("Kiểm tra các cấp độ mật khẩu",
                () -> assertEquals("Mạnh", evaluatePasswordStrength("Abc123!@")), // TC01
                () -> assertEquals("Trung bình", evaluatePasswordStrength("abc123!@")), // TC02
                () -> assertEquals("Trung bình", evaluatePasswordStrength("ABC123!@")), // TC03
                () -> assertEquals("Trung bình", evaluatePasswordStrength("Abcdef!@")), // TC04
                () -> assertEquals("Trung bình", evaluatePasswordStrength("Abc12345")), // TC05
                () -> assertEquals("Yếu", evaluatePasswordStrength("Ab1!")), // TC06
                () -> assertEquals("Yếu", evaluatePasswordStrength("password")), // TC07
                () -> assertEquals("Yếu", evaluatePasswordStrength("ABC12345")) // TC08
        );
    }

    @Test
    void testUsernameLogic() {
        assertAll("Kiểm tra username",
                () -> assertTrue(isValidUsername("user123")),
                () -> assertFalse(isValidUsername("abc")),
                () -> assertFalse(isValidUsername("user name"))
        );
    }

    @Test
    void testAgeLogic() {
        assertAll("Kiểm tra độ tuổi",
                () -> assertEquals(true, checkRegistrationAge(18)),
                () -> assertEquals(false, checkRegistrationAge(17)),
                () -> assertThrows(IllegalArgumentException.class, () -> checkRegistrationAge(-1))
        );
    }

    @Test
    void testEmailLogic() {
        assertAll("Kiểm tra email",
                () -> assertEquals("user@gmail.com", processor.processEmail("user@gmail.com")),
                () -> assertEquals("example@gmail.com", processor.processEmail("Example@Gmail.com")),
                () -> assertThrows(IllegalArgumentException.class, () -> processor.processEmail("usergmail.com")),
                () -> assertThrows(IllegalArgumentException.class, () -> processor.processEmail("user@"))
        );
    }
}