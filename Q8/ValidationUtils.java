public class ValidationUtils {
    // Basic phone validation: allow optional leading + and 7-15 digits
    public static boolean isValidPhone(String phone) {
        if (phone == null) return false;
        String p = phone.trim();
        return p.matches("\\+?[0-9]{7,15}");
    }
}
