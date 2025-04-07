package networking;

import game.GameServerController;
import match_making.Game;
import match_making.MatchChallenge;
import match_making.MatchMaker;
import match_making.MatchNotFoundException;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import static networking.AbstractDatabaseManager.clearDatabase;

/**
 * GameServerManager manages client connections, match requests, hosting, joining,
 * and challenge operations for the game server.
 */
public class GameServerManager extends AbstractNetworkManager{
    /** Map of logged in client handlers keyed by player ID. */
    private Map<Integer, ClientHandler> loggedInClients = new HashMap<>();
    /** The server socket used to accept client connections. */
    private ServerSocket serverSocket;
    /** Manager for match database operations. */
    private MatchDatabaseManager matchDb = new MatchDatabaseManager();
    /** Manager for profile database operations. */
    private ProfileDatabaseManager profileDb = new ProfileDatabaseManager();
    /** Manager for queue database operations. */
    private QueueDatabaseManager queueDb = new QueueDatabaseManager();
    /** The MatchMaker instance for handling match and challenge logic. */
    private MatchMaker matchMaker = new MatchMaker(matchDb, queueDb, profileDb);

    /**
     * Constructor for GameServerManager.
     * @param serverSocket the server socket used for accepting client connections.
     */
    public GameServerManager(ServerSocket serverSocket) {  // Constructor
        super();
        this.serverSocket = serverSocket;
    }

    /**
     * Starts the game server, accepting client connections in a loop.
     */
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

    /**
     * Stops the game server by closing the server socket.
     */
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

    /**
     * Main method to start the game server.
     * @param args command line arguments.
     * @throws IOException if the server socket cannot be created.
     */
    public static void main(String[] args) throws IOException {
        ServerSocket serverSocket = new ServerSocket(12345);
        GameServerManager server = new GameServerManager(serverSocket);
        // TODO: Database manipulations here are only for testing purposes, remove later
        clearDatabase();
        System.out.println("Server started");
        server.startServer();
    }

    /**
     * Registers a client as logged in.
     * @param playerID the player's ID.
     * @param handler the ClientHandler for the player.
     */
    protected void registerLoggedInUser(int playerID, ClientHandler handler) {
        // TODO: Remove this when integrating actual authentication
        loggedInClients.put(playerID++, handler);
        if (loggedInClients.containsKey(playerID)) {
            System.out.println("Client " + playerID + " logged in");
            System.out.println("Clients: " + loggedInClients.values());
        }
//        loggedInClients.put(playerID, handler);
    }

    /**
     * Removes a client handler from the logged in clients list.
     * @param clientID the client's ID.
     */
    protected void removeClientHandler(int clientID) {
        loggedInClients.remove(clientID);
    }

    /**
     * Requests a match for a player in a specific game.
     * @param playerID the player's ID.
     * @param game the game for which the match is requested.
     * @return true if a match was found and started, false otherwise.
     */
    protected boolean requestMatch(int playerID, Game game) {
        var controller = matchMaker.findMatch(playerID, game);
        if (controller == null) {
            ClientHandler handler = loggedInClients.get(playerID);
            if (handler != null) {
                handler.sendMessage("No match found.");
            }
            return false;
        }
        var clients = new ArrayList<ClientHandler>();
        for (var ID : controller.getPlayerIDs()) {
            var client = loggedInClients.get(ID);
            clients.add(client);
        }
        new Match(controller, clients);
        return true;
    }

    /**
     * Hosts a match for a player in a specific game.
     * @param game the game to be hosted.
     * @param playerID the host player's ID.
     */
    protected void hostMatch(Game game, int playerID) {
        matchMaker.hostMatch(playerID, game);
    }

    /**
     * Unhosts a match for a player in a specific game.
     * @param game the game for which the match is to be unhosted.
     * @param playerID the player's ID.
     */
    protected void unhostMatch(Game game, int playerID) {
        matchMaker.unhostMatch(playerID, game);
    }

    /**
     * Retrieves a list of hosts for a specific game.
     * @param game the game for which to retrieve hosts.
     * @return an ArrayList of host identifiers.
     */
    protected ArrayList<String> getHosts(Game game) {
        return matchMaker.getHosts(game);
    }

    /**
     * Joins an existing match for a player.
     * @param game the game in which to join the match.
     * @param playerID the ID of the joining player.
     * @param hostID the host player's ID.
     */
    protected void joinMatch(Game game, int playerID, int hostID) {
        var controller = matchMaker.joinMatch(playerID, hostID, game);
        if (controller == null) {
            throw new MatchNotFoundException("Join match failed for player " + playerID + " with host " + hostID, playerID);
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

    /**
     * Registers a challenge from one player to another for a specific game.
     * @param game the game in which the challenge is issued.
     * @param challengerID the ID of the challenging player.
     * @param challengedID the ID of the player being challenged.
     */
    // WE MIGHT DELETE THE GAME PARAMETER
    protected void registerChallenge(Game game, int challengerID, int challengedID) {
        try {
            matchMaker.registerChallenge(challengerID, challengedID, game);
        } catch (IllegalArgumentException e) {
            ClientHandler handler = loggedInClients.get(challengerID);
            if (handler != null) {
                handler.sendMessage("Challenge Registration failed: " + e.getMessage());
            }
        }
    }

    /**
     * Deregisters a challenge.
     * @param m the MatchChallenge object representing the challenge.
     */
    protected void deregisterChallenge(MatchChallenge m) {
        matchMaker.unregisterChallenge(m);
    }

    /**
     * Accepts a challenge and starts a match between the challenger and the challenged.
     * @param challenge the MatchChallenge to be accepted.
     * @return true if the challenge was accepted and the match started successfully, false otherwise.
     * @throws MatchNotFoundException if the match cannot be created.
     * @throws IllegalStateException if one or both players are not online.
     */
    protected boolean acceptChallenge(MatchChallenge challenge) {
        GameServerController controller = matchMaker.acceptChallenge(challenge);
        if (controller == null) {
            throw new MatchNotFoundException("MatchMaker failed to create a game session for challenge from player "
                    + challenge.getChallengerID() + " to " + challenge.getChallengedID(),
                    challenge.getChallengerID());
        }
        ClientHandler challengerHandler = loggedInClients.get(challenge.getChallengerID());
        ClientHandler challengedHandler = loggedInClients.get(challenge.getChallengedID());
        if (challengerHandler == null || challengedHandler == null) {
            throw new IllegalStateException("One or both players are not online for challenge from player "
                    + challenge.getChallengerID() + " to " + challenge.getChallengedID());
        }
        ArrayList<ClientHandler> players = new ArrayList<>();
        players.add(challengerHandler);
        players.add(challengedHandler);
        new Match(controller, players);
        return true;
    }
}
