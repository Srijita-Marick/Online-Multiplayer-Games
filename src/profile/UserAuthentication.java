package profile;

import profile.EmailValidator;
import profile.PasswordManager;
import profile.Profile;
import networking.ProfileDatabaseManager;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Random;

public class UserAuthentication {

    private static final int MAX_LOGIN_ATTEMPTS = 5;
    private static final int TIMEOUT_MINUTES = 15;
    private static final HashMap<String, Integer> loginAttempts = new HashMap<>();
    private static final HashMap<String, LocalDateTime> timeoutTracker = new HashMap<>();
    private static final HashMap<String, String> verificationCodes = new HashMap<>();

    // User login and signup process
    public static boolean login(String username, String password) {
        // Check if account is timed out
        if (isAccountTimedOut(username)) {
            System.err.println("Account temporarily locked due to too many failed attempts. Please try again later.");
            return false;
        }

        Profile user = ProfileManager.get(username);
        if (user == null) {
            System.err.println("User does not exist");
            updateLoginAttempts(username);
            return false;
        }

        try {
            String databaseUserPass = user.getPassword();
            String databaseUserSalt = user.getSalt();
            boolean validPass = PasswordManager.verifyPassword(databaseUserPass, password, databaseUserSalt);

            if (validPass) {
                // Generate and send 2FA code
                String verificationCode = generateVerificationCode();
                verificationCodes.put(username, verificationCode);
                sendVerificationEmail(user.getEmail(), verificationCode);

                // Reset login attempts on successful password
                loginAttempts.remove(username);
                System.out.println("Please check your email for verification code");
                return true;
            } else {
                System.err.println("Username or Password is incorrect");
                updateLoginAttempts(username);
                return false;
            }
        } catch (Exception e) {
            updateLoginAttempts(username);
            return false;
        }
    }

    public static boolean verify2FA(String username, String code) {
        String storedCode = verificationCodes.get(username);
        if (storedCode != null && storedCode.equals(code)) {
            verificationCodes.remove(username);
            System.out.println("Welcome back " + username + "!");
            return true;
        }
        System.err.println("Invalid verification code");
        return false;
    }

    public static boolean signup(String email, String password, String user, String confirmPass) {
        if (!EmailValidator.validateEmail(email)) {
            System.err.println("Invalid email entered");
            return false;
        }

        if (!PasswordManager.checkPasswordStrength(password)) {
            System.err.println("Password strength weak: Must contain at least:");
            System.err.println("- 8+ characters");
            System.err.println("- Include 1 uppercase letter");
            System.err.println("- Include 1 lowercase letter");
            System.err.println("- Include 1 number (0-9)");
            System.err.println("- Include 1 special character (!@#$%^&*...)");
            return false;
        }

        if (ProfileManager.emailExists(email) || ProfileManager.usernameExists(user)) {
            System.err.println("Username or email already exists!");
            return false;
        }

        String salt = PasswordManager.createSalt();
        String hashedPassword = PasswordManager.hashPassword(password, salt);
        ProfileManager.register(user, email, hashedPassword, salt);

        // Send welcome email with verification
        String verificationCode = generateVerificationCode();
        sendVerificationEmail(email, verificationCode);

        System.out.println("User successfully signed up. Please verify your email.");
        return true;
    }

    public static boolean forgotPassword(String email) {
        Profile user = ProfileManager.getByEmail(email);
        if (user == null) {
            System.err.println("No account found with this email");
            return false;
        }

        String resetCode = generateVerificationCode();
        verificationCodes.put(user.getUsername(), resetCode);
        sendResetPasswordEmail(email, resetCode);
        System.out.println("Password reset code sent to your email");
        return true;
    }

    public static boolean resetPassword(String email, String resetCode, String newPassword) {
        Profile user = ProfileManager.getByEmail(email);
        if (user == null || !verificationCodes.containsKey(user.getUsername()) ||
                !verificationCodes.get(user.getUsername()).equals(resetCode)) {
            System.err.println("Invalid reset code or email");
            return false;
        }

        if (!PasswordManager.checkPasswordStrength(newPassword)) {
            System.err.println("New password doesn't meet security requirements");
            return false;
        }

        String newSalt = PasswordManager.createSalt();
        String newHashedPassword = PasswordManager.hashPassword(newPassword, newSalt);
        ProfileManager.updatePassword(user.getUsername(), newHashedPassword, newSalt);
        verificationCodes.remove(user.getUsername());
        System.out.println("Password successfully reset");
        return true;
    }

    private static void updateLoginAttempts(String username) {
        int attempts = loginAttempts.getOrDefault(username, 0) + 1;
        loginAttempts.put(username, attempts);

        if (attempts >= MAX_LOGIN_ATTEMPTS) {
            timeoutTracker.put(username, LocalDateTime.now().plusMinutes(TIMEOUT_MINUTES));
            loginAttempts.remove(username);
        }
    }

    private static boolean isAccountTimedOut(String username) {
        LocalDateTime timeout = timeoutTracker.get(username);
        if (timeout == null) return false;

        if (LocalDateTime.now().isBefore(timeout)) {
            return true;
        } else {
            timeoutTracker.remove(username);
            return false;
        }
    }

    private static String generateVerificationCode() {
        Random random = new Random();
        return String.format("%06d", random.nextInt(999999));
    }

    private static void sendVerificationEmail(String email, String code) {
        // Implement email sending logic here
        // This is a placeholder - you'd need an email service integration
        System.out.println("Email sent to " + email + " with code: " + code);
    }

    private static void sendResetPasswordEmail(String email, String code) {
        // Implement email sending logic here
        // This is a placeholder - you'd need an email service integration
        System.out.println("Password reset email sent to " + email + " with code: " + code);
    }
}