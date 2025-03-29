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
     * An ID to help determine what pieces this player may interact with. I.e., this ID determines the player's "team".
     * <p>
     *     In most cases, this should probably just be set to 1 or 2 depending on the game.
     * </p>
     * <p>
     *     Examples:
     * </p>
     * <p>
     *     A player may only move a piece if their ownerID matches the piece's ownerID.
     * </p>
     * <p>
     *     ownerID may be used to determine what piece should be placed when a player wants to place a piece.
     * </p>
     */
    private final long ownerID;
    /**
     * The piece that is currently selected by this player controller.
     */
    private Piece selectedPiece;
    /**
     * An integer representing the game outcome for this player controller.
     */
    private int gameOutcome;

    public PlayerController(long playerID, long ownerID) {
        this.playerID = playerID;
        this.ownerID = ownerID;
    }

    public long getPlayerID() {
        return playerID;
    }

    public long getOwnerID() {
        return ownerID;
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
