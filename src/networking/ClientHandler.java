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

                case "LBBYWIN":
                    processLeaderboardByWins(game);
                    break;
                // other cases...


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
                            sendResponseToRequester(gameFound ? "Game found" : "No game found");
                        } else {
                            sendResponseToRequester("Invalid data types for FINDGAME");
                        }
                    } else {
                        sendResponseToRequester("Missing required fields for FINDGAME");
                    }
                    break;

                case "HOSTMATCH":
                    String gameName = null;
                    Integer playerID = null;
                    for (Map.Entry<String, Object> entry : dataMap.entrySet()) {
                        if (entry.getKey().equals("gameName") && entry.getValue() instanceof String) {
                            gameName = ((String) entry.getValue()).toLowerCase();
                        }
                        if (entry.getKey().equals("playerID") && entry.getValue() instanceof Number) {
                            playerID = ((Number) entry.getValue()).intValue();
                        }
                    }
                    if (gameName == null || playerID == null) {
                        sendResponseToRequester("Missing required fields for HOSTMATCH");
                        break;
                    }
                    if (!gameName.equals("tic-tac-toe") && !gameName.equals("chess") && !gameName.equals("connect4")) {
                        sendResponseToRequester("Invalid game requested: " + gameName);
                        break;
                    }
                    boolean hostSuccess = hostMatch(playerID, gameName);
                    sendResponseToRequester(hostSuccess ? "Host match successful" : "Host match failed");
                    break;

                case "UNHOSTMATCH":
                    if (dataMap.containsKey("gameName") && dataMap.containsKey("playerID")) {
                        String gameName = (String) dataMap.get("gameName");
                        Object playerIDObj = dataMap.get("playerID");
                        if (gameName instanceof String && playerIDObj instanceof Number) {
                            int playerID = ((Number) playerIDObj).intValue();
                            gameName = gameName.toLowerCase();
                            if (!gameName.equals("tic-tac-toe") && !gameName.equals("chess") && !gameName.equals("connect4")) {
                                sendResponseToRequester("Invalid game requested: " + gameName);
                            } else {
                                boolean unhostSuccess = unhostMatch(playerID, gameName);
                                sendResponseToRequester(unhostSuccess ? "Unhost match successful" : "Unhost match failed");
                            }
                        } else {
                            sendResponseToRequester("Invalid data types for UNHOSTMATCH");
                        }
                    } else {
                        sendResponseToRequester("Missing required fields for UNHOSTMATCH");
                    }
                    break;

                case "JOINMATCH":
                    if (dataMap.containsKey("gameName") && dataMap.containsKey("playerID") && dataMap.containsKey("hostID")) {
                        String gameName = (String) dataMap.get("gameName");
                        Object playerIDObj = dataMap.get("playerID");
                        Object hostIDObj = dataMap.get("hostID");
                        if (gameName instanceof String && playerIDObj instanceof Number && hostIDObj instanceof Number) {
                            int playerID = ((Number) playerIDObj).intValue();
                            int hostID = ((Number) hostIDObj).intValue();
                            gameName = gameName.toLowerCase();
                            if (!gameName.equals("tic-tac-toe") && !gameName.equals("chess") && !gameName.equals("connect4")) {
                                sendResponseToRequester("Invalid game requested: " + gameName);
                                break;
                            }
                            boolean joinSuccess = joinMatch(playerID, hostID, gameName);
                            sendResponseToRequester(joinSuccess ? "Join match successful" : "Join match failed");
                        } else {
                            sendResponseToRequester("Invalid data types for JOINMATCH");
                        }
                    } else {
                        sendResponseToRequester("Missing required fields for JOINMATCH");
                    }
                    break;

                case "REGISTERCHALLENGE":
                    if (dataMap.containsKey("gameName") && dataMap.containsKey("challengerID") && dataMap.containsKey("challengedID")) {
                        Object gameNameObj = dataMap.get("gameName");
                        Object challengerIDObj = dataMap.get("challengerID");
                        Object challengedIDObj = dataMap.get("challengedID");
                        if (gameNameObj instanceof String && challengerIDObj instanceof Number && challengedIDObj instanceof Number) {
                            String gameName = ((String) gameNameObj).toLowerCase();
                            int challengerID = ((Number) challengerIDObj).intValue();
                            int challengedID = ((Number) challengedIDObj).intValue();
                            if (!gameName.equals("tic-tac-toe") && !gameName.equals("chess") && !gameName.equals("connect4")) {
                                sendResponseToRequester("Invalid game requested: " + gameName);
                                break;
                            }
                            boolean challengeSuccess = registerChallenge(challengerID, challengedID, gameName);
                            sendResponseToRequester(challengeSuccess ? "Challenge registered" : "Challenge registration failed");
                        } else {
                            sendResponseToRequester("Invalid data types for REGISTERCHALLENGE");
                        }
                    } else {
                        sendResponseToRequester("Missing required fields for REGISTERCHALLENGE");
                    }
                    break;

                case "DEREGISTERCHALLENGE":
                    if (dataMap.containsKey("gameName") && dataMap.containsKey("challengerID") && dataMap.containsKey("challengedID")) {
                        Object gameNameObj = dataMap.get("gameName");
                        Object challengerIDObj = dataMap.get("challengerID");
                        Object challengedIDObj = dataMap.get("challengedID");
                        if (gameNameObj instanceof String && challengerIDObj instanceof Number && challengedIDObj instanceof Number) {
                            String gameName = ((String) gameNameObj).toLowerCase();
                            int challengerID = ((Number) challengerIDObj).intValue();
                            int challengedID = ((Number) challengedIDObj).intValue();
                            if (!gameName.equals("tic-tac-toe") && !gameName.equals("chess") && !gameName.equals("connect4")) {
                                sendResponseToRequester("Invalid game requested: " + gameName);
                                break;
                            }
                            boolean deregisterSuccess = deregisterChallenge(challengerID, challengedID, gameName);
                            sendResponseToRequester(deregisterSuccess ? "Challenge deregistered" : "Challenge deregistration failed");
                        } else {
                            sendResponseToRequester("Invalid data types for DEREGISTERCHALLENGE");
                        }
                    } else {
                        sendResponseToRequester("Missing required fields for DEREGISTERCHALLENGE");
                    }
                    break;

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

    public void hostMatch(String gameName,int playerID) {
        return switch (gameName) {
            case "tic-tac-toe" -> ticTacToeMatchMaker.hostMatch(playerID);
            case "chess" -> chessMatchMaker.hostMatch(playerID);
            case "connect4" -> connect4MatchMaker.hostMatch(playerID);
            default -> null;
        };
    }

    public void unhostMatch(String gameName,int playerID) {
        return switch (gameName) {
            case "tic-tac-toe" -> ticTacToeMatchMaker.unhostMatch(playerID);
            case "chess" -> chessMatchMaker.unhostMatch(playerID);
            case "connect4" -> connect4MatchMaker.unhostMatch(playerID);
            default -> null;
        };
    }

    public GameServerController joinMatch(String gameName,int playerID, int hostID) {
        return switch (gameName) {
            case "tic-tac-toe" -> ticTacToeMatchMaker.joinMatch(playerID, hostID);
            case "chess" -> chessMatchMaker.joinMatch(playerID, hostID);
            case "connect4" -> connect4MatchMaker.joinMatch(playerID, hostID);
            default -> null;
        };
    }

    public GameServerController findGame(int playerID, String gameName) {
        return switch (gameName) {
            case "tic-tac-toe" -> ticTacToeMatchMaker.findMatch(playerID);
            case "chess" -> chessMatchMaker.findMatch(playerID);
            case "connect4" -> connect4MatchMaker.findMatch(playerID);
            default -> null;
        };
    }

    public void registerChallenge(String gameName, int challengerID, int challengedID) {
        return switch (gameName) {
            case "tic-tac-toe" -> ticTacToeMatchMaker.registerChallenge(challengerID, challengedID);
            case "chess" -> chessMatchMaker.registerChallenge(challengerID, challengedID);
            case "connect4" -> connect4MatchMaker.registerChallenge(challengerID, challengedID);
            default -> null;
        };
    }

    public void deregisterChallenge(String gameName, int challengerID, int challengedID) {
        return switch (gameName) {
            case "tic-tac-toe" -> ticTacToeMatchMaker.deregisterChallenge(challengerID, challengedID);
            case "chess" -> chessMatchMaker.deregisterChallenge(challengerID, challengedID);
            case "connect4" -> connect4MatchMaker.deregisterChallenge(challengerID, challengedID);
            default -> null;
        };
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