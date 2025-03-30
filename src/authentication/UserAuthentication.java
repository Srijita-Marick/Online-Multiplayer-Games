package authentication;

import authentication.EmailValidator;
import authentication.PasswordManager;
import profile.Profile;
import profile.ProfileManager;

public class UserAuthentication {
    // User login and signup process

    public static boolean login(String username, String password) {
        //User user = Database.get(username)
        return false;
    }

    public static boolean signup(String email, String password, String user, String confirmPass) {
        // Check to see user email is a valid email address
        if (!EmailValidator.validateEmail(email)) {
            System.err.println("Invalid email entered");
            return false;
        }

        // Check to see user entered password follows security guidelines
        if (!PasswordManager.checkPassword(password)) {
            System.err.println("Password strength weak: Must follow guidelines"); // Expand on this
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
