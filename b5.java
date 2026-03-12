import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class b5 {

    enum Role { ADMIN, MODERATOR, USER }
    enum Action { DELETE_USER, LOCK_USER, VIEW_PROFILE }

    static class User {
        Role role;
        User(Role role) { this.role = role; }
    }

    private UserProcessor processor;
    private User testUser;

    @BeforeEach
    void setUp() {
        processor = new UserProcessor();
    }

    @AfterEach
    void tearDown() {
        testUser = null;
    }

    public boolean canPerformAction(User user, Action action) {
        if (user == null || user.role == null) return false;

        switch (user.role) {
            case ADMIN:
                return true;
            case MODERATOR:
                return action == Action.LOCK_USER || action == Action.VIEW_PROFILE;
            case USER:
                return action == Action.VIEW_PROFILE;
            default:
                return false;
        }
    }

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
        int criteriaMet = (hasUpper ? 1 : 0) + (hasLower ? 1 : 0) + (hasDigit ? 1 : 0) + (symbols ? 1 : 0);
        return criteriaMet >= 3 ? "Trung bình" : "Yếu";
    }

    static class UserProcessor {
        public String processEmail(String email) {
            if (email == null || !email.contains("@") || email.endsWith("@")) throw new IllegalArgumentException();
            return email.toLowerCase();
        }
    }

    @Test
    void testAdminPermissions() {
        testUser = new User(Role.ADMIN);
        assertAll("ADMIN có toàn quyền",
                () -> assertTrue(canPerformAction(testUser, Action.DELETE_USER)),
                () -> assertTrue(canPerformAction(testUser, Action.LOCK_USER)),
                () -> assertTrue(canPerformAction(testUser, Action.VIEW_PROFILE))
        );
    }

    @Test
    void testModeratorPermissions() {
        testUser = new User(Role.MODERATOR);
        assertAll("MODERATOR giới hạn quyền",
                () -> assertFalse(canPerformAction(testUser, Action.DELETE_USER)),
                () -> assertTrue(canPerformAction(testUser, Action.LOCK_USER)),
                () -> assertTrue(canPerformAction(testUser, Action.VIEW_PROFILE))
        );
    }

    @Test
    void testUserPermissions() {
        testUser = new User(Role.USER);
        assertAll("USER chỉ được xem",
                () -> assertFalse(canPerformAction(testUser, Action.DELETE_USER)),
                () -> assertFalse(canPerformAction(testUser, Action.LOCK_USER)),
                () -> assertTrue(canPerformAction(testUser, Action.VIEW_PROFILE))
        );
    }

    @Test
    void testPasswordLogic() {
        assertAll("Kiểm tra mật khẩu",
                () -> assertEquals("Mạnh", evaluatePasswordStrength("Abc123!@")),
                () -> assertEquals("Yếu", evaluatePasswordStrength("Ab1!"))
        );
    }

    @Test
    void testEmailLogic() {
        assertThrows(IllegalArgumentException.class, () -> processor.processEmail("user@"));
    }
}