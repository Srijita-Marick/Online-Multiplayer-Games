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
                sendResponseToRequester("Invalid request: Missing action");
                return;
            }

            String type = json.getString("type");  // Extract request type
            JSONObject dataObject = json.getJSONObject("data"); // Extract data as JSONObject
            Map<String, Object> dataMap = dataObject.toMap(); // Convert JSONObject to Map

            switch (type) {
                // TO DO : REWRITE THE ALGORITHM AND CHANGE CASES TO CAP
                case "LOGIN":
                case "REGISTER":
                case "UPDATEPROFILE":
                case "LBBYFRIENDS":
                case "LBBYWIN":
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
                case "SENDMESSAGE":
                    broadcastMessage(jsonString);
                    break;
                default:
                    sendResponseToRequester("Invalid action: " + type);
            }
        } catch (Exception e) {
            JSONObject errorResponse = new JSONObject();
            errorResponse.put("responseType", "ERROR");
            errorResponse.put("message", "Failed to handle client request: " + e.getMessage());
            sendResponseToRequester(errorResponse.toString());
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

    // Send response to everyone except to the sender (Messaging)
    private void broadcastMessage(String jsonString) {
        for (ClientHandler clientHandler : clientList) {
            try {
                if (!clientHandler.clientName.equals(this.clientName)) {
                    clientHandler.bufferedWriter.write(jsonString);
                    clientHandler.bufferedWriter.newLine();
                    clientHandler.bufferedWriter.flush();
                }
            } catch (IOException e) {
                closeEverything(socket, bufferedReader, bufferedWriter);
            }
        }
    }

    // Send response to everyone (Updating the game state)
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