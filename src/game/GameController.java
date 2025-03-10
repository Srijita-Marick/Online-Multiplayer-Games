package game;

public abstract class GameController {
    private final GameModel model;
    private final PlayerControllerList players;
    protected boolean playing;
    protected int turnsPlayed;
    protected long timePlayed;

    public GameController(GameModel model, int maxPlayers) {
        this.model = model;
        this.players = new PlayerControllerList(maxPlayers);
    }

    public void addPlayer(PlayerController player) {
        /*
        Code to handle a player joining the game and being added to the player controller list.
         */
        players.add(player);
    }

    public void removePlayer(PlayerController player) {
        /*
        Code to handle a player leaving the game and being removed from the player controller list.
         */
        players.remove(player);
    }

    //-------------------------------------------------------------------------------------------------
    // Interact | Move | wtv we calling it (Piece we are checking rules of, Where we want to place it)
    // ^ This will then check is valid(piece we are checking)
    // update board method()
    // Then Return this board to Controller/Server

    //!!!!!!!!!!!!!!!!! HEY NETWORKING YOU ARE GETTING YOUR STUFF FROM HERE !!!!!!!!!!!!!!!!!!!!!!
}
