package match_making;

import java.util.Date;

public class MatchChallenge {
    private int challengerID;
    private int challengedID;
    private Game game;
    private Date date;

    public int getChallengerID() {
        return challengerID;
    }

    public int getChallengedID() {
        return challengedID;
    }

    public Date getDate() {
        return date;
    }

    public Game getGame() {
        return game;
    }

    public MatchChallenge(int challengerID, int challengedID) {
        this.challengerID = challengerID;
        this.challengedID = challengedID;
        this.date = getDate();
    }
}
