package networking;

import java.io.*;
import java.net.Socket;
import java.util.ArrayList;
import org.json.JSONObject;
import java.util.Map;

public class ClientHandler implements Runnable {

    public static ArrayList<ClientHandler> clientList = new ArrayList<>();
    private Socket socket;
    private BufferedReader bufferedReader;
    private BufferedWriter bufferedWriter;
    private String clientName;
    private ProfileDatabaseManager profileDbManager;
    private MatchDatabaseManager matchDbManager;
    private QueueDatabaseManager queueDbManager;


    public ClientHandler(Socket socket) {
        try {
            this.socket = socket;
            this.bufferedWriter = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
            this.bufferedReader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            this.clientName = bufferedReader.readLine();
            this.profileDbManager = new ProfileDatabaseManager();
            this.matchDbManager = new MatchDatabaseManager();
            this.queueDbManager = new QueueDatabaseManager();
            clientList.add(this);
            broadcastMessage("SERVER: " + clientName + " has joined the chat!");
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

    public static String convertDataToJson(String requestType, Map<String, Object> data) {
        // Create a new JSON object and record the type of request.
        try{
            JSONObject json = new JSONObject();
            json.put("type", requestType);
            json.put("data", new JSONObject(data));
            return json.toString();
        }
        catch (Exception e){
            e.printStackTrace();
        }
        return null;
    }

    private void handleRequest(String jsonString) {
        try {
            JSONObject json = new JSONObject(jsonString);

            // Ensure the request has an action field
            if (!json.has("type") || !json.has("data")) {
                sendResponse("Invalid request: Missing action");
                return;
            }

            String type = json.getString("type");  // Extract request type
            JSONObject dataObject = json.getJSONObject("data"); // Extract data as JSONObject
            Map<String, Object> dataMap = dataObject.toMap(); // Convert JSONObject to Map

            switch (type) {
                case "LOGIN":
                    if (dataMap.containsKey("username") && dataMap.containsKey("password")) {
                        Object usernameObj = dataMap.get("username");
                        Object passwordObj = dataMap.get("password");
                        if (usernameObj instanceof String && passwordObj instanceof String) {
                            String username = (String) usernameObj;
                            String password = (String) passwordObj;
                            boolean loginSuccess = userLogin(username, password);
                            sendResponse(loginSuccess ? "Login successful" : "Login failed");
                        } else {
                            sendResponse("Invalid data types for login");
                        }
                    } else {
                        sendResponse("Missing required fields for login");
                    }
                    break;
                case "REGISTER":
                    if (dataMap.containsKey("email") && dataMap.containsKey("password") && dataMap.containsKey("username") && dataMap.containsKey("confirmPassword")) {
                        Object emailObj = dataMap.get("email");
                        Object usernameObj = dataMap.get("username");
                        Object passObj = dataMap.get("password");
                        Object confirmPassObj = dataMap.get("confirmPassword");
                        if (emailObj instanceof String && usernameObj instanceof String && passObj instanceof String && confirmPassObj instanceof String) {
                            String email = (String) emailObj;
                            String user = (String) usernameObj;
                            String pass = (String) passObj;
                            String confirmPass = (String) confirmPassObj;
                            boolean registerSuccess = userRegister(email, pass, user, confirmPass);
                            sendResponse(registerSuccess ? "Registration successful" : "Registration failed");
                        } else {
                            sendResponse("Invalid data types for registration");
                        }
                    } else {
                        sendResponse("Missing required fields for registration");
                    }
                    break;
                case "UPDATEPROFILE":
                    if (dataMap.containsKey("username") && dataMap.containsKey("newBio")) {
                        Object usernameObj = dataMap.get("username");
                        Object newBioObj = dataMap.get("newBio");
                        if (usernameObj instanceof String && newBioObj instanceof String) {
                            String username = (String) usernameObj;
                            String newBio = (String) newBioObj;
                            boolean updateSuccess = updateProfile(username, newBio);
                            sendResponse(updateSuccess ? "Profile updated successfully" : "Profile update failed");
                        } else {
                            sendResponse("Invalid data types for updateProfile");
                        }
                    } else {
                        sendResponse("Missing required fields for updateProfile");
                    }
                    break;
                case "HOSTMATCH":
                    if (dataMap.containsKey("gameName") && dataMap.containsKey("playerID")) {
                        Object gameNameObj = dataMap.get("gameName");
                        Object playerIDObj = dataMap.get("playerID");
                        if (gameNameObj instanceof String && playerIDObj instanceof Number) {
                            String gameName = ((String) gameNameObj).toLowerCase();
                            int playerID = ((Number) playerIDObj).intValue();
                            if (!gameName.equals("tic-tac-toe") && !gameName.equals("chess") && !gameName.equals("connect4")) {
                                sendResponse("Invalid game requested: " + gameName);
                                break;
                            }
                            boolean hostSuccess = hostMatch(playerID, gameName);
                            sendResponse(hostSuccess ? "Host match successful" : "Host match failed");
                        } else {
                            sendResponse("Invalid data types for HOSTMATCH");
                        }
                    } else {
                        sendResponse("Missing required fields for HOSTMATCH");
                    }
                    break;
                case "UNHOSTMATCH":
                    if (dataMap.containsKey("gameName") && dataMap.containsKey("playerID")) {
                        Object gameNameObj = dataMap.get("gameName");
                        Object playerIDObj = dataMap.get("playerID");
                        if (gameNameObj instanceof String && playerIDObj instanceof Number) {
                            String gameName = ((String) gameNameObj).toLowerCase();
                            int playerID = ((Number) playerIDObj).intValue();
                            if (!gameName.equals("tic-tac-toe") && !gameName.equals("chess") && !gameName.equals("connect4")) {
                                sendResponse("Invalid game requested: " + gameName);
                                break;
                            }
                            boolean unhostSuccess = unhostMatch(playerID, gameName);
                            sendResponse(unhostSuccess ? "Unhost match successful" : "Unhost match failed");
                        } else {
                            sendResponse("Invalid data types for UNHOSTMATCH");
                        }
                    } else {
                        sendResponse("Missing required fields for UNHOSTMATCH");
                    }
                    break;
                case "JOINMATCH":
                    if (dataMap.containsKey("gameName") && dataMap.containsKey("playerID") && dataMap.containsKey("hostID")) {
                        Object gameNameObj = dataMap.get("gameName");
                        Object playerIDObj = dataMap.get("playerID");
                        Object hostIDObj = dataMap.get("hostID");
                        if (gameNameObj instanceof String && playerIDObj instanceof Number && hostIDObj instanceof Number) {
                            String gameName = ((String) gameNameObj).toLowerCase();
                            int playerID = ((Number) playerIDObj).intValue();
                            int hostID = ((Number) hostIDObj).intValue();
                            if (!gameName.equals("tic-tac-toe") && !gameName.equals("chess") && !gameName.equals("connect4")) {
                                sendResponse("Invalid game requested: " + gameName);
                                break;
                            }
                            boolean joinSuccess = joinMatch(playerID, hostID, gameName);
                            sendResponse(joinSuccess ? "Join match successful" : "Join match failed");
                        } else {
                            sendResponse("Invalid data types for JOINMATCH");
                        }
                    } else {
                        sendResponse("Missing required fields for JOINMATCH");
                    }
                    break;
                default:
                    sendResponse("Invalid action");
                    break;
            }

        } catch (Exception e) {
            JSONObject errorResponse = new JSONObject();
            errorResponse.put("responseType", "ERROR");
            errorResponse.put("message", "Failed to handle client request: " + e.getMessage());
            sendResponse(errorResponse.toString());
        }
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
        // Route the request to the appropriate game module based on gameName.
        // Example: if (gameName.equals("tic-tac-toe")) { return ticTacToeHostMatch(playerID); }
        // For now, return true as a stub.
        return true;
    }

    public boolean unhostMatch(int playerID, String gameName) {
        // Implement logic to cancel a hosted match.
        // For example, remove the host's match entry from your matchmaker.
        return true; // Stub: assume unhost is successful
    }

    public boolean joinMatch(int playerID, int hostID, String gameName) {
        // Implement logic to add the player to the host's match.
        // For example, validate that the host is hosting a match and add the player to that match.
        return true; // Stub: assume join is successful
    }





    private void sendResponse(String message) {
        try {
            bufferedWriter.write(message);
            bufferedWriter.newLine();
            bufferedWriter.flush();
        } catch (IOException e) {
            e.printStackTrace();
            closeEverything(socket, bufferedReader, bufferedWriter);
        }
    }

    private void broadcastMessage(String message) {
        for (ClientHandler clientHandler : clientList) {
            try {
                if (!clientHandler.clientName.equals(this.clientName)) {
                    clientHandler.bufferedWriter.write(message);
                    clientHandler.bufferedWriter.newLine();
                    clientHandler.bufferedWriter.flush();
                }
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
        broadcastMessage("SERVER: " + clientName + "has left the chat!");
    }


    
    public static void main(String[] args) {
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
    }


}