package networking;

import game.GameServerController;
import game.Piece;
import match_making.Game;
import match_making.MatchMaker;

import java.util.HashMap;
import java.util.Map;

public class MatchManager {
    private Map<Integer, GameServerController> matches = new HashMap<>();
    private Map<Game, MatchMaker> matchMakers = new HashMap<>();

    public MatchManager() {
        for (var game : Game.values()) {
            matchMakers.put(game, new MatchMaker(game));
        }
    }

    public boolean requestMatch(int playerID, String gameName) {
        // This is where you integrate your matchmaking logic.
        // For example, you might call a method like:
        // return serverStub.findGame(playerID, gameName) != null;
        Game game;
        switch (gameName) {
            case "Chess" -> game = Game.Chess;
            case "TicTacToe" -> game = Game.TicTacToe;
            case "Connect4" -> game = Game.ConnectFour;
            default -> throw new IllegalArgumentException();
        }

        var controller = matchMakers.get(game).findMatch(playerID);
        if (controller == null) {
            // TODO: Tell the client handler no match found
            throw new IllegalStateException();
        }

        for (var ID : controller.getPlayerIDs()) {
            matches.put(ID, controller);
        }

        return true;
    }

    public boolean hostMatch(int hostID) {
        // TODO: host match in match maker
        return true;
    }

    public boolean unhostMatch(int hostID) {
        // TODO: unhost match in the matchmaker
        return true;
    }

    /**
     *
     * @param playerID ID of match host.
     * @return
     */
    public boolean joinMatch(int playerID) {
        // TODO: Join match in matchmaker, send message to players?
        return true;
    }

    public boolean registerChallenge(int playerID) {
        // TODO: Register challenge
        return true;
    }

    public boolean deregisterChallenge(int clientID) {
        // TODO: Deregister match in matchmaker
        return true;
    }

    // TODO: Needs all arguments
    public boolean acceptChallenge(int challengerID) {
        // TODO: Join match in matchmaker and send message to both players
        return true;
    }

    public boolean makeMove(int playerID, long[] board) {
        var controller = matches.get(playerID);
        Map<long[], Piece[][]> data = controller.handleInput(board);
        Map<String, Object> map = new HashMap<>();
        map.put("newBoard", data);

        var updateMsg = ClientHandler.convertDataToJson("UPDATEGAMESTATE", map);

        for (var ID : controller.getPlayerIDs()) {
            loggedInClients.get(ID).sendMessage(updateMsg);
        }

        return true;
    }

    public boolean forfeitMatch(int playerID) {
        // TODO: Forfeit the match and send a message to both clients
        return true;
    }

    public boolean sendInGameMessage(int playerID, String msg) {
        // TODO: Send message to opponent
        return true;
    }
}
