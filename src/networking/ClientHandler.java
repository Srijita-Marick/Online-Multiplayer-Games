package networking;

import java.io.*;
import java.net.Socket;

import leaderboard.Leaderboard;
import match_making.Game;
import networking.requestMessages.*;
import networking.responseMessages.BooleanResponse;
import networking.responseMessages.ExceptionResponse;
import networking.responseMessages.ObjectResponse;

import java.util.ArrayList;

public class ClientHandler implements Runnable {
    private Socket socket;
    private ObjectInputStream bufferedReader;
    private ObjectOutputStream bufferedWriter;
    private ProfileDatabaseManager profileDb;
    private MatchDatabaseManager matchDb;
    private QueueDatabaseManager queueDb;
    private GameServerManager manager;
    private Match match;
    private boolean loggedIn;
    protected int clientID;


    public ClientHandler(Socket socket, GameServerManager manager, MatchDatabaseManager matchDb, ProfileDatabaseManager profileDb, QueueDatabaseManager queueDb) {
        try {
            this.socket = socket;
            this.bufferedWriter = new ObjectOutputStream(socket.getOutputStream());
            this.bufferedReader = new ObjectInputStream(socket.getInputStream());
            this.matchDb = matchDb;
            this.profileDb = profileDb;
            this.queueDb = queueDb;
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
                            sendMessage(new BooleanResponse(updateSuccess));
                        } else {
                            sendMessage(new ExceptionResponse("Invalid update request: username and bio must not be null."));
                        }
                        break;

                    case UpdateEmail m:
                        String userId = m.userId();
                        String newEmail = m.newEmail();
                        String verificationCode = m.verificationCodeProvided();

                        if (userId != null && newEmail != null && verificationCode != null) {
                            boolean emailUpdated = updateEmail(userId, newEmail, verificationCode);
                            sendMessage(new BooleanResponse(emailUpdated));
                        } else {
                            sendMessage(new ExceptionResponse("Invalid update email request. All fields (user ID, new email, and verification code) are required."));
                        }
                        break;


                    case UpdatePassword m:
                        String userIdPw = m.userId();
                        String currentPassword = m.currentPassword();
                        String newPassword = m.newPassword();
                        String retypeNewPassword = m.retypeNewPassword();

                        if (userIdPw != null && currentPassword != null && newPassword != null && retypeNewPassword != null) {
                            if (!newPassword.equals(retypeNewPassword)) {
                                sendMessage(new ExceptionResponse("Password update failed: New passwords do not match."));
                            } else {
                                boolean passwordUpdated = updatePassword(userIdPw, currentPassword, newPassword, retypeNewPassword);
                                sendMessage(new BooleanResponse(passwordUpdated));
                            }
                        } else {
                            sendMessage(new ExceptionResponse("Invalid password update request. All fields are required."));
                        }
                        break;

                    case UpdateUsername m:
                        String userIdUsername = m.userId();
                        String newUsername = m.newUserName();

                        if (userIdUsername != null && newUsername != null && !newUsername.trim().isEmpty()) {
                            boolean success = updateUsername(userIdUsername, newUsername);
                            if (success) {
                                sendMessage(new BooleanResponse(success));
                            } else {
                                sendMessage(new ExceptionResponse("Username update failed. The username might already be taken or invalid."));
                            }
                        } else {
                            sendMessage(new ExceptionResponse("Invalid username update request. User ID and new username are required."));
                        }
                        break;

                    case UpdateAvatar m:
                        userId = m.userId();
                        String newAvatar = m.newAvatar();

                        if (userId != null && newAvatar != null && !newAvatar.trim().isEmpty()) {
                            boolean updateSuccess = updateAvatar(userId, newAvatar);
                            sendMessage(new BooleanResponse(updateSuccess));
                        } else {
                            sendMessage(new ExceptionResponse("Invalid avatar update request. Make sure user ID and new avatar are provided."));
                        }
                        break;


                    case RequestLeaderboard m:
                        Game game = m.game();
                        if (game != null) {
                            Leaderboard leaderboard = new Leaderboard(clientID, game, matchDb, profileDb);
                            sendMessage(new ObjectResponse(leaderboard));
                        } else {
                            sendMessage(new ExceptionResponse("Invalid request: Game is null."));
                        }
                        break;

                    case FindGame m:
                        Integer playerID = m.playerID();
                        game = m.game();
                        if (playerID != null && game != null) {
                            boolean success = manager.requestMatch(playerID, game);
                            sendMessage(new BooleanResponse(success));
                        } else {
                            sendMessage(new ExceptionResponse("Invalid request: Player ID or game is null."));
                        }
                        break;

                    case HostMatch m:
                        Integer hostPlayerID = m.playerID();
                        game = m.game();
                        if (hostPlayerID != null && game != null) {
                            manager.hostMatch(game, hostPlayerID);
                        } else {
                            sendMessage(new ExceptionResponse("Invalid host match request. Missing game or player ID."));
                        }
                        break;

                    case UnhostMatch m:
                        Integer playerID2 = m.playerID();
                        game = m.game();
                        if (playerID2 != null && game != null) {
                            String gameName = game.toString().toLowerCase();
                            manager.unhostMatch(game, playerID2);
                        } else {
                            sendMessage(new ExceptionResponse("Invalid unhost match request. Missing player ID or game."));
                        }
                        break;

                    case JoinMatch m:
                        Integer joiningPlayerID = m.playerID();
                        Integer hostID = m.hostID();
                        Game gameName = m.game();
                        if (joiningPlayerID != null && hostID != null && gameName != null) {
                            manager.joinMatch(gameName, joiningPlayerID, hostID);
                        } else {
                            sendMessage(new ExceptionResponse("Invalid join match request. Missing required fields."));
                        }
                        break;

                    case RegisterChallenge m:
                        Integer challengerID = m.challengerID();
                        Integer challengedID = m.challengedID();
                        game = m.game();
                        if (challengerID != null && challengedID != null && game != null) {
                            manager.registerChallenge(game, challengerID, challengedID);
                        } else {
                            sendMessage(new ExceptionResponse("Invalid register challenge request. Missing required fields."));
                        }
                        break;

                    case DeregisterChallenge m:
                        Integer challengerID2 = m.challengerID();
                        Integer challengedID2 = m.challengedID();
                        game = m.game();
                        if (challengerID2 != null && challengedID2 != null && game != null) {
                            manager.deregisterChallenge(game, challengerID2, challengedID2);
                        } else {
                            sendMessage(new ExceptionResponse("Invalid deregister challenge request. Missing required fields."));
                        }
                        break;

                    case AcceptChallenge m:
                        Integer challengerID3 = m.challengerID();
                        Integer challengedID3 = m.challengedID();
                        game = m.game();
                        if (challengerID3 != null && challengedID3 != null && game != null) {
                            String gameName4 = game.toString().toLowerCase();
                            boolean accepted = manager.acceptChallenge(game, challengerID3, challengedID3);
                            sendMessage(new BooleanResponse(accepted));
                        } else {
                            sendMessage(new ExceptionResponse("Invalid accept challenge request. Missing required fields."));
                        }
                        break;

                    case MovePiece m:
                        if (m.playerID().equals(clientID)) {
                        match.makeMove(m);
                        }
                        break;

                    case PlacePiece m:
                        if (m.playerID().equals(clientID)) {
                            match.makeMove(m);
                        }
                        break;

                    case ForfeitMatch m:
                        match.forfeitMatch(clientID);
                        break;

                    case ChatMessage m:
                        match.sendInGameMessage(clientID, m);
                        break;

                    default:
                        sendMessage(new ObjectResponse("Invalid request: "));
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


    public void setMatch(Match match) {
        this.match = match;
    }


    /**
     ** Authenticates the user based on username and password.
     * This method calls the authentication methods from UserAuthentication class
     * @param username User entered name
     * @param password User entered password
     * @return true if the user is successfully authenticated and logged in, false otherwise.
     */
    public boolean userLogin(String username, String password) {
        // Calls authentication methods for login
        // boolean result = UserAuthentication.login(username, password);
        //TODO: Need to be able to get player ID from username and password
        int userID = 2;
        manager.registerLoggedInUser(userID, this);

        return true;
    }

    /**
     * Registers a new user
     * Calls the registration method to register the new user
     * @param email The email of the new user
     * @param password User entered a password
     * @param user User entered a username
     * @param confirmPass User enters password to confirm
     * @return True is signup was successful, otherwise false
     */
    // TODO: Done, just need merging to integrate
    public boolean userRegister(String email, String password, String user, String confirmPass) {
        // Calls authentication methods for register
        // boolean result = UserAuthentication.signup(String email, String password, String user, String confirmPass)
        return true;
    }


    /**
     *Will try to find a game match based on the player ID
     * @param playerID PlayerID of the player that is requesting the match
     * @param game The game the player plays
     * @return true if successfully found playerID in matching making, otherwise false
     */
    public boolean handleFindGameRequest (Integer playerID, Game game){
        // Call method from match making
        // boolean result = MatchMaking.findMatch(int player1ID, Game game)
        // Return type in match making class is GameServerController, but we're using boolean
        // Need to look into that
        return true;
    }

    /**
     * Update the user profile bio
     * @param username Username of the user
     * @param newBio The new changed Bio of the user
     * @return True when successfully changed the bio of the user profile, otherwise false
     */
    // TODO: Done, just need merging to integrate
    public boolean updateBio(String username, String newBio) {
        // Call the profile update method for update bio
        // boolean result = ProfileSettings.editBio(username, newBio);
        return true;
    }

    /**
     * Updates the email of the user profile
     * @param userId The current userID of the user
     * @param newEmail The new email the user
     * @param verificationCodeProvided Verification code sent to the user to authenticate
     * @return True when successfully changed the profile setting of the new email, otherwise false
     */
    public boolean updateEmail(String userId, String newEmail, String verificationCodeProvided){
        // Call the profile update method for update email
        // boolean result = ProfileSettings.changeEmail(userId, newEmail, verificationCodeProvided);
        return true;
    }

    /**
     * Updated password of the user
     * @param userId The current userID of the user
     * @param currentPassword The current password of the user
     * @param newPassword The new password the user
     * @param retypeNewPassword Retyping the new password of the user
     * @return True when password has been successfully changed in the user profile
     */
    public boolean updatePassword(String userId, String currentPassword, String newPassword, String retypeNewPassword){
        // Call the profile update method for update password
        // boolean result = ProfileSettings.changePassword(userId, currentPassword, newPassword, retypeNewPassword);
        return true;
    }

    /**
     * Updates the username of the user
     * @param userId The current userID
     * @param newUserName The new UserName of the user
     * @return True when successfully changed the username of the user profile
     */
    public boolean updateUsername(String userId, String newUserName){
        // Call the profile update method for update username
        // boolean result = ProfileSettings.editUsername(userId, newUserName);
        return true;
    }

    /**
     * Updating the user Avatar
     * @param userId The current userID
     * @param newAvatar The new Avatar of the user
     * @return True when avatar has been successfully changed in user profile settign
     */
    public boolean updateAvatar(String userId, String newAvatar){
        // Call the profile update method for update avatar
        // boolean result = ProfileSettings.editAvatar(userId, newAvatar);
        return true;
    }


    // Send response to the requester only
    protected void sendMessage(Object object) {
        try {
            bufferedWriter.writeObject(object);
            bufferedWriter.flush();
        } catch (IOException e) {
            e.printStackTrace();
            closeEverything(socket, bufferedReader, bufferedWriter);
        }
    }

    public void closeEverything(Socket socket, ObjectInputStream bufferedReader, ObjectOutputStream bufferedWriter) {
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
}