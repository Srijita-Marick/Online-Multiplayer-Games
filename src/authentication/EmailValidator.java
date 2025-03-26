package authentication;

import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class EmailValidator {
    /*
     * EmailValildator class validates that emails follow RFC5322 Standards using a Regex
     */
    // Simple REGEX used for email validation - catches most common cases
    private static final String EMAIL_REGEX =
        "^(?!.*\\.\\.)([a-zA-Z0-9_!#$%&’*+/=?`{|}~^-]+(?:\\.[a-zA-Z0-9_!#$%&’*+/=?`{|}~^-]+)*)"
        + "@([a-zA-Z0-9.-]+\\.[a-zA-Z]{2,6})$";
    
    /*
     * Arguments: 
     * String email - user entered email address
     * 
     * Returns:
     * boolean - true if email entered is a valid email, false otherwise
     */
    public static boolean validateEmail(String email) {
        Pattern pattern = Pattern.compile(EMAIL_REGEX);
        Matcher matcher = pattern.matcher(email);
        return matcher.matches();
    }
}