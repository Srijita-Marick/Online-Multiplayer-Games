package authentication;

import authentication.EmailValidator;
import authentication.PasswordManager;
import profile.Profile;
import profile.ProfileManager;

public class UserAuthentication {
    // User login and signup process

    public static boolean login(String username, String password) {
        Profile user = ProfileManager.get(username);
        // Check to see user exists in database
        if (user == null) {
            System.err.println("User does not exist");
            return false;
        }

        try {
            // Verify entered password with password/salt in database
            String databaseUserPass = user.getPassword();
            String databaseUserSalt = user.getSalt();
            boolean validPass = PasswordManager.verifyPassword(databaseUserPass, password, databaseUserSalt);
            if (validPass) {
                System.out.println("Welcome back " + user.getUsername + "!");
                return true;
            }
            else {
                System.err.println("Username or Password is incorrect");
                return false;
            }
        } catch (NoSuchAlgorithmException | InvalidKeySpecException e) {
            return false;
        }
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

        // Check to see if email or username is already taken
        if (ProfileManager.emailExists(email) || ProfileManager.usernameExists(user)){
            System.err.println("Username or email already exists!");
            return false;
        }

        String salt = PasswordManager.createSalt();
        String hashedPassword = PasswordManager.hashPassword(password, salt);
        ProfileManager.register(user, email, hashedPassword, salt);
        System.out.println("User successfully signed up");
        return true;
    }
}
