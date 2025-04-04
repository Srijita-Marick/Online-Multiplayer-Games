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
        if (gameName == null || gameName.isEmpty()) {
            throw new IllegalArgumentException("Game name cannot be null or empty");
        }
        matchMaker.hostMatch(playerID);
        Game game;
        switch (gameName.toLowerCase()) {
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


    public void unhostMatch(String gameName, int playerID) {
        if (gameName == null || gameName.isEmpty()) {
            throw new IllegalArgumentException("Game name is null or empty");
        }
        try {
            switch (gameName.toLowerCase()) {
                case "tic-tac-toe":
                    if (ticTacToeMatchMaker != null) {
                        ticTacToeMatchMaker.unhostMatch(playerID);
                    } else {
                        System.out.println("TicTacToe match maker is not available.");
                    }
                    break;
                case "chess":
                    if (chessMatchMaker != null) {
                        chessMatchMaker.unhostMatch(playerID);
                    } else {
                        System.out.println("Chess match maker is not available.");
                    }
                    break;
                case "connect4":
                case "connect-four":
                    if (connect4MatchMaker != null) {
                        connect4MatchMaker.unhostMatch(playerID);
                    } else {
                        System.out.println("Connect4 match maker is not available.");
                    }
                    break;
                default:
                    throw new IllegalArgumentException("Unsupported game: " + gameName);
            }
        } catch (Exception e) {
            System.out.println("Exception in unhostMatch: " + e.getMessage());
        }
    }


    /**
     *
     * @param playerID ID of match host.
     * @return
     */
    public void joinMatch(String gameName, int playerID, int hostID) {
        if (gameName == null || gameName.isEmpty()) {
            throw new IllegalArgumentException("Game name cannot be null or empty");
        }
        Game game;
        switch (gameName.toLowerCase()) {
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
        GameServerController controller = switch (game) {
            case TicTacToe -> ticTacToeMatchMaker.joinMatch(playerID, hostID);
            case Chess -> chessMatchMaker.joinMatch(playerID, hostID);
            case ConnectFour -> connect4MatchMaker.joinMatch(playerID, hostID);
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





    public boolean registerChallenge(String gameName, int challengerID, int challengedID) {
        if (gameName == null || gameName.isEmpty()) {
            throw new IllegalArgumentException("Game name cannot be null or empty");
        }
        boolean result;
        switch (gameName.toLowerCase()) {
            case "tic-tac-toe":
                result = ticTacToeMatchMaker.registerChallenge(challengerID, challengedID);
                break;
            case "chess":
                result = chessMatchMaker.registerChallenge(challengerID, challengedID);
                break;
            case "connect4":
                result = connect4MatchMaker.registerChallenge(challengerID, challengedID);
                break;
            default:
                throw new IllegalArgumentException("Unsupported game: " + gameName);
        }
        return result;
    }


    public boolean deregisterChallenge(String gameName, int challengerID, int challengedID) {
        if (gameName == null || gameName.isEmpty()) {
            throw new IllegalArgumentException("Game name cannot be null or empty");
        }
        boolean result;
        try {
            switch (gameName.toLowerCase()) {
                case "tic-tac-toe":
                    result = ticTacToeMatchMaker.deregisterChallenge(challengerID, challengedID);
                    break;
                case "chess":
                    result = chessMatchMaker.deregisterChallenge(challengerID, challengedID);
                    break;
                case "connect4":
                    result = connect4MatchMaker.deregisterChallenge(challengerID, challengedID);
                    break;
                default:
                    throw new IllegalArgumentException("Unsupported game: " + gameName);
            }
        } catch (Exception e) {
            System.out.println("Exception in deregisterChallenge: " + e.getMessage());
            result = false;
        }
        return result;
    }


    // TODO: Needs all arguments
    public boolean acceptChallenge(String gameName, int challengerID, int challengedID) {
        if (gameName == null || gameName.isEmpty()) {
            throw new IllegalArgumentException("Game name cannot be null or empty");
        }
        Game gameType;
        try {
            gameType = Game.valueOf(gameName.toUpperCase());
        } catch (IllegalArgumentException e) {
            System.err.println("Unknown game: " + gameName);
            return false;
        }
        GameServerController controller = null;
        switch (gameType) {
            case TICTACTOE:
                controller = ticTacToeMatchMaker.acceptChallenge(challengerID, challengedID);
                break;
            case CHESS:
                controller = chessMatchMaker.acceptChallenge(challengerID, challengedID);
                break;
            case CONNECTFOUR:
                controller = connect4MatchMaker.acceptChallenge(challengerID, challengedID);
                break;
            default:
                System.err.println("No matchmaker for game: " + gameType);
                return false;
        }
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
        List<ClientHandler> players = new ArrayList<>();
        players.add(challengerHandler);
        players.add(challengedHandler);
        new Match(gameType, controller, players);
        activeMatches.add(new Match(gameType, controller, players));
        challengerHandler.setCurrentMatch(activeMatches.get(activeMatches.size() - 1));
        challengedHandler.setCurrentMatch(activeMatches.get(activeMatches.size() - 1));
        challengerHandler.send(new GameStartMessage(gameName, challengedID));
        challengedHandler.send(new GameStartMessage(gameName, challengerID));
        return true;
    }

}
