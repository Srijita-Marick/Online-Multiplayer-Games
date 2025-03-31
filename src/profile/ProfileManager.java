package profile;

import networking.ProfileDatabaseManager;

import java.util.ArrayList;
import java.util.Dictionary;
import java.util.HashMap;
import java.util.Hashtable;

public class ProfileManager {
    private static final HashMap<Integer, Profile> profiles = new HashMap<>();
    private static final ArrayList<String> emails = new ArrayList<String>();
    private static final ArrayList<String> usernames = new ArrayList<String>();

    public static void register(String username, String email, String password, String salt){
        int userID = 1; // DatabaseManager.getNextUserID();
        Profile profile = new Profile(userID, username, password, email);
        profiles.put(userID, profile);
        emails.add(email);
        usernames.add(username);
    }

    public static void updateProfile(Profile profile){
        profiles.put(profile.getID(), profile);
    }

    public static boolean emailExists(String email){
        return emails.contains(email);
    }
    public static boolean usernameExists(String username){
        return usernames.contains(username);
    }

}
