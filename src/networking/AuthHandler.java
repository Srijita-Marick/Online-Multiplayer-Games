package networking;

import java.util.HashMap;
import java.util.Map;

public class AuthHandler {
    private static Map<String, String> users = new HashMap<>(); // Stores username-password pairs

    // Register a new user
    public static boolean registerUser(String username, String password) {
        if (users.containsKey(username)) {
            return false; // User already exists
        }
        users.put(username, password);
        return true;
    }

    // Authenticate user login
    public static boolean authenticateUser(String username, String password) {
        return users.containsKey(username) && users.get(username).equals(password);
    }
}
//commit