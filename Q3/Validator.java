import java.util.regex.Pattern;

public class Validator {
    private static final Pattern EMAIL_REGEX = Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");
    private static final Pattern DIGITS_10 = Pattern.compile("^\\d{10}$");
    private static final Pattern ALPHANUM = Pattern.compile("^[A-Za-z0-9]+$");

    public static boolean isValidEmail(String email) {
        if (email == null) return false;
        return EMAIL_REGEX.matcher(email).matches();
    }

    public static boolean isValidPhone(String phone) {
        if (phone == null) return false;
        return DIGITS_10.matcher(phone).matches();
    }

    public static boolean isAlphanumeric(String s) {
        if (s == null) return false;
        return ALPHANUM.matcher(s).matches();
    }

    public static final String STUDENT_ID = "27710";
}
