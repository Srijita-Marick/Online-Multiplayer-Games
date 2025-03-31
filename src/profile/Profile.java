package profile;

import networking.ProfileDatabaseManager;

public class Profile {
    private int userid;
    private String username;
    private String password;
    private String email;
    private String bio;
    private int avatar;
    private int[] friendIDs;
    private int elo;
    private int gameWins;
    private String privacyLevel;
    private int gamesPlayed;
    private int timePlayed;
    
    /**
     * This is the default constructor for users with all the standard information pre-determined
     */
    Profile(int userid, String username, String email, String bio, int avatar){
        this.userid = userid;
        this.username = username;
        this.email = email;
        this.bio = bio;
        this.avatar = avatar;
    }

    /**
     * Constructor for new users. This is for authentication. Checks the database and assigns a unique userid.
     * Likely, the bio and avatar will be null since they might not have selected those yet.
     */
    Profile(String username, String password, String email, int avatar){
        //assign a user id by checking database
        //int userID = DatabaseManager.getNextUserID();
        //should be set; talk to network
        int userID = 1; //placeholder
        this.username = username;
        this.password = password;
        this.email = email;
        this.avatar = avatar;
        // magically determine next available userid...
        ProfileDatabaseManager.setPlayerUsername(userID, username);
        ProfileDatabaseManager.setPlayerPass(userID, password);
        ProfileDatabaseManager.setEmail(userID, email);
        ProfileDatabaseManager.setAvatar(userID, avatar);
    }
}
