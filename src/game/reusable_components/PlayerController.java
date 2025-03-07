package game.reusable_components;

public class PlayerController {
    protected final long playerID;
    protected Piece selectedPiece;
    protected int gameOutcome;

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
