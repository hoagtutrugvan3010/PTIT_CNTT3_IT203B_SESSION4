public class b1 {
    public boolean isValidUsername(String username) {
        if (username == null) {
            return false;
        }
        int length = username.length();
        boolean isRightLength = length >= 6 && length <= 20;
        boolean hasNoSpace = !username.contains(" ");

        return isRightLength && hasNoSpace;
    }
}