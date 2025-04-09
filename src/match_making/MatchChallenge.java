package match_making;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;

public class MatchChallenge {
    private int challengerID;
    private int challengedID;
    private Game game;
    private LocalDateTime date;

    public int getChallengerID() {
        return challengerID;
    }

    public int getChallengedID() {
        return challengedID;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public Game getGame() {
        return game;
    }

    public MatchChallenge(int challengerID, int challengedID) {
        this.challengerID = challengerID;
        this.challengedID = challengedID;
        this.date = LocalDateTime.now();
    }

    @Override
    public boolean equals(Object obj) {
        return (obj instanceof MatchChallenge m &&
                m.getChallengerID() == getChallengerID() &&
                m.getChallengedID() == getChallengedID() &&
                m.getDate() == getDate() &&
                m.getGame() == getGame()) ||
                super.equals(obj);
    }
}
