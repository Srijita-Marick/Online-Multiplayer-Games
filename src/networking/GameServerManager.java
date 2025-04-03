package networking;

import game.GameServerController;
import game.Piece;
import match_making.Game;
import match_making.MatchMaker;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class GameServerManager extends AbstractNetworkManager{
    private Map<Integer, ClientHandler> loggedInClients = new HashMap<>();
    private ServerSocket serverSocket;
    private MatchMaker matchMaker = new MatchMaker();

    public GameServerManager(ServerSocket serverSocket) {  // Constructor
        super();
        this.serverSocket = serverSocket;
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

    public boolean requestMatch(int playerID, String gameName) {
        Game game;
        switch (gameName) {
            case "Chess" -> game = Game.Chess;
            case "TicTacToe" -> game = Game.TicTacToe;
            case "Connect4" -> game = Game.ConnectFour;
            default -> throw new IllegalArgumentException();
        }

        var controller = matchMaker.findMatch(playerID, game);
        if (controller == null) {
            // TODO: Tell the client handler no match found
            throw new IllegalStateException();
        }

        var clients = new ArrayList<ClientHandler>();
        for (var ID : controller.getPlayerIDs()) {
            var client = loggedInClients.get(ID);
            clients.add(client);
        }

        new Match(controller, clients);

        return true;
    }

    public void hostMatch(String gameName, int playerID) {
        Game game;
        switch (gameName) {
            case "tic-tac-toe":
                game = Game.TicTacToe;
                break;
            case "chess":
                game = Game.Chess;
                break;
            case "connect4":
                game = Game.ConnectFour;
                break;
            default:
                throw new IllegalArgumentException("Unsupported game: " + gameName);
        }
        GameServerController controller = matchMaker.hostMatch(playerID, game);
        if (controller == null) {
            System.out.println("hostMatch failed: Could not create a match for player " + playerID);
            return;
        }
        ClientHandler hostHandler = loggedInClients.get(playerID);
        if (hostHandler == null) {
            System.out.println("hostMatch failed: No client handler found for player " + playerID);
            return;
        }
        List<ClientHandler> players = new ArrayList<>();
        players.add(hostHandler);
        new Match(controller, players);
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
}
