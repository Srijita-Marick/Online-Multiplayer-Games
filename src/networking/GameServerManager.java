package networking;

import game.GameServerController;
import match_making.Game;
import match_making.MatchChallenge;
import match_making.MatchMaker;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import static networking.AbstractDatabaseManager.clearDatabase;

public class GameServerManager extends AbstractNetworkManager{
    private Map<Integer, ClientHandler> loggedInClients = new HashMap<>();
    private ServerSocket serverSocket;
    private MatchDatabaseManager matchDb = new MatchDatabaseManager();
    private ProfileDatabaseManager profileDb = new ProfileDatabaseManager();
    private QueueDatabaseManager queueDb = new QueueDatabaseManager();
    private MatchMaker matchMaker = new MatchMaker(matchDb, queueDb, profileDb);

    public GameServerManager(ServerSocket serverSocket) {  // Constructor
        super();
        this.serverSocket = serverSocket;
    }

    public void startServer() {
        try {
            while(!serverSocket.isClosed()){
                Socket clientSocket = serverSocket.accept();
                System.out.println("A new client has connected");

                ClientHandler clientHandler = new ClientHandler(clientSocket, this, matchDb, profileDb, queueDb);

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
        // TODO: Database manipulations here are only for testing purposes, remove later
        clearDatabase();
        System.out.println("Server started");
        server.startServer();
    }

    protected void registerLoggedInUser(int playerID, ClientHandler handler) {
        // TODO: Remove this when integrating actual authentication
        loggedInClients.put(playerID++, handler);
        if (loggedInClients.containsKey(playerID)) {
            System.out.println("Client " + playerID + " logged in");
            System.out.println("Clients: " + loggedInClients.values());
        }
//        loggedInClients.put(playerID, handler);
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
        matchMaker.hostMatch(playerID, game);
    }

    public void unhostMatch(Game game, int playerID) {
        matchMaker.unhostMatch(playerID, game);
    }

    protected ArrayList<String> getHosts(Game game) {
        return matchMaker.getHosts(game);
    }

    public void joinMatch(Game game, int playerID, int hostID) {
        var controller = matchMaker.joinMatch(playerID, hostID, game);
        if (controller == null) {
            //TODO: Should throw an exception not just swallow the error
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
    public void registerChallenge(Game game, int challengerID, int challengedID) {
        try {
            matchMaker.registerChallenge(challengerID,challengedID,game);
        }
        catch (IllegalArgumentException e) {
            // TODO: Send message to client that the challenge failed to register
        }
    }

    public void deregisterChallenge(MatchChallenge m) {
        matchMaker.unregisterChallenge(m);
    }

    public boolean acceptChallenge(MatchChallenge challenge) {
        GameServerController controller = matchMaker.acceptChallenge(challenge);
        if (controller == null) {
            System.out.println("MatchMaker failed to create a game session.");
            return false;
        }
        ClientHandler challengerHandler = loggedInClients.get(challenge.getChallengerID());
        ClientHandler challengedHandler = loggedInClients.get(challenge.getChallengedID());
        if (challengerHandler == null || challengedHandler == null) {
            //TODO: Should throw exception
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
