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
    private int gamesPlayed;
    private int timePlayed;
    
    /**
     * This is the default constructor for users with all the standard information pre-determined
     */
    Profile(int userid, String username, String email, String bio){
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

    public int getID() {
        return userid;
    }

    public void setID(int userid) {
        this.userid = userid;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

    public int[] getFriendIDs() {
        return friendIDs;
    }

    public void setFriendIDs(int[] friendIDs) {
        this.friendIDs = friendIDs;
    }

    public int getElo() {
        return elo;
    }

    public void setElo(int elo) {
        this.elo = elo;
    }

    public int getGameWins() {
        return gameWins;
    }

    public void setGameWins(int gameWins) {
        this.gameWins = gameWins;
    }

    public int getGamesPlayed() {
        return gamesPlayed;
    }

    public void setGamesPlayed(int gamesPlayed) {
        this.gamesPlayed = gamesPlayed;
    }

    public int getTimePlayed() {
        return timePlayed;
    }

    public void setTimePlayed(int timePlayed) {
        this.timePlayed = timePlayed;
    }
}
