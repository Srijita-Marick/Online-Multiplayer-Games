package authentication;

import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.security.SecureRandom;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.SecretKeyFactorySpi;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import javax.management.RuntimeErrorException;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class PasswordManager {
    /*
    * Class PasswordManagement has methods to manage user passwords
    * Store hashed password + salt (need salt plaintext to verify passwords)
    */

    // PBKDF2 Password hashing algorithm used
    private static final int SALT_LENGTH = 32; // 32 bytes in length
    private static final int KEY_LENGTH = 512; // 512 bit key
    private static final int ITERATIONS = 70000; // 70 000 iterations of PBKDF2 algorithm

    // Regex used to check password strength
    // 8+ characters, at least 1 uppercase and lowercase, and at least 1 number or special char
    private static final String PASSWORD_REGEX = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>?/]).{8,32}$";

    /*
     * Arguments:
     * String password - user entered password in plaintext
     * String salt - randomly generated salt in plaintext
     * 
     * Returns:
     * String cipher - hashed user password using PBKDF2 algorithm after adding random salt
     */
    public static String hashPassword(String password, String salt) {
        try {
            byte[] saltBytes = Base64.getDecoder().decode(salt);
            PBEKeySpec spec = new PBEKeySpec(password.toCharArray(), saltBytes, ITERATIONS, KEY_LENGTH);
            SecretKeyFactory factory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
            byte[] hash = factory.generateSecret(spec).getEncoded();
            String cipher = Base64.getEncoder().encodeToString(hash);
            return cipher;
        } catch(NoSuchAlgorithmException n) {
            n.printStackTrace();
            throw new RuntimeErrorException(null);
        } catch(InvalidKeySpecException i) {
            i.printStackTrace();
            throw new RuntimeErrorException(null);
        }
    }

    /*
     * Returns: String salt - cryptographically secure randomly generated salt of preefined length
     * Unique for each user, stored in database with user information
     */
    public static String createSalt() {
        SecureRandom next = new SecureRandom();
        byte[] process = new byte[SALT_LENGTH];
        next.nextBytes(process);
        String salt = Base64.getEncoder().encodeToString(process);
        return salt;
    }

    /*
     * Arguments: 
     * String databasePass - password stored in database corresponding to username/email
     * String enteredPass - user entered password (attempt to login)
     * String databaseSalt - unique salt used in password hashing corresponding to username/email
     * 
     * Returns: 
     * Boolean (if user entered password matches the one in the database)
     */
    public static boolean verifyPassword(String databasePass, String enteredPass, String databaseSalt) {
        String newHashedPass = hashPassword(enteredPass, databaseSalt);
        return databasePass.equals(newHashedPass);
    }

    /*
     * Arguments:
     * String password - plaintext password compared with regex to ensure
     * it follows safety/security guidelines
     * 
     * Returns:
     * boolean - if password is strong enough, return true. False otherwise
     */
    public static boolean checkPasswordStrength(String password) {
        Pattern pattern = Pattern.compile(PASSWORD_REGEX);
        Matcher matcher = pattern.matcher(password);
        return matcher.matches();
    }

    /*
     * Arguments:
     * String user - username of user to be stored in database
     * String hashedPass - hashed password to be stored in database
     * String salt - accompanying salt used in password hashing to be stored in database
     */
    public static void storePassword(String user, String hashedPass, String salt) {
        // Connect to database to store user, hashed password and salt
    }

    public static String getPassword(String user) {
        // Returns password of user from the database
        return "";
    }
}