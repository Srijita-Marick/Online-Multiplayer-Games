package networking;

import java.io.*;
import java.net.Socket;
import java.util.ArrayList;
import org.json.JSONObject;
import java.util.Map;

import static java.lang.System.out;

public class ClientHandler implements Runnable {

    public static ArrayList<ClientHandler> clientList = new ArrayList<>();
    private Socket socket;
    private BufferedReader bufferedReader;
    private BufferedWriter bufferedWriter;
    private ProfileDatabaseManager profileDbManager;
    private MatchDatabaseManager matchDbManager;
    private QueueDatabaseManager queueDbManager;


    public ClientHandler(Socket socket) {
        try {
            this.socket = socket;
            this.bufferedWriter = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
            this.bufferedReader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            this.profileDbManager = new ProfileDatabaseManager();
            this.matchDbManager = new MatchDatabaseManager();
            this.queueDbManager = new QueueDatabaseManager();
            clientList.add(this);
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
                broadcastMessage(messageFromClient);
            } catch (IOException e) {
                closeEverything(socket, bufferedReader, bufferedWriter);
                break;
            }
        }
    }

    public String convertDataToJson(String requestType, Map<String, Object> data) {
        // Create a new JSON object and record the type of request.
        try {
            JSONObject json = new JSONObject();
            json.put("type", requestType);
            json.put("data", new JSONObject(data));
            return json.toString();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    private void handleRequest(String jsonString) {
        try {
            JSONObject json = new JSONObject(jsonString);

            // Ensure the request has an action field
            if (!json.has("type") || !json.has("data")) {
                sendResponseToRequester("Invalid request: Missing action");
                return;
            }

            String type = json.getString("type");  // Extract request type
            JSONObject dataObject = json.getJSONObject("data"); // Extract data as JSONObject
            Map<String, Object> dataMap = dataObject.toMap(); // Convert JSONObject to Map

            switch (type) {
                // TO DO : REWRITE THE ALGORITHM
                case "LOGIN":
                    if (dataMap.containsKey("username") && dataMap.containsKey("password")) {
                        String username = (String) dataMap.get("username");
                        String password = (String) dataMap.get("password");

                        if (username instanceof String && password instanceof String) {
                            boolean loginSuccess = userLogin(username, password);
                            sendResponseToRequester(loginSuccess ? "Login successful" : "Login failed");
                        } else {
                            sendResponseToRequester("Invalid data types for login");
                        }
                    } else {
                        sendResponseToRequester("Missing required fields for login");
                    }
                    break;

                case "REGISTER":
                    if (dataMap.containsKey("email") && dataMap.containsKey("password") && dataMap.containsKey("username") && dataMap.containsKey("confirmPass")) {
                        String email = (String) dataMap.get("email");
                        String user = (String) dataMap.get("username");
                        String pass = (String) dataMap.get("password");
                        String confirmPass = (String) dataMap.get("confirmPass");

                        if (email instanceof String && user instanceof String && pass instanceof String && confirmPass instanceof String) {
                            boolean registerSuccess = userRegister(email, pass, user, confirmPass);
                            sendResponseToRequester(registerSuccess ? "Registration successful" : "Registration failed");
                        } else {
                            sendResponseToRequester("Invalid data types for registration");
                        }
                    } else {
                        sendResponseToRequester("Missing required fields for registration");
                    }
                    break;

                case "UPDATEPROFILE":

                case "LBBYFRIENDS":
                    int accountIDFriends = dataObject.getInt("accountID");
                    String gameNameFriends = dataObject.getString("gameName");
                    String friendsLeaderboard = retrieveLeaderboardByFriends(accountIDFriends, gameNameFriends);
                    sendResponseToRequester(friendsLeaderboard);
                    break;

                case "LBBYWIN":
                    int accountIDWin = dataObject.getInt("accountID");
                    String gameNameWin = dataObject.getString("gameName");
                    boolean order = dataObject.getBoolean("greatestToLeast");
                    String winLeaderboard = retrieveLeaderboardByWin(accountIDWin, gameNameWin, order);
                    sendResponseToRequester(winLeaderboard);
                    break;

                case "FINDGAME":
                case "HOSTMATCH":
                case "UNHOSTMATCH":
                case "JOINMATCH":
                case "REGISTERCHALLENGE":
                case "DEREGISTERCHALLENGE":
                case "ACCEPTCHALLENGE":
                case "MOVEPIECE":
                case "ADDPLAYER":
                case "REMOVEPLAYER":
                case "FORFEITMATCH":
                case "SENDMESSAGE":
                    broadcastMessage(jsonString);
                    break;
                default:
                    sendResponseToRequester("Invalid action: " + type);
                    break;
            }
        } catch (Exception e) {
            JSONObject errorResponse = new JSONObject();
            errorResponse.put("responseType", "ERROR");
            errorResponse.put("message", "Failed to handle client request: " + e.getMessage());
            sendResponseToRequester(errorResponse.toString());
        }
    }


    public String retrieveLeaderboardByWin(int accountID, String gameName, boolean greatestToLeast) {
        // Implementation here, possibly interacting with MatchDatabaseManager (maybe)
        return "Leaderboard by wins for account " + accountID + " in game " + gameName + " ordered " + (greatestToLeast ? "descending" : "ascending");
    }

    public String retrieveLeaderboardByFriends(int accountID, String gameName) {
        // Implementations here, possibly interacting with ProfileDatabaseManager
        return "Leaderboard by friends for account " + accountID + " in game " + gameName;
    }

    public boolean userLogin(String username, String password) {
        // Calls authentication methods for login
        //return UserAuthentication.login(username, password);
        return true;
    }

    public boolean userRegister(String email, String password, String user, String confirmPass) {
        // Calls authentication methods for registering
        //return UserAuthentication.signup(email, password, user, confirmPass);
        return true;
    }

    public boolean updateProfile(String username, String newBio) {
        // Call the profile update method, e.g., ProfileSettings.editBio(username, newBio);
        //return true; // Stub: assume profile update is successful
        return true;
    }

    public boolean requestMatch(int playerID, String gameName) {
        // This is where you integrate your matchmaking logic.
        // For example, you might call a method like:
        // return serverStub.findGame(playerID, gameName) != null;
        return true; // Stub: assume match request is successful
    }

    // Send response to the requester only
    private void sendResponseToRequester(String jsonString) {
        try {
            bufferedWriter.write(jsonString);
            bufferedWriter.newLine();
            bufferedWriter.flush();
        } catch (IOException e) {
            e.printStackTrace();
            closeEverything(socket, bufferedReader, bufferedWriter);
        }
    }

    // Send response to the opponent of the requester
    private void broadcastMessage(String jsonString) {
        for (ClientHandler clientHandler : clientList) {
            try {
                if (!clientHandler.equals(this)) {
                    clientHandler.bufferedWriter.write(jsonString);
                    clientHandler.bufferedWriter.newLine();
                    clientHandler.bufferedWriter.flush();
                }
            } catch (IOException e) {
                closeEverything(socket, bufferedReader, bufferedWriter);
            }
        }
    }

    // Send response to everyone in a game (Updating the game state)
    private void sendResponseToAll(String jsonString) {
        for (ClientHandler clientHandler : clientList) {
            try {
                clientHandler.bufferedWriter.write(jsonString);
                clientHandler.bufferedWriter.newLine();
                clientHandler.bufferedWriter.flush();
            } catch (IOException e) {
                closeEverything(socket, bufferedReader, bufferedWriter);
            }
        }
    }

    public void closeEverything(Socket socket, BufferedReader bufferedReader, BufferedWriter bufferedWriter) {
        removeClientHandler();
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

    public void removeClientHandler() {
        clientList.remove(this);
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