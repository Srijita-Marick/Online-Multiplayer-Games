package profile;

import networking.ProfileDatabaseManager;

public class Profile {
    private int userid;
    private String username;
    private String password;
    private int salt;
    private String email;
    private String bio;
    private int avatar;
    private int[] friendIDs;
    private int elo;
    private int gameWins;
    private int gamesPlayed;
    private int timePlayed;


    /**
     * Constructor for new users. This is for authentication. Checks the database and assigns a unique userid.
     * Likely, the bio and avatar will be null since they might not have selected those yet.
     */
    Profile(String username, String password, String email, int avatar){
        int userID = ProfileDatabaseManager.getNextID();
        ProfileDatabaseManager.setNextID(userID+1);
        this.username = username;
        this.password = password;
        this.email = email;
        this.avatar = avatar;

        ProfileDatabaseManager.createNewProfile(userID);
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

    public int getSalt() {
        return salt;
    }

    public void setSalt(int salt) {
        this.salt = salt;
    }
}
