package networking;

import java.io.*;
import java.net.Socket;
import java.util.ArrayList;

import game.GameController;
import game.tic_tac_toe.TicTacToe;
import match_making.MatchMaker;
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
    private MatchMaker ticTacToeMatchMaker;
    private MatchMaker chessMatchMaker;
    private MatchMaker connect4MatchMaker;
//    private ProfileDatabaseManager db;



    public ClientHandler(Socket socket) {
        try {
            this.socket = socket;
            this.bufferedWriter = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
            this.bufferedReader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            this.profileDbManager = new ProfileDatabaseManager();
            this.matchDbManager = new MatchDatabaseManager();
            this.queueDbManager = new QueueDatabaseManager();
//            this.db = db;
            this.ticTacToeMatchMaker = new MatchMaker();
            this.chessMatchMaker = new MatchMaker();
            this.connect4MatchMaker = new MatchMaker();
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

                        if (username != null && password != null) {
                            boolean loginSuccess = userLogin(username, password);
                            // TODO: The following sending message to be updated
                            sendResponseToRequester(loginSuccess ? "Login successful" : "Login failed");
                        } else {
                            // TODO: The following sending message to be updated
                            sendResponseToRequester("Invalid data types for login");
                        }
                    } else {
                        // TODO: The following sending message to be updated
                        sendResponseToRequester("Missing required fields for login");
                    }
                    break;

                case "REGISTER":
                    if (dataMap.containsKey("email") && dataMap.containsKey("password") && dataMap.containsKey("username") && dataMap.containsKey("confirmPass")) {
                        String email = (String) dataMap.get("email");
                        String user = (String) dataMap.get("username");
                        String pass = (String) dataMap.get("password");
                        String confirmPass = (String) dataMap.get("confirmPass");

                        if (email != null && user != null && pass != null && confirmPass != null) {
                            boolean registerSuccess = userRegister(email, pass, user, confirmPass);
                            // TODO: The following sending message to be updated
                            sendResponseToRequester(registerSuccess ? "Registration successful" : "Registration failed");
                        } else {
                            // TODO: The following sending message to be updated
                            sendResponseToRequester("Invalid data types for registration");
                        }
                    } else {
                        // TODO: The following sending message to be updated
                        sendResponseToRequester("Missing required fields for registration");
                    }
                    break;

                case "UPDATEPROFILE":
                    int playerId = Integer.parseInt(dataMap.get("playerID").toString());
                    String newUsername = dataMap.containsKey("username") ? dataMap.get("username").toString() : null;
                    String newBio = dataMap.containsKey("bio") ? dataMap.get("bio").toString() : null;
                    String newEmail = dataMap.containsKey("email") ? dataMap.get("email").toString() : null;
                    String newPass = dataMap.containsKey("password") ? dataMap.get("password").toString() : null;

                    boolean updateSuccess = true;
                    StringBuilder responseMessage = new StringBuilder("Profile updated successfully for player " + playerId + ":");

                    if (newUsername != null && !newUsername.isEmpty()) {
                        int result = profileDbManager.setPlayerUsername(playerId, newUsername);
                        if (result != 1) {
                            updateSuccess = false;
                            responseMessage.append(" Failed to update username.");
                        }
                    }

                    if (newBio != null && !newBio.isEmpty()) {
                        int result = profileDbManager.setBio(playerId, newBio);
                        if (result != 1) {
                            updateSuccess = false;
                            responseMessage.append(" Failed to update bio.");
                        }
                    }

                    if (newEmail != null && !newEmail.isEmpty()) {
                        int result = profileDbManager.setEmail(playerId, newEmail);
                        if (result != 1) {
                            updateSuccess = false;
                            responseMessage.append(" Failed to update email.");
                        }
                    }

                    if (newPass != null && !newPass.isEmpty()) {
                        int result = profileDbManager.setPlayerPass(playerId, newPass);
                        if (result != 1) {
                            updateSuccess = false;
                            responseMessage.append(" Failed to update password.");
                        }
                    }

                    sendResponseToRequester(updateSuccess ? responseMessage.toString() : "Update failed for player " + playerId);
                    break;


                case "LBBYFRIENDS":
                    int accountIDFriends = dataObject.getInt("accountID");
                    String gameNameFriends = dataObject.getString("gameName");
                    // TODO: Change return value
                    String friendsLeaderboard = retrieveLeaderboardByFriends(accountIDFriends, gameNameFriends);
                    sendResponseToRequester(friendsLeaderboard);
                    break;
                case "LBBYWIN":
                    int accountIDWin = dataObject.getInt("accountID");
                    String gameNameWin = dataObject.getString("gameName");
                    boolean order = dataObject.getBoolean("greatestToLeast");
                    // TODO: Change return value
                    String winLeaderboard = retrieveLeaderboardByWin(accountIDWin, gameNameWin, order);
                    sendResponseToRequester(winLeaderboard);
                    break;
                case "FINDGAME":
                    if (dataMap.containsKey("gameName") && dataMap.containsKey("playerID")) {
                        Object gameNameObj = dataMap.get("gameName");
                        Object playerIDObj = dataMap.get("playerID");
                        if (gameNameObj instanceof String && playerIDObj instanceof Number) {
                            String gameName = ((String) gameNameObj).toLowerCase();
                            int playerID = ((Number) playerIDObj).intValue();
                            if (!gameName.equals("tic-tac-toe") && !gameName.equals("chess") && !gameName.equals("connect4")) {
                                sendResponseToRequester("Invalid game requested: " + gameName);
                                break;
                            }
                            boolean gameFound = findGame(playerID, gameName);
                            // TODO: The following sending message to be updated
                            sendResponseToRequester(gameFound ? "Game found" : "No game found");
                        } else {
                            // TODO: The following sending message to be updated
                            sendResponseToRequester("Invalid data types for FINDGAME");
                        }
                    } else {
                        // TODO: The following sending message to be updated
                        sendResponseToRequester("Missing required fields for FINDGAME");
                    }

                case "HOSTMATCH":
                    String gameName = null;
                    Integer playerID = null;
                    // TODO: Do we need for loop to get data from MAP?
                    for (Map.Entry<String, Object> entry : dataMap.entrySet()) {
                        if (entry.getKey().equals("gameName") && entry.getValue() instanceof String) {
                            gameName = ((String) entry.getValue()).toLowerCase();
                        }
                        if (entry.getKey().equals("playerID") && entry.getValue() instanceof Number) {
                            playerID = ((Number) entry.getValue()).intValue();
                        }
                    }
                    if (gameName == null || playerID == null) {
                        // TODO: The following sending message to be updated
                        sendResponseToRequester("Missing required fields for HOSTMATCH");
                        break;
                    }
                    if (!gameName.equals("tic-tac-toe") && !gameName.equals("chess") && !gameName.equals("connect4")) {
                        // TODO: The following sending message to be updated
                        sendResponseToRequester("Invalid game requested: " + gameName);
                        break;
                    }
                    boolean hostSuccess = hostMatch(playerID, gameName);
                    // TODO: The following sending message to be updated
                    sendResponseToRequester(hostSuccess ? "Host match successful" : "Host match failed");
                    break;
                case "UNHOSTMATCH":
                    if (dataMap.containsKey("gameName") && dataMap.containsKey("playerID")) {
                        String gName = (String) dataMap.get("gameName");
                        Object pIDObj = dataMap.get("playerID");
                        if (gName != null && pIDObj instanceof Number) {
                            int pID = ((Number) pIDObj).intValue();
                            gName = gName.toLowerCase();
                            if (!gName.equals("tic-tac-toe") && !gName.equals("chess") && !gName.equals("connect4")) {
                                // TODO: The following sending message to be updated
                                sendResponseToRequester("Invalid game requested: " + gName);
                            } else {
                                boolean unhostSuccess = unhostMatch(pID, gName);
                                // TODO: The following sending message to be updated
                                sendResponseToRequester(unhostSuccess ? "Unhost match successful" : "Unhost match failed");
                            }
                        } else {
                            // TODO: The following sending message to be updated
                            sendResponseToRequester("Invalid data types for UNHOSTMATCH");
                        }
                    } else {
                        // TODO: The following sending message to be updated
                        sendResponseToRequester("Missing required fields for UNHOSTMATCH");
                    }
                    break;

                case "JOINMATCH":
                    if (dataMap.containsKey("gameName") && dataMap.containsKey("playerID") && dataMap.containsKey("hostID")) {
                        String gName = (String) dataMap.get("gameName");
                        // TODO: Will have to check data type here
                        Object pIDObj = dataMap.get("playerID");
                        Object hIDObj = dataMap.get("hostID");
                        if (gName != null && pIDObj instanceof Number && hIDObj instanceof Number) {
                            int pID = ((Number) pIDObj).intValue();
                            int hID = ((Number) hIDObj).intValue();
                            gName = gName.toLowerCase();
                            if (!gName.equals("tic-tac-toe") && !gName.equals("chess") && !gName.equals("connect4")) {
                                sendResponseToRequester("Invalid game requested: " + gName);
                                break;
                            }
                            boolean joinSuccess = joinMatch(pID, hID, gName);
                            // TODO: The following sending message to be updated
                            sendResponseToRequester(joinSuccess ? "Join match successful" : "Join match failed");
                        } else {
                            // TODO: The following sending message to be updated
                            sendResponseToRequester("Invalid data types for JOINMATCH");
                        }
                    } else {
                        // TODO: The following sending message to be updated
                        sendResponseToRequester("Missing required fields for JOINMATCH");
                    }
                    break;
                case "REGISTERCHALLENGE":
                    if (dataMap.containsKey("gameName") && dataMap.containsKey("challengerID") && dataMap.containsKey("challengedID")) {
                        String gName = (String) dataMap.get("gameName");
                        // TODO: Will have to check data type here
                        Object chalIDObj = dataMap.get("challengerID");
                        Object chaldIDObj = dataMap.get("challengedID");
                        if (gName != null && chalIDObj instanceof Number && chaldIDObj instanceof Number) {
                            int chalID = ((Number) chalIDObj).intValue();
                            int chaldID = ((Number) chaldIDObj).intValue();
                            gName = gName.toLowerCase();
                            if (!gName.equals("tic-tac-toe") && !gName.equals("chess") && !gName.equals("connect4")) {
                                // TODO: The following sending message to be updated
                                sendResponseToRequester("Invalid game requested: " + gName);
                                break;
                            }
                            boolean challengeSuccess = registerChallenge(chalID, chaldID, gName);
                            // TODO: The following sending message to be updated
                            sendResponseToRequester(challengeSuccess ? "Challenge registered" : "Challenge registration failed");
                        } else {
                            // TODO: The following sending message to be updated
                            sendResponseToRequester("Invalid data types for REGISTERCHALLENGE");
                        }
                    } else {
                        // TODO: The following sending message to be updated
                        sendResponseToRequester("Missing required fields for REGISTERCHALLENGE");
                    }
                    break;

                case "DEREGISTERCHALLENGE":
                    if (dataMap.containsKey("gameName") && dataMap.containsKey("challengerID") && dataMap.containsKey("challengedID")) {
                        String gName = (String) dataMap.get("gameName");
                        // TODO: Will have to check data type here
                        Object chalIDObj = dataMap.get("challengerID");
                        Object chaldIDObj = dataMap.get("challengedID");
                        if (gName != null && chalIDObj instanceof Number && chaldIDObj instanceof Number) {
                            int chalID = ((Number) chalIDObj).intValue();
                            int chaldID = ((Number) chaldIDObj).intValue();
                            gName = gName.toLowerCase();
                            if (!gName.equals("tic-tac-toe") && !gName.equals("chess") && !gName.equals("connect4")) {
                                // TODO: The following sending message to be updated
                                sendResponseToRequester("Invalid game requested: " + gName);
                                break;
                            }
                            boolean deregisterSuccess = deregisterChallenge(chalID, chaldID, gName);
                            // TODO: The following sending message to be updated
                            sendResponseToRequester(deregisterSuccess ? "Challenge deregistered" : "Challenge deregistration failed");
                        } else {
                            // TODO: The following sending message to be updated
                            sendResponseToRequester("Invalid data types for DEREGISTERCHALLENGE");
                        }
                    } else {
                        // TODO: The following sending message to be updated
                        sendResponseToRequester("Missing required fields for DEREGISTERCHALLENGE");
                    }
                    break;
                case "ACCEPTCHALLENGE":
                    // TODO: Me, Vanja, and Parker will work on this
                    if (dataMap.containsKey("gameName") && dataMap.containsKey("challengerID") && dataMap.containsKey("challengedID")) {
                        String gName = (String) dataMap.get("gameName");
                        Object chalIDObj = dataMap.get("challengerID");
                        Object chaldIDObj = dataMap.get("challengedID");

                        if (gName instanceof String && chalIDObj instanceof Number && chaldIDObj instanceof Number) {
                            int chalID = ((Number) chalIDObj).intValue();
                            int chaldID = ((Number) chaldIDObj).intValue();
                            gName = gName.toLowerCase();

                            if (!gName.equals("tic-tac-toe") && !gName.equals("chess") && !gName.equals("connect4")) {
                                sendResponseToRequester("Invalid game requested: " + gName);
                                break;
                            }

                            boolean acceptSuccess = acceptChallenge(chalID, chaldID, gName);
                            sendResponseToRequester(acceptSuccess ? "Challenge accepted" : "Challenge acceptance failed");
                        } else {
                            sendResponseToRequester("Invalid data types for ACCEPTCHALLENGE");
                        }
                    } else {
                        sendResponseToRequester("Missing required fields for ACCEPTCHALLENGE");
                    }
                    break;

                case "MOVEPIECE":
                    // TODO: Me, Vanja, and Parker will work on this
                    if (dataMap.containsKey("gameName") && dataMap.containsKey("x") && dataMap.containsKey("y")) {
                        Object gameNameObj = dataMap.get("gameName");
                        Object xObj = dataMap.get("x");
                        Object yObj = dataMap.get("y");

                        if (gameNameObj instanceof String && xObj instanceof Number && yObj instanceof Number) {
                            String gameName1 = (String) gameNameObj;
                            int x = ((Number) xObj).intValue();
                            int y = ((Number) yObj).intValue();

                            Map<String, Object> moveResult = movePiece(gameName1, x, y);
                            sendResponseToRequester(moveResult.toString());
                        } else {
                            sendResponseToRequester("Invalid data types for MOVEPIECE");
                        }
                    } else {
                        sendResponseToRequester("Missing required fields for MOVEPIECE");
                    }
                    break;

                case "ADDPLAYER":
                    // TODO: Me, Vanja, and Parker will work on this
                case "REMOVEPLAYER":
                    // TODO: Me, Vanja, and Parker will work on this
                case "FORFEITMATCH":
                    // TODO: Me, Vanja, and Parker will work on this
                case "SENDMESSAGE":
                    // TODO: Me, Vanja, and Parker will work on this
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

    public boolean hostMatch(int playerID, String gameName) {
        // Integrate with the ServerStub or game matchmaking logic here.
        // For now, this is a stub that returns true.
        return true;
    }

    public boolean unhostMatch(int playerID, String gameName) {
        // Integrate with your actual match cancellation logic here.
        // This stub returns true to indicate success.
        return true;
    }

    public boolean requestMatch(int playerID, String gameName) {
        // This is where you integrate your matchmaking logic.
        // For example, you might call a method like:
        // return serverStub.findGame(playerID, gameName) != null;
        return true; // Stub: assume match request is successful
    }

    public boolean joinMatch(int playerID, int hostID, String gameName) {
        // Integrate with your actual match joining logic here.
        // This stub returns true to indicate success.
        return true;
    }

    public boolean findGame(int playerID, String gameName) {
        // Stub: Replace with actual game finding logic.
        return true;
    }

    public boolean registerChallenge(int challengerID, int challengedID, String gameName) {
        // Stub: Integrate actual challenge registration logic here.
        return true;
    }

    public boolean deregisterChallenge(int challengerID, int challengedID, String gameName) {
        // Stub: Integrate actual challenge deregistration logic here.
        return true;
    }

     public Boolean acceptChallenge(int challengerID, int challengedID, String gameName) {
         // Stub: Integrate actual challenge acceptChallenge logic here.
        return true;
     }

     public Map<String, Object> movePiece(String gameName, int x, int y) {
//        return switch (gameName) {
//            case "tic-tac-toe" -> ticTacToeServerController.placePiece(x, y);
//            case "chess" -> chessMatchMaker.placePiece(x, y);
//            case "connect4" -> connect4MatchMaker.placePiece(x, y);
//            default -> null;
         return null;
     };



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
//commit