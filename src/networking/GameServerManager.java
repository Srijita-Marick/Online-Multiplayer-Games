package networking;

import game.GameController;
import match_making.*;

import java.util.ArrayList;

public class GameServerManager extends AbstractNetworkManager{
    // This is ServerManager Class
    private ArrayList<GameController> currentMatches;
    private MatchSynchronizer matchSynchronizer;

    public GameServerManager() {  // Constructor
        super();
    }

    public ArrayList<GameController> getCurrentMatches() { // Getter for currentMatches
        return currentMatches;
    }

    public void matchRequest(Player player, Game game) {
        System.out.println(game + "Match requested for player: " + player);
    }

    public void updateGameState(Player player, Game game) {
        matchSynchronizer.synchronizeMatchStates(new Match());
        System.out.println("Updated game state for player: " + player +"playing game: " + game);
    }
}
