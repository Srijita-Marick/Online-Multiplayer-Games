package game;

/**
 * Stores player info and helps with player input.
 *
 * @param playerID The ID of the player assigned to this player controller.
 * @param ownerID  An ID to help determine what pieces this player may interact with. I.e., this ID determines the player's "team".
 *                 <p>
 *                 In most cases, this should probably just be set to 1 or 2 depending on the game.
 *                 </p>
 *                 <p>
 *                 Examples:
 *                 </p>
 *                 <p>
 *                 A player may only move a piece if their ownerID matches the piece's ownerID.
 *                 </p>
 *                 <p>
 *                 ownerID may be used to determine what piece should be placed when a player wants to place a piece.
 *                 </p>
 */
public record PlayerController(int playerID, int ownerID, boolean wantsToDraw) {
    public PlayerController(int playerID, int ownerID){
        this(playerID,ownerID,false);
    }
}
