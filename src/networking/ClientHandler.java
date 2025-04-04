package networking;

import java.io.*;
import java.net.Socket;

import leaderboard.GameStatistics;
import leaderboard.Leaderboard;
import match_making.Game;
import networking.requestMessages.*;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Map;

public class ClientHandler implements Runnable {

    private Socket socket;
    private BufferedReader bufferedReader;
    private BufferedWriter bufferedWriter;
    private ProfileDatabaseManager profileDbManager;
    private MatchDatabaseManager matchDbManager;
    private QueueDatabaseManager queueDbManager;
    private GameServerManager manager;
    private Match match;
    private boolean loggedIn;
    protected int clientID;


    public ClientHandler(Socket socket, GameServerManager manager) {
        try {
            this.socket = socket;
            this.bufferedWriter = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
            this.bufferedReader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            this.profileDbManager = new ProfileDatabaseManager();
            this.matchDbManager = new MatchDatabaseManager();
            this.queueDbManager = new QueueDatabaseManager();
            this.manager = manager;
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
                    case UpdateBio m:
                        String username = m.username();
                        String bio = m.bio();

                        if (username != null) {
                            boolean updateSuccess = updateBio(username, bio);
                            sendMessage(updateSuccess ? "Profile bio updated successfully." : "Failed to update profile bio.");
                        } else {
                            sendMessage("Invalid update request: username and bio must not be null.");
                        }
                        break;

                    case UpdateEmail m:
                        String userId = m.userId();
                        String newEmail = m.newEmail();
                        String verificationCode = m.verificationCodeProvided();

                        if (userId != null && newEmail != null && verificationCode != null) {
                            // You might want to validate the email format and check the code here
                            boolean emailUpdated = updateEmail(userId, newEmail, verificationCode);
                            sendMessage(emailUpdated ? "Email updated successfully." : "Failed to update email. Invalid verification or other error.");
                        } else {
                            sendMessage("Invalid update email request. All fields (user ID, new email, and verification code) are required.");
                        }
                        break;


                    case UpdatePassword m:
                        String userIdPw = m.userId();
                        String currentPassword = m.currentPassword();
                        String newPassword = m.newPassword();
                        String retypeNewPassword = m.retypeNewPassword();

                        if (userIdPw != null && currentPassword != null && newPassword != null && retypeNewPassword != null) {
                            if (!newPassword.equals(retypeNewPassword)) {
                                sendMessage("Password update failed: New passwords do not match.");
                            } else if (newPassword.length() < 6) {
                                sendMessage("Password update failed: New password must be at least 6 characters long.");
                            } else {
                                boolean passwordUpdated = updatePassword(userIdPw, currentPassword, newPassword, retypeNewPassword);
                                sendMessage(passwordUpdated ? "Password updated successfully." : "Password update failed: Incorrect current password or other error.");
                            }
                        } else {
                            sendMessage("Invalid password update request. All fields are required.");
                        }
                        break;

                    case UpdateUsername m:
                        String userIdUsername = m.userId();
                        String newUsername = m.newUserName();

                        if (userIdUsername != null && newUsername != null && !newUsername.trim().isEmpty()) {
                            boolean success = updateUsername(userIdUsername, newUsername);
                            if (success) {
                                sendMessage("Username updated successfully.");
                            } else {
                                sendMessage("Username update failed. The username might already be taken or invalid.");
                            }
                        } else {
                            sendMessage("Invalid username update request. User ID and new username are required.");
                        }
                        break;

                    case UpdateAvatar m:
                        userId = m.userId();
                        String newAvatar = m.newAvatar();

                        if (userId != null && newAvatar != null && !newAvatar.trim().isEmpty()) {
                            boolean updateSuccess = updateAvatar(userId, newAvatar);
                            sendMessage(updateSuccess ? "Avatar updated successfully." : "Failed to update avatar.");
                        } else {
                            sendMessage("Invalid avatar update request. Make sure user ID and new avatar are provided.");
                        }
                        break;


                    case RequestLeaderboard m:
                        Game game = m.game();
                        if (game != null) {
                            MatchDatabaseManager matchDb = new MatchDatabaseManager();
                            ProfileDatabaseManager profileDb = new ProfileDatabaseManager();

                            Leaderboard leaderboard = new Leaderboard(clientID, game, matchDb, profileDb);
                            ArrayList<GameStatistics> sortedStats = leaderboard.getSortedByWins(true); // Example sorting
                            ArrayList<GameStatistics> filteredStats = leaderboard.getFilteredByFriends(); // Example filtering

                            String sortedResponse = formatLeaderboardData(sortedStats);
                            String filteredResponse = formatLeaderboardData(filteredStats);
                            sendMessage("Sorted by Wins: " + sortedResponse);
                            sendMessage("Filtered by Friends: " + filteredResponse);
                        } else {
                            sendMessage("Invalid request: Game is null.");
                        }
                        break;

                    case FindGame m:
                        Integer playerID = m.playerID();
                        game = m.game();
                        if (playerID != null && game != null) {
                            boolean success = manager.requestMatch(playerID, game);
                            sendMessage(success ? "Game found for player " + playerID : "No game found for player " + playerID);
                        } else {
                            sendMessage("Invalid request: Player ID or game is null.");
                        }
                        break;

                    case HostMatch m:
                        Integer hostPlayerID = m.playerID();
                        Object gameObj = m.game();
                        if (hostPlayerID != null && gameObj != null) {
                            String gameName = gameObj.toString().toLowerCase();
                            manager.hostMatch(gameName, hostPlayerID);
                        } else {
                            sendMessage("Invalid host match request. Missing game or player ID.");
                        }
                        break;

                    case UnhostMatch m:
                        Integer playerID2 = m.playerID();
                        Object gameObj2 = m.game();
                        if (playerID2 != null && gameObj2 != null) {
                            String gameName = gameObj2.toString().toLowerCase();
                            manager.unhostMatch(gameName, playerID2);
                        } else {
                            sendMessage("Invalid unhost match request. Missing player ID or game.");
                        }
                        break;

                    case JoinMatch m:
                        Integer joiningPlayerID = m.playerID();
                        Integer hostID = m.hostID();
                        String gameName = m.game().toLowerCase();
                        if (joiningPlayerID != null && hostID != null && gameName != null && !gameName.isEmpty()) {
                            manager.joinMatch(gameName, joiningPlayerID, hostID);
                        } else {
                            sendMessage("Invalid join match request. Missing required fields.");
                        }
                        break;

                    case RegisterChallenge m:
                        Integer challengerID = m.challengerID();
                        Integer challengedID = m.challengedID();
                        Object gameObj4 = m.game();
                        if (challengerID != null && challengedID != null && gameObj4 != null) {
                            String gameName2 = gameObj4.toString().toLowerCase();
                            manager.registerChallenge(gameName2, challengerID, challengedID);
                            sendMessage("Challenge registered successfully");
                        } else {
                            sendMessage("Invalid register challenge request. Missing required fields.");
                        }
                        break;

                    case DeregisterChallenge m:
                        Integer challengerID2 = m.challengerID();
                        Integer challengedID2 = m.challengedID();
                        Object gameObj5 = m.game();
                        if (challengerID2 != null && challengedID2 != null && gameObj5 != null) {
                            String gameName3 = gameObj5.toString().toLowerCase();
                            manager.deregisterChallenge(gameName3, challengerID2, challengedID2);
                            sendMessage("Challenge deregistered successfully");
                        } else {
                            sendMessage("Invalid deregister challenge request. Missing required fields.");
                        }
                        break;


                    case AcceptChallenge m:
                        Integer challengerID3 = m.challengerID();
                        Integer challengedID3 = m.challengedID();
                        Object gameObj6 = m.game();
                        if (challengerID3 != null && challengedID3 != null && gameObj6 != null) {
                            String gameName4 = gameObj6.toString().toLowerCase();
                            boolean accepted = manager.acceptChallenge(gameName4, challengerID3, challengedID3);
                            sendMessage(accepted ? "Challenge accepted, match starting" : "Failed to accept challenge");
                        } else {
                            sendMessage("Invalid accept challenge request. Missing required fields.");
                        }
                        break;


                    case MovePiece m:
                        match.makeMove(clientID, (long[]) msg.dataMap().get("Move"));
                        break;

                    case PlacePiece m:

                    case ForfeitMatch m:
                        match.forfeitMatch(clientID);

                    case ChatMessage m:
                        match.sendInGameMessage(clientID, (String) msg.dataMap().get("Message"));
                        break;

                    default:
                        sendMessage("Invalid action: " + msg.type());
                        break;
                }
            }
            else {
                switch (message) {
                    case LogIn m:
                        String loginUsername = m.username();
                        String loginPassword = m.password();

                        if (loginUsername != null && loginPassword != null) {
                            boolean loginSuccess = userLogin(loginUsername, loginPassword);
                            if (loginSuccess) {
                                loggedIn = true;
                            }
                            sendMessage(loginSuccess ? "Login successful" : "Login failed");
                        } else {
                            sendMessage("Invalid login request. Username or password cannot be null.");
                        }
                        break;

                    case Register m:
                        String email = m.email();
                        String password = m.password();
                        String username = m.user();
                        String confirmPass = m.confirmPass();

                        if (email != null && password != null && username != null && confirmPass != null) {
                            if (!password.equals(confirmPass)) {
                                sendMessage("Registration failed: Passwords do not match.");
                            } else {
                                boolean registrationSuccess = userRegister(email, password, username, confirmPass);
                                sendMessage(registrationSuccess ? "Registration successful" : "Registration failed");
                            }
                        } else {
                            sendMessage("Invalid registration request. All fields must be provided.");
                        }
                        break;
                    default:
                        sendMessage("Not logged in, Please log in first.");
                        break;
                }
            }

        } catch (Exception e) {
           sendMessage("Failed to handle client request: " + e.getMessage());
        }
    }

    private String formatLeaderboardData(ArrayList<GameStatistics> stats) {
        StringBuilder builder = new StringBuilder();
        for (GameStatistics stat : stats) {
            builder.append("Player ID: ").append(stat.getAccountID())
                    .append(", Wins: ").append(stat.getWins())
                    .append(", ELO: ").append(stat.getELO())
                    .append(", Win Rate: ").append(stat.getWinRate())
                    .append("\n");
        }
        return builder.toString();
    }


    public void setMatch(Match match) {
        this.match = match;
    }

    public boolean userLogin(String username, String password) {
        // Calls authentication methods for login
        // boolean result = UserAuthentication.login(username, password);
        //TODO: Need to be able to get player ID from username and password
        int userID = 2;
        manager.registerLoggedInUser(userID, this);

        return true;
    }

    public boolean userRegister(String email, String password, String user, String confirmPass) {
        // Calls authentication methods for register
        // boolean result = UserAuthentication.signup(String email, String password, String user, String confirmPass)
        return true;
    }

    public boolean handleLeaderboardRequest (Game game){
        // Call method from leader board
        // Data type is meant to be Leaderboard
        // Parameters change too
        // use this constructor  public Leaderboard(int accountID, Game game, DatabaseManager db)
        return true;
    }

    public boolean handleFindGameRequest (Integer playerID, Game game){
        // Call method from match making
        // boolean result = MatchMaking.findMatch(int player1ID, Game game)
        // Return type in match making class is GameServerController, but we're using boolean
        // Need to look into that
        return true;
    }

