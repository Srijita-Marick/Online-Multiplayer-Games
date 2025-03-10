package game;

public class PlayerController {
    private final long playerID;
    private Piece selectedPiece;
    private int gameOutcome;

    public PlayerController(long playerID) {
        this.playerID = playerID;
    }

    public long getPlayerID() {
        return playerID;
    }

    public Piece getSelectedPiece() {
        return selectedPiece;
    }

    public void setSelectedPiece(Piece selectedPiece) {
        this.selectedPiece = selectedPiece;
    }

    public int getGameOutcome() {
        return gameOutcome;
    }

    public void setGameOutcome(int gameOutcome) {
        this.gameOutcome = gameOutcome;
    }
}
