package match_making;

public class MatchNotFoundException extends RuntimeException {
    public int matchID;
    public MatchNotFoundException(String message, int matchID) {
        super(message);
        this.matchID = matchID;
    }
}
