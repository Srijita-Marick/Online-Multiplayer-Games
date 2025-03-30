package profile;

public class ProfileManager {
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
    ProfileManager(int userid, String username, String email, String bio, int avatar){
        this.userid = userid;
        this.username = username;
        this.email = email;
        this.bio = bio;
        this.avatar = avatar;
    }

    /**
     * Constructor for new users. Checks the database and assigns a unique userid.
     * Likely, the bio and avatar will be null since they might not have selected those yet.
     */
    ProfileManager(String username, String email, String bio, int avatar){
        this.username = username;
        this.email = email;
        this.bio = bio;
        this.avatar = avatar;

        // magically determine next available userid...
    }
}
