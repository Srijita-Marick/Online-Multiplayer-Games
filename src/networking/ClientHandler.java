package networking;

import java.io.*;
import java.net.Socket;

import networking.requestMessages.*;
import org.json.JSONObject;
import java.util.Map;

public class ClientHandler implements Runnable {

    private Socket socket;
    private BufferedReader bufferedReader;
    private BufferedWriter bufferedWriter;
    private ProfileDatabaseManager profileDbManager;
    private MatchDatabaseManager matchDbManager;
    private QueueDatabaseManager queueDbManager;
    private GameServerManager manager;
    private MatchManager matchManager;
    private boolean loggedIn;
    protected int clientID;


    public ClientHandler(Socket socket, GameServerManager manager, MatchManager matchManager) {
        try {
            this.socket = socket;
            this.bufferedWriter = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
            this.bufferedReader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            this.profileDbManager = new ProfileDatabaseManager();
            this.matchDbManager = new MatchDatabaseManager();
            this.queueDbManager = new QueueDatabaseManager();
            this.manager = manager;
            this.matchManager = matchManager;
        } catch (IOException e) {
            closeEverything(socket, bufferedReader, bufferedWriter);
        }
    }

    @Override
    public void run() {
        String messageFromClient;

        while (socket.isConnected()) {
            try {
                messageFromClient = bufferedReader.readLine();
                handleRequest(messageFromClient);
            } catch (IOException e) {
                closeEverything(socket, bufferedReader, bufferedWriter);
                break;
            }
        }
    }

    private void handleRequest(Object message) {
        try {
            if (loggedIn) {
                switch (message) {
                    case UpdateProfile m:
                        updateProfile(m.username(), m.bio());
                    case RequestLeaderboard m:
                    case FindGame m:
                        matchManager.requestMatch(clientID, (String) msg.dataMap().get("Game"));
                    case HostMatch m:
                        matchManager.hostMatch(clientID);
                    case UnhostMatch m:
                        matchManager.unhostMatch(clientID);
                    case JoinMatch m:
                        matchManager.joinMatch((Integer) msg.dataMap().get("HostID"));
                    case RegisterChallenge m:
                        matchManager.registerChallenge(clientID);
                    case DeregisterChallenge m:
                        matchManager.deregisterChallenge(clientID);
                    case AcceptChallenge m:
                        matchManager.acceptChallenge((Integer) msg.dataMap().get("ChallengerID"));
                    case MovePiece m:
                        matchManager.makeMove(clientID, (long[]) msg.dataMap().get("Move"));
                        break;
                    case PlacePiece m:
                    case ForfeitMatch m:
                        matchManager.forfeitMatch(clientID);
                    case ChatMessage m:
                        matchManager.sendInGameMessage(clientID, (String) msg.dataMap().get("Message"));
                        break;
                    default:
                        sendMessage("Invalid action: " + msg.type());
                        break;
                }
            }
            else {
                /*switch (message) {
                    case "LOGIN":
                        if (msg.dataMap().containsKey("username") && msg.dataMap().containsKey("password")) {
                            String username = (String) msg.dataMap().get("username");
                            String password = (String) msg.dataMap().get("password");
                            if (username != null && password != null) {
                                boolean loginSuccess = userLogin(username, password);
                                if (loginSuccess) { loggedIn = true; }
                                // TODO: The following sending message line to be updated
                                sendMessage(loginSuccess ? "Login successful" : "Login failed");
                            } else {
                                // TODO: The following sending message line to be updated
                                sendMessage("Invalid data types for login");
                            }
                        } else {
                            sendMessage("Missing required fields for login");
                        }
                        break;
                    case "REGISTER":
                        boolean registerSuccess = userRegister(msg.dataMap());
                        if (registerSuccess) { loggedIn = true; }
                        // TODO: The following sending message line to be updated
                        sendMessage(registerSuccess ? "Register successful" : "Register failed");
                        break;
                    default:
                        throw new IllegalStateException("Cannot handle " + msg.type() + ". Not logged in.");
                }*/
            }
        } catch (Exception e) {
            JSONObject errorResponse = new JSONObject();
            errorResponse.put("responseType", "ERROR");
            errorResponse.put("message", "Failed to handle client request: " + e.getMessage());
            sendMessage(errorResponse.toString());
        }
    }

    public boolean userLogin(String username, String password) {
        // Calls authentication methods for login
        // boolean result = UserAuthentication.login(username, password);
        //TODO: Need to be able to get player ID from username and password
        int userID = 2;
        manager.registerLoggedInUser(userID, this);

        return true;
    }

    public boolean userRegister(Map<String, Object> dataMap) {
        if (dataMap.containsKey("email") && dataMap.containsKey("password") && dataMap.containsKey("username") && dataMap.containsKey("confirmPass")) {
            String email = (String) dataMap.get("email");
            String user = (String) dataMap.get("username");
            String pass = (String) dataMap.get("password");
            String confirmPass = (String) dataMap.get("confirmPass");

            if (email != null && user != null && pass != null && confirmPass != null) {
                // TODO: Do registration here
                boolean registerSuccess = true;
                sendMessage(registerSuccess ? "Registration successful" : "Registration failed");
            } else {
                sendMessage("Invalid data types for registration");
            }
        } else {
            sendMessage("Missing required fields for registration");
        }
        return true;
    }

    public boolean updateProfile(String username, String newBio) {
        // Call the profile update method, e.g., ProfileSettings.editBio(username, newBio);
        //return true; // Stub: assume profile update is successful
        return true;
    }



    // Send response to the requester only
    protected void sendMessage(String jsonString) {
        try {
            bufferedWriter.write(jsonString);
            bufferedWriter.newLine();
            bufferedWriter.flush();
        } catch (IOException e) {
            e.printStackTrace();
            closeEverything(socket, bufferedReader, bufferedWriter);
        }
    }

    public void closeEverything(Socket socket, BufferedReader bufferedReader, BufferedWriter bufferedWriter) {
        manager.removeClientHandler(clientID);
        try {
            if (bufferedReader != null) {
                bufferedReader.close();
            }
            if (bufferedWriter != null) {
                bufferedWriter.close();
            }
            if (socket != null) {
                socket.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    /*public static void main(String[] args) {
        // Test case for authentication conversion.
        Map<String, Object> authData = Map.of(
            "username", "user1",
            "password", "pass123",
            "email", "user1@example.com"
        );
        String authJson = convertDataToJson("authentication", authData);
        System.out.println("Authentication JSON: " + authJson);

        // Test case for leaderboard conversion.
        Map<String, Object> leaderboardData = Map.of(
            "action", "getTopPlayers",
            "limit", 10
        );
        String leaderboardJson = convertDataToJson("leaderboard", leaderboardData);
        System.out.println("Leaderboard JSON: " + leaderboardJson);

        // Test case for game logic conversion.
        Map<String, Object> gameLogicData = Map.of(
            "gameId", 123,
            "move", "e2e4"
        );
        String gameLogicJson = convertDataToJson("game_logic", gameLogicData);
        System.out.println("Game Logic JSON: " + gameLogicJson);
    }*/
}