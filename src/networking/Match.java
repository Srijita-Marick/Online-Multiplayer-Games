package networking;

import game.GameServerController;
import game.Piece;
import networking.requestMessages.ChatMessage;
import networking.responseMessages.ChatMessageResponse;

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

    public boolean makeMove(Object object) {
//        Map<long[], Piece[][]> data = gameController.handleInput(board);
//        Map<String, Object> map = new HashMap<>();
//        map.put("newBoard", data);

        var updateMsg = new Object(); // TODO: Get the update message by trying to make a move with the game controller

        for (var client : clients) {
            client.sendMessage(updateMsg);
        }

        return true;
    }

    public boolean forfeitMatch(int playerID) {
        // TODO: Forfeit the match and send a message to all clients
        return true;
    }

    public void sendInGameMessage(int playerID, ChatMessage m) {
        // TODO: Send message to opponent
        for (var client : clients) {
            if (client.clientID != playerID){
                ChatMessageResponse chatMessageResponse = new ChatMessageResponse(m.message());
                client.sendMessage(chatMessageResponse);
            }
        }
    }
}
