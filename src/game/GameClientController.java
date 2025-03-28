package game;

public abstract class GameClientController {
    private long playerID;
    private String MatchID;
    private Piece[][] board;

    public GameClientController(long playerID) {
        this.playerID = playerID;
    }

    public abstract void run();
}
