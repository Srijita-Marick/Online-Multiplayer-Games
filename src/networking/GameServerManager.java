package networking;

import game.GameServerController;
import game.Piece;
import match_making.Game;
import match_making.MatchMaker;
import networking.messages.GameState;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class GameServerManager extends AbstractNetworkManager{
    private Map<Integer, ClientHandler> loggedInClients = new HashMap<>();
    private Map<Integer, GameServerController> matches = new HashMap<>();
    private Map<Game, MatchMaker> matchMakers = new HashMap<>();
    private ServerSocket serverSocket;

    public GameServerManager(ServerSocket serverSocket) {  // Constructor
        super();
        this.serverSocket = serverSocket;
        for (var game : Game.values()) {
            matchMakers.put(game, new MatchMaker(game));
        }
    }

    public void startServer() {
        try{
            while(!serverSocket.isClosed()){
                Socket clientSocket = serverSocket.accept();
                System.out.println("A new client has connected");

                ClientHandler clientHandler = new ClientHandler(clientSocket, this);

                Thread thread = new Thread(clientHandler);
                thread.start();
            }
        }
        catch(IOException e){
            stopServer();
        }
    }

    public void stopServer() {
        try{
            if (serverSocket != null) {
                serverSocket.close();
            }
        }
        catch(IOException e){
            e.printStackTrace();
        }
    }

    public static void main(String[] args) throws IOException {
        ServerSocket serverSocket = new ServerSocket(12345);
        GameServerManager server = new GameServerManager(serverSocket);
        System.out.println("Server started");
        server.startServer();
    }

    protected void registerLoggedInUser(int playerID, ClientHandler handler) {
        loggedInClients.put(playerID, handler);
    }

    protected void removeClientHandler(int clientID) {
        loggedInClients.remove(clientID);
    }

    protected boolean requestMatch(int playerID, String gameName) {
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

    protected boolean hostMatch(int hostID) {
        // TODO: host match in match maker
        return true;
    }

    protected boolean unhostMatch(int hostID) {
        // TODO: unhost match in the matchmaker
        return true;
    }

    /**
     *
     * @param playerID ID of match host.
     * @return
     */
    protected boolean joinMatch(int playerID) {
        // TODO: Join match in matchmaker, send message to players?
        return true;
    }

    protected boolean registerChallenge(int playerID) {
        // TODO: Register challenge
        return true;
    }

    protected boolean deregisterChallenge(int clientID) {
        // TODO: Deregister match in matchmaker
        return true;
    }

    // TODO: Needs all arguments
    protected boolean acceptChallenge(int challengerID) {
        // TODO: Join match in matchmaker and send message to both players
        return true;
    }

    protected boolean makeMove(int playerID, long[] board) {
        var controller = matches.get(playerID);
        GameState data = controller.handleInput(board);
        Map<String, Object> map = new HashMap<>();
        map.put("newBoard", data);

        var updateMsg = ClientHandler.convertDataToJson("UPDATEGAMESTATE", map);

        for (var ID : controller.getPlayerIDs()) {
            loggedInClients.get(ID).sendMessage(updateMsg);
        }
        return true;
    }

    protected boolean forfeitMatch(int playerID) {
        // TODO: Forfeit the match and send a message to both clients
        return true;
    }

    protected boolean sendInGameMessage(int playerID, String msg) {
        // TODO: Send message to opponent
        return true;
    }
}
