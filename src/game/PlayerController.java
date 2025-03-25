package game;

/**
 * Stores player info and helps with player input.
 */
public class PlayerController {
    /**
     * The ID of the player assigned to this player controller.
     */
    private final long playerID;
    /**
     * The piece that is currently selected by this player controller.
     */
    private Piece selectedPiece;
    /**
     * An integer representing the game outcome for this player controller.
     */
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