//    public boolean userRegister(Map<String, Object> dataMap) {
//        if (dataMap.containsKey("email") && dataMap.containsKey("password") && dataMap.containsKey("username") && dataMap.containsKey("confirmPass")) {
//            String email = (String) dataMap.get("email");
//            String user = (String) dataMap.get("username");
//            String pass = (String) dataMap.get("password");
//            String confirmPass = (String) dataMap.get("confirmPass");
//
//            if (email != null && user != null && pass != null && confirmPass != null) {
//                // TODO: Do registration here
//                boolean registerSuccess = true;
//                sendMessage(registerSuccess ? "Registration successful" : "Registration failed");
//            } else {
//                sendMessage("Invalid data types for registration");
//            }
//        } else {
//            sendMessage("Missing required fields for registration");
//        }
//        return true;
//    }

    public boolean updateBio(String username, String newBio) {
        // Call the profile update method, e.g., ProfileSettings.editBio(username, newBio);
        //return true; // Stub: assume profile update is successful
        return true;
    }

    public boolean updateEmail(String userId, String newEmail, String verificationCodeProvided){

        return true;
    }

    public boolean updatePassword(String userId, String currentPassword, String newPassword, String retypeNewPassword){

        return true;
    }


    public boolean updateUsername(String userId, String newUserName){

        return true;
    }

    public boolean updateAvatar(String userId, String newAvatar){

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