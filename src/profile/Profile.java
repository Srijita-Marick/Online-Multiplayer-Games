package profile;

import networking.DatabaseManager;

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
    Profile(int userid, String username, String password, String email){
        //assign a user id by checking database
        //int userID = DatabaseManager.getNextUserID();
        //should be set; talk to network
        int userID = userid;
        this.username = username;
        this.password = password;
        this.email = email;
        this.avatar = avatar;
        // magically determine next available userid...
        DatabaseManager.setPlayerUsername(userID, username);
        DatabaseManager.setPlayerPass(userID, password);
        DatabaseManager.setEmail(userID, email);
    }

    public int getID(){
        return userid;
    }
    public void setID(int userid) {
        this.userid = userid;
        ProfileManager.updateProfile(this);
    }


    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
        ProfileManager.updateProfile(this);
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
        ProfileManager.updateProfile(this);
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
        ProfileManager.updateProfile(this);
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
        ProfileManager.updateProfile(this);

    }

    public int[] getFriendIDs() {
        return friendIDs;
    }

    public void setFriendIDs(int[] friendIDs) {
        this.friendIDs = friendIDs;
        ProfileManager.updateProfile(this);

    }

    public int getElo() {
        return elo;
    }

    public void setElo(int elo) {
        this.elo = elo;
        ProfileManager.updateProfile(this);

    }

    public int getGameWins() {
        return gameWins;
    }

    public void setGameWins(int gameWins) {
        this.gameWins = gameWins;
        ProfileManager.updateProfile(this);

    }

    public String getPrivacyLevel() {
        return privacyLevel;
    }

    public void setPrivacyLevel(String privacyLevel) {
        this.privacyLevel = privacyLevel;
        ProfileManager.updateProfile(this);

    }

    public int getGamesPlayed() {
        return gamesPlayed;
    }

    public void setGamesPlayed(int gamesPlayed) {
        this.gamesPlayed = gamesPlayed;
        ProfileManager.updateProfile(this);

    }

    public int getTimePlayed() {
        return timePlayed;
    }

    public void setTimePlayed(int timePlayed) {
        this.timePlayed = timePlayed;
        ProfileManager.updateProfile(this);
    }
}
