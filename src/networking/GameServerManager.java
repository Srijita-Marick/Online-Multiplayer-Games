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
import java.util.List;
import java.util.Map;
import java.util.List;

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

    public boolean requestMatch(int playerID, Game game) {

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

    public void hostMatch(Game game, int playerID) {
        GameServerController controller = matchMaker.getGameController(playerID, playerID, game);
        if (controller == null) {
            System.out.println("hostMatch failed: Could not create a match for player " + playerID);
            return;
        }
        ClientHandler hostHandler = loggedInClients.get(playerID);
        if (hostHandler == null) {
            System.out.println("hostMatch failed: No client handler found for player " + playerID);
            return;
        }
        ArrayList<ClientHandler> players = new ArrayList<>();
        players.add(hostHandler);
        new Match(controller, players);
    }

    public void unhostMatch(Game gameName, int playerID) {
        try {
            matchMaker.unhostMatch(playerID);
        } catch (Exception e) {
            System.out.println("Exception in unhostMatch: " + e.getMessage());
        }
    }

    public void joinMatch(Game game, int playerID, int hostID) {
        GameServerController controller = switch (game) {
            case TicTacToe -> MatchMaker.joinMatch(playerID, hostID, game);
            case Chess -> MatchMaker.joinMatch(playerID, hostID, game);
            case ConnectFour -> MatchMaker.joinMatch(playerID, hostID, game);
            default -> null;
        };
        if (controller == null) {
            System.out.println("joinMatch failed for player " + playerID + " with host " + hostID);
            return;
        }
        ArrayList<ClientHandler> players = new ArrayList<>();
        ClientHandler hostHandler = loggedInClients.get(hostID);
        ClientHandler joiningHandler = loggedInClients.get(playerID);
        if (hostHandler != null) {
            players.add(hostHandler);
        }
        if (joiningHandler != null) {
            players.add(joiningHandler);
        }
        new Match(controller, players);
    }

    // WE MIGHT DELETE THE GAME PARAMETER
    public void registerChallenge(Game gameName, int challengerID, int challengedID) {
        MatchMaker.registerChallenge(challengerID,challengedID);
    }

    public void deregisterChallenge(Game gameName, int challengerID, int challengedID) {
        MatchMaker.deregisterChallenge(challengerID,challengedID);
    }

    public boolean acceptChallenge(Game gameName, int challengerID, int challengedID) {
        GameServerController controller = MatchMaker.acceptChallenge(challengerID, challengedID);
        if (controller == null) {
            System.out.println("MatchMaker failed to create a game session.");
            return false;
        }
        ClientHandler challengerHandler = loggedInClients.get(challengerID);
        ClientHandler challengedHandler = loggedInClients.get(challengedID);
        if (challengerHandler == null || challengedHandler == null) {
            System.out.println("One or both players are not online.");
            return false;
        }
        ArrayList<ClientHandler> players = new ArrayList<>();
        players.add(challengerHandler);
        players.add(challengedHandler);
        new Match(controller, players);
        return true;
    }
}
