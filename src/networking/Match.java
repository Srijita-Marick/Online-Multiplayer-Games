package networking;

import game.GameServerController;
import game.Piece;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Match {
    private GameServerController gameController;
    private ArrayList<ClientHandler> clients;

    public Match(GameServerController gameController, ArrayList<ClientHandler> clients) {
        this.gameController = gameController;
        this.clients = clients;
        for (var client : clients) {
            client.setMatch(this);
        }
    }

    public boolean makeMove(int playerID, long[] board) {
        Map<long[], Piece[][]> data = gameController.handleInput(board);
        Map<String, Object> map = new HashMap<>();
        map.put("newBoard", data);

        var updateMsg = ClientHandler.convertDataToJson("UPDATEGAMESTATE", map);

        for (var client : clients) {
            client.sendMessage(updateMsg);
        }

        return true;
    }

    public boolean forfeitMatch(int playerID) {
        // TODO: Forfeit the match and send a message to all clients
        return true;
    }

    public boolean sendInGameMessage(int playerID, String msg) {
        // TODO: Send message to opponent
        return true;
    }
}
