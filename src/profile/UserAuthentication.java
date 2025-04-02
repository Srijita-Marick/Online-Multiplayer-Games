package profile;
import profile.EmailValidator;
import profile.PasswordManager;
import profile.Profile;
import networking.ProfileDatabaseManager;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Random;

import javax.mail.*;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import java.util.Properties;

public class UserAuthentication {

    private static final int MAX_LOGIN_ATTEMPTS = 5;
    private static final int TIMEOUT_MINUTES = 15;
    private static final HashMap<String, Integer> loginAttempts = new HashMap<>();
    private static final HashMap<String, LocalDateTime> timeoutTracker = new HashMap<>();
    private static final HashMap<String, String> verificationCodes = new HashMap<>();

    // User login and signup process
    public static boolean login(String username, String password) {

        int userID = ProfileDatabaseManager.getPlayerIDFromUsername(username);

        // Check to see user exists in database
        if (ProfileDatabaseManager.playerExists(userID) == false) {
            System.err.println("User does not exist");
            updateLoginAttempts(username);
            return false;
        }

        // Check if account is timed out
        if (isAccountTimedOut(username)) {
            System.err.println("Account temporarily locked due to too many failed attempts. Please try again later.");
            return false;
        }
        try {
            // Verify entered password with password/salt in database
            String databaseUserPass = ProfileDatabaseManager.getPlayerPass(userID);
            String databaseUserSalt = ProfileDatabaseManager.getPlayerSalt(userID);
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
        // Check to see user email is a valid email address
        if (!EmailValidator.validateEmail(email)) {
            System.err.println("Invalid email entered");
            return false;
        }

        // Check to see user entered password follows security guidelines
        if (!PasswordManager.checkPasswordStrength(password)) {
            System.err.println("Password strength weak: Must contain at least:");
            System.err.println("- 8+ characters");
            System.err.println("- Include 1 uppercase letter");
            System.err.println("- Include 1 lowercase letter");
            System.err.println("- Include 1 number (0-9)");
            System.err.println("- Include 1 special character (!@#$%^&*...)");
            return false;
        }

        // Check to see if email or username is already taken in database
        String[] duplicateUsername = ProfileDatabaseManager.getAllUsernames();
        String[] duplicateEmail = ProfileDatabaseManager.getAllEmails();
        if ( contains(duplicateUsername, user) || contains(duplicateEmail, email)) {
            System.err.println("Username or email already exists!");
            return false;
        }

        String salt = PasswordManager.createSalt();
        String hashedPassword = PasswordManager.hashPassword(password, salt);

        // Creating a new profile 
        // Registration process
        int avatar = 0; // default avatar, change later?
        Profile newUser = new Profile(user, hashedPassword, salt, email, avatar);

        // Send welcome email with verification
        String verificationCode = generateVerificationCode();
        sendVerificationEmail(email, verificationCode);

        System.out.println("User successfully signed up. Please verify your email.");
        return true;
    }

    /*
     * Helper function to see if an array contains a target String
     */
    public static boolean contains(String[] list, String target) {
        for (String element : list) {
            if (element.equalsIgnoreCase(target)) return true;
        }
        return false;
    }

    public static boolean forgotPassword(String username) {
        int userID = ProfileDatabaseManager.getPlayerIDFromUsername(username);
        if (ProfileDatabaseManager.playerExists(userID) == false) {
            System.err.println("User does not exist");
            return false;
        }

        String resetCode = generateVerificationCode();
        verificationCodes.put(ProfileDatabaseManager.getPlayerUsername(userID), resetCode);
        sendResetPasswordEmail(ProfileDatabaseManager.getEmail(userID), resetCode);
        System.out.println("Password reset code sent to your email");
        return true;
    }

    public static boolean resetPassword(String username, String resetCode, String newPassword) {
        int userID = ProfileDatabaseManager.getPlayerIDFromUsername(username);
        if ((ProfileDatabaseManager.playerExists(userID) == false) || !verificationCodes.containsKey(ProfileDatabaseManager.getPlayerUsername(userID)) ||
                !verificationCodes.get(ProfileDatabaseManager.getPlayerUsername(userID)).equals(resetCode)) {
            System.err.println("Invalid reset code or email");
            return false;
        }

        if (!PasswordManager.checkPasswordStrength(newPassword)) {
            System.err.println("New password doesn't meet security requirements");
            return false;
        }

        String newSalt = PasswordManager.createSalt();
        String newHashedPassword = PasswordManager.hashPassword(newPassword, newSalt);
        ProfileDatabaseManager.setPlayerPass(ProfileDatabaseManager.getPlayerUsername(userID), newHashedPassword);
        ProfileDatabaseManager.setPlayerSalt(ProfileDatabaseManager.getPlayerUsername(userID), newSalt);
        verificationCodes.remove(ProfileDatabaseManager.getPlayerUsername(userID));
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


    // Email configuration (replace with our app credentials - could be set as environment variable instead of hardcode for professionalism :})
    private static final String SMTP_HOST = "smtp.gmail.com";
    private static final String SMTP_PORT = "587"; // TLS port
    private static final String SMTP_USER = "[email protected]"; // App Gmail address
    private static final String SMTP_PASSWORD = "app-password"; // App Password

    private static void sendVerificationEmail(String email, String code) {
        sendEmail(email, "Verification Code",
                "Please use the following code to verify your login: " + code);
    }

    private static void sendResetPasswordEmail(String email, String code) {
        sendEmail(email, "Password Reset Code",
                "Use this code to reset your password: " + code + "\nIf you didn’t request this, ignore this email.");
    }

    private static void sendEmail(String toEmail, String subject, String body) {
        Properties properties = new Properties();
        properties.put("mail.smtp.auth", "true");
        properties.put("mail.smtp.starttls.enable", "true");
        properties.put("mail.smtp.host", SMTP_HOST);
        properties.put("mail.smtp.port", SMTP_PORT);

        Session session = Session.getInstance(properties, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(SMTP_USER, SMTP_PASSWORD);
            }
        });

        try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(SMTP_USER));
            message.setRecipient(Message.RecipientType.TO, new InternetAddress(toEmail));
            message.setSubject(subject);
            message.setText(body);
            Transport.send(message);
            System.out.println("Email sent successfully to " + toEmail);
        } catch (MessagingException e) {
            System.err.println("Failed to send email: " + e.getMessage());
        }
    }
}