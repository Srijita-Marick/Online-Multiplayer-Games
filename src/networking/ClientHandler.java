package networking;

import java.io.*;
import java.net.Socket;
import java.rmi.server.ExportException;
import java.util.ArrayList;

import leaderboard.GameStatistics;
import leaderboard.Leaderboard;
import networking.requestMessages.*;
import networking.responseMessages.BooleanResponse;
import networking.responseMessages.ExceptionResponse;
import networking.responseMessages.MatchFoundResponse;
import networking.responseMessages.ObjectResponse;
import profile.ProfileCommunityTab;
import profile.ProfileSettings;
import profile.UserAuthentication;

import static networking.AbstractDatabaseManager.*;

public class ClientHandler implements Runnable {
    private Socket socket;
    private ObjectInputStream bufferedReader;
    private ObjectOutputStream bufferedWriter;
    private ProfileDatabaseManager profileDb;
    private MatchDatabaseManager matchDb;
    private QueueDatabaseManager queueDb;
    private PlatformServerManager manager;
    private Match match;
    private boolean loggedIn;
    protected int clientID;
    private ProfileSettings profileSettings = new ProfileSettings();
    private ProfileCommunityTab communityTab = new ProfileCommunityTab();

    // TODO: Remove this when integrating actual authentication
    static int ID = 0;

    /**
     * ClientHandler constructor
     *
     * @param socket client socket
     * @param manager platform server manager
     * @param matchDb match database manager
     * @param profileDb profile database manager
     * @param queueDb queue database manager
     */
    public ClientHandler(Socket socket, PlatformServerManager manager, MatchDatabaseManager matchDb, ProfileDatabaseManager profileDb, QueueDatabaseManager queueDb) {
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

    /**
     * Concurrent Socket Listener
     */
    @Override
    public void run() {
        Object messageFromClient;

        while (socket.isConnected()) {
            try {
                try {
                    messageFromClient = bufferedReader.readObject();
                    handleRequest(messageFromClient);
                } catch (ClassNotFoundException e) {
                    sendMessage(new ExceptionResponse("Invalid request. Request type was not serializable."));
                    break;
                }
            } catch (IOException e) {
                closeEverything(socket, bufferedReader, bufferedWriter);
                break;
            }
        }
    }

    /**
     * Handle the requests from the client side and send the response over the socket
     *
     * @param message Incoming Request Object
     */
    private void handleRequest(Object message) {
        try {
            if (loggedIn) {
                switch (message) {
                    case FriendRequest m:
                        friendRequest(m);
                        break;
                    case GetFriendRequests m:
                        getFriendRequest(m);
                        break;
                    case AcceptFriendRequest m:
                        acceptFriendRequest(m);
                        break;
                    case DenyFriendRequest m:
                        denyFriendRequest(m);
                        break;
                    case BlockUser m:
                        blockUser(m);
                        break;
                    case UnblockUser m:
                        unblockUser(m);
                        break;
                    case GetBlockedUsers m:
                        getBlockedUsers(m);
                        break;
                    case GetUsername m:
                        getPlayerUsername(m);
                        break;
                    case GetBio m:
                        getBio(m);
                        break;
                    case GetAvatar m:
                        getAvatar(m);
                        break;
                    case GetGameStats m:
                        getGameStat(m);
                        break;
                    case UpdateBio m:
                        updateBio(m);
                        break;
                    case UpdateEmail m:
                        String newEmail = m.newEmail();
                        String verificationCode = m.verificationCodeProvided();
                        if (newEmail != null && verificationCode != null) {
                            boolean emailUpdated = updateEmail(newEmail, verificationCode);
                            sendMessage(new BooleanResponse(emailUpdated));
                        } else {
                            sendMessage(new ExceptionResponse("Invalid update email request. All fields (user ID, new email, and verification code) are required."));
                        }
                        break;
                    case VerifyPasswordChange m:
                        String newPassword = m.newPassword();
                        String retypeNewPassword = m.retypePassword();
                        if (newPassword != null && retypeNewPassword != null) {
                            if (!newPassword.equals(retypeNewPassword)) {
                                sendMessage(new ExceptionResponse("Password update failed: New passwords do not match."));
                            }else{
                                boolean passwordUpdated = verifyPasswordChange(m.code(), clientID, newPassword, retypeNewPassword);
                                sendMessage(new BooleanResponse(passwordUpdated));
                            }
                        } else {
                            sendMessage(new ExceptionResponse("Invalid password update request. All fields are required."));
                        }
                        break;
                    case UpdatePassword m:
                        sendMessage(new BooleanResponse(updatePassword(m.currentPassword(), m.newPassword(), m.retypeNewPassword())));
                        break;
                    case DeleteProfile m:
                        sendMessage(new BooleanResponse(deleteProfile(m.username(), m.currentPassword())));
                        break;

                    case UpdateUsername m:
                        String oldUsername = m.oldUsername();
                        String newUsername = m.newUsername();

                        if (oldUsername != null && newUsername != null && !newUsername.trim().isEmpty()) {
                            boolean success = updateUsername(newUsername);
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
                        int newAvatar = m.newAvatar();
                        boolean updateSuccess = updateAvatar(newAvatar);
                        sendMessage(new BooleanResponse(updateSuccess));
                        break;

                    case RequestLeaderboard m:
                        if (m.game() != null) {
                            Leaderboard leaderboard = new Leaderboard(clientID, m.game(), matchDb, profileDb);
                            sendMessage(new ObjectResponse(leaderboard));
                        } else {
                            sendMessage(new ExceptionResponse("Invalid request: Game is null."));
                        }
                        break;

                    case FindGame m:
                        if (m.game() != null) {
                            boolean success = manager.requestMatch(clientID, m.game());
                            sendMessage(new BooleanResponse(success));
                        } else {
                            sendMessage(new ExceptionResponse("Invalid request: Player ID or game is null."));
                        }
                        break;
                    case LeaveQueue m:
                        sendMessage(new BooleanResponse(manager.leaveQueue(clientID, m.game())));
                        break;

                    case HostMatch m:
                        if (m.game() != null) {
                            manager.hostMatch(m.game(), clientID);
                            sendMessage(new BooleanResponse(true));
                            System.out.println("Match hosted by " + clientID);
                        } else {
                            sendMessage(new ExceptionResponse("Invalid host match request. Missing game."));
                        }
                        break;

                    case UnhostMatch m:
                        if (m.game() != null) {
                            manager.unhostMatch(m.game(), clientID);
                            sendMessage(new BooleanResponse(true));
                        } else {
                            sendMessage(new ExceptionResponse("Invalid unhost match request. Missing player ID or game."));
                        }
                        break;

                    case RequestHosts m:
                        sendMessage(new ObjectResponse(manager.getHosts(m.game())));
                        break;
                    case RequestOnlinePlayers m:
                        sendMessage(new ObjectResponse(manager.getOnlineUsers(clientID)));
                        break;
                    case JoinMatch m:
                        int hostID = getPlayerIDFromUsername(m.hostUsername());
                        if (m.game() != null) {
                            manager.joinMatch(m.game(), clientID, hostID);
                            sendMessage(new BooleanResponse(true));
                            System.out.println("Client " + clientID + " joined a match with " + hostID);
                        } else {
                            sendMessage(new ExceptionResponse("Invalid join match request. Missing required fields."));
                        }
                        break;

                    case RegisterChallenge m:
                        String challengedUsername = m.challengedUsername();
                        int challenged = getPlayerIDFromUsername(challengedUsername);
                        if (challenged != -1 && m.game() != null) {
                            manager.registerChallenge(m.game(), clientID, challenged);
                        } else {
                            sendMessage(new ExceptionResponse("Invalid register challenge request. Missing required fields."));
                        }
                        break;

                    case UnregisterChallenge m:
                        // if (challengerID2 != null && challengedID2 != null && m.game() != null) {
                        manager.deregisterChallenge(m.challenge());
                        sendMessage(new BooleanResponse(true));
//                        } else {
//                            sendMessage("Invalid deregister challenge request. Missing required fields.");
//                        }
                        break;
                    case RequestChallenges m:
                        sendMessage(new ObjectResponse(manager.getChallenges(clientID)));
                        break;

                    case AcceptChallenge m:
                        //if (challengerID3 != null && challengedID3 != null && m.game() != null) {
                        boolean accepted = manager.acceptChallenge(m.challenge());
                        sendMessage(new BooleanResponse(accepted));
//                        } else {
//                            sendMessage("Invalid accept challenge request. Missing required fields.");
//                        }
                        break;

                    case MovePiece m:
                        match.doAction(new GameAction(m, clientID));
                        break;

                    case PlacePiece m:
                        match.doAction(new GameAction(m, clientID));
                        break;

                    case ForfeitMatch m:
                        match.forfeitMatch(clientID);
                        break;

                    case ChatMessage m:
                        match.sendInGameMessage(profileDb.getPlayerUsername(clientID), m.message());
                        break;

                    case LogOut m:
                        manager.removeClientHandler(clientID);
                        clientID = -1;
                        break;

                    default:
                        sendMessage(new ExceptionResponse("Invalid request: " + message));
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
                                sendMessage(new BooleanResponse(true));
                            }
                        } else {
                            sendMessage(new ExceptionResponse("Invalid login request. Username or password cannot be null."));
                        }
                        System.out.println("User " + m.username() + " logged in.");
                        break;

                    // TODO: Every other cases should catch the exception properly like this and return an exception
                    case Signup m:
                        try{
                            sendMessage(new BooleanResponse(userSignup(m.email(), m.password(), m.user(), m.confirmPass())));
                        }
                        catch(Exception e){
                            sendMessage(new ExceptionResponse(e.getMessage()));
                        }
                        break;

                    case VerifySignup m:
                        String email = m.email();
                        String password = m.password();
                        String username = m.user();
                        String confirmPass = m.confirmPass();

                        if (email != null && password != null && username != null && confirmPass != null) {
                            try{
                                boolean registrationSuccess = verifySignup(m.code(), email, password, username, confirmPass);
                                sendMessage(new BooleanResponse(registrationSuccess));
                            }
                            catch(Exception e){
                                sendMessage(new ExceptionResponse(e.getMessage()));
                            }
                        } else {
                            sendMessage(new ExceptionResponse("Invalid registration request. All fields must be provided."));
                        }
                        System.out.println("User " + username + " registered.");
                        break;
                    default:
                        sendMessage(new ExceptionResponse("Not logged in, Please log in first."));
                        break;
                }
            }

        } catch (Exception e) {
           sendMessage(new ExceptionResponse("Failed to handle client request: " + e.getMessage()));
        }
    }

    /**
     * Add players to a match
     *
     * @param match match
     */
    public void setMatch(Match match) {
        this.match = match;
        sendMessage(new MatchFoundResponse());
    }

    private void friendRequest(FriendRequest m){
        if (m.userToFriend() != null) {
            int userToFriend = getPlayerIDFromUsername(m.userToFriend());
            boolean success = communityTab.sendFriendRequest(clientID, userToFriend);
            sendMessage(new BooleanResponse(success));
        }
        else {
            sendMessage(new ExceptionResponse("Invalid friend request: userToFriend cannot be null."));
        }
    }

    private void getFriendRequest(GetFriendRequests m){
        var result = new ArrayList<String>();
        for (int ID : profileDb.getFriendsRequests(clientID)) {
            result.add(profileDb.getPlayerUsername(ID));
        }
        sendMessage(new ObjectResponse(result));
    }

    private void acceptFriendRequest(AcceptFriendRequest m){
        if (m.sender() != null) {
            int friendID = getPlayerIDFromUsername(m.sender());
            try{
                sendMessage(new BooleanResponse(communityTab.acceptFriendRequest(clientID, friendID)));
            }
            catch(Exception e){
                sendMessage(new ExceptionResponse(e.getMessage()));
            }
        }
        else {
            sendMessage(new ExceptionResponse("Invalid friend request: sender cannot be null."));
        }
    }

    private void denyFriendRequest(DenyFriendRequest m){
        if (m.sender() != null) {
            int toDecline = getPlayerIDFromUsername(m.sender());
            try{
                sendMessage(new BooleanResponse(communityTab.declineFriendRequest(clientID, toDecline)));
            }
            catch(Exception e){
                sendMessage(new ExceptionResponse(e.getMessage()));
            }
        }
        else{
            sendMessage(new ExceptionResponse("Invalid friend request: sender cannot be null."));
        }
    }

    private void blockUser(BlockUser m){
        if (m.userToBlock() != null) {
            int toBlock = getPlayerIDFromUsername(m.userToBlock());
            try {
                sendMessage(new BooleanResponse(communityTab.blockUser(clientID, toBlock)));
            }
            catch(Exception e){
                sendMessage(new ExceptionResponse(e.getMessage()));
            }
        }
        else{
            sendMessage(new ExceptionResponse("Invalid block request: userToBlock cannot be null."));
        }
    }

    private void unblockUser(UnblockUser m){
        if (m.userToUnblock() != null) {
            int toUnblock = getPlayerIDFromUsername(m.userToUnblock());
            try {
                sendMessage(new BooleanResponse(communityTab.unBlockUser(clientID, toUnblock)));
            }
            catch(Exception e){
                sendMessage(new ExceptionResponse(e.getMessage()));
            }
        }
        else{
            sendMessage(new ExceptionResponse("Invalid block request: userToUnblock cannot be null."));
        }
    }

    private void getBlockedUsers(GetBlockedUsers m){
        try{
            sendMessage(new ObjectResponse(communityTab.viewBlockedList(clientID)));
        }
        catch (Exception e){
            sendMessage(new ExceptionResponse(e.getMessage()));
        }
    }

    private void getPlayerUsername(GetUsername m){
        try{
            sendMessage(new ObjectResponse(profileDb.getPlayerUsername(clientID)));
        }
        catch (Exception e){
            sendMessage(new ExceptionResponse(e.getMessage()));
        }
    }

    private void getBio(GetBio m){
        try{
            sendMessage(new ObjectResponse(profileDb.getBio(clientID)));
        }
        catch (Exception e){
            sendMessage(new ExceptionResponse(e.getMessage()));
        }
    }

    private void getAvatar(GetAvatar m){
        try{
            sendMessage(new ObjectResponse(profileDb.getAvatar(clientID)));
        }
        catch (Exception e){
            sendMessage(new ExceptionResponse(e.getMessage()));
        }
    }

    private void getGameStat(GetGameStats m){
        try{
            sendMessage(new GameStatistics(clientID, m.game(), matchDb, profileDb));
        }
        catch (Exception e){
            sendMessage(new ExceptionResponse(e.getMessage()));
        }
    }

    /**
     ** Authenticates the user based on username and password.
     * This method calls the authentication methods from UserAuthentication class
     * @param username User entered name
     * @param password User entered password
     * @return true if the user is successfully authenticated and logged in, false otherwise.
     */
    private boolean userLogin(String username, String password) throws Exception {
        try{
            boolean result = UserAuthentication.login(username, password);
            if (result) {
                this.clientID = ProfileDatabaseManager.getPlayerIDFromUsername(username);
                manager.registerLoggedInUser(clientID, this);
                loggedIn = true;
                return true;
            }
        }
        catch(Exception e){
            sendMessage(new ExceptionResponse(e.getMessage()));
        }
        return false;
    }

    /**
     * Start the user registration process. Sends 2FA code to the provided email address.
     * @return Success boolean.
     */
    public boolean userSignup(String email, String password, String user, String confirmPass) {
        try {
            return UserAuthentication.signup(email, password, user, confirmPass);
        }
        catch(Exception e){
            sendMessage(new ExceptionResponse(e.getMessage()));
        }
        return false;
    }

    /**
     * Registers a new user
     * Calls the registration method to register the new user. Does not log the user in.
     * @param email The email of the new user
     * @param password User entered a password
     * @param username User entered a username
     * @param confirmPass User enters password to confirm
     * @return True is signup was successful, otherwise false
     */
    private boolean verifySignup(String code, String email, String password, String username, String confirmPass) {
        try {
            return UserAuthentication.verifySignup(code, username, password, email);
        } catch (Exception e){
            sendMessage(new ExceptionResponse(e.getMessage()));
            return false;
        }
    }

    /**
     * Updated password of the user
     * @param clientID The current userID of the user
     * @param newPassword The new password the user
     * @param retypeNewPassword Retyping the new password of the user
     * @return True when password has been successfully changed in the user profile
     */
    private boolean verifyPasswordChange(String code, int clientID, String newPassword, String retypeNewPassword) {
        // TODO: Verify the user's code
        // TODO: change password here
        if (UserAuthentication.verify2FA(profileDb.getPlayerUsername(clientID), code)){
            try {
                String currentPassword = profileDb.getPlayerPass(clientID);
                return profileSettings.changePassword(clientID, currentPassword, newPassword, retypeNewPassword);
            } catch (Exception e) {
                sendMessage(new ExceptionResponse(e.getMessage()));
            }
        }
        return false;
    }

    /**
     * Delete the profile.
     * @return Success boolean
     */
    // Not sure if we need username or password
    private boolean deleteProfile(String username, String password) {
        // TODO: Delete the profile
        // TODO: Throw exception if the account doesn't exist
        // TODO: Log the user out
        return true;
    }

    /**
     * Update the user profile bio
     * @param m Object
     */
    private void updateBio(UpdateBio m) {
        if (m.bio() != null) {
            try{
                sendMessage(profileSettings.editBio(clientID, m.bio()));
            }
            catch (Exception e){
                sendMessage(new ExceptionResponse(e.getMessage()));
            }
        } else {
            sendMessage(new ExceptionResponse("Invalid update request: bio must not be null."));
        }
    }

    /**
     * Updates the email of the user profile
     * @param newEmail The new email the user
     * @param verificationCodeProvided Verification code sent to the user to authenticate
     * @return True when successfully changed the profile setting of the new email, otherwise false
     */
    private boolean updateEmail(String newEmail, String verificationCodeProvided){
        try {
            return profileSettings.changeEmail(clientID, newEmail, verificationCodeProvided);
        } catch (Exception e){
            sendMessage(new ExceptionResponse(e.getMessage()));
            return false;
        }
    }

    /**
     * Update the password user's
     * @param currentPassword The current password of the user
     * @param newPassword The new password the user
     * @param retypeNewPassword Retyping the new password of the user
     * @return True when password has been successfully changed in the user profile
     */
    private boolean updatePassword(String currentPassword, String newPassword, String retypeNewPassword){
        try{
            return UserAuthentication.forgotPassword(clientID);
        } catch (Exception e){
            sendMessage(new ExceptionResponse(e.getMessage()));
            return false;
        }
    }

    /**
     * Updates the user's username
     * @param newUserName The new UserName of the user
     * @return True when successfully changed the username of the user profile
     */
    private boolean updateUsername(String newUserName) {
        try{
            return profileSettings.editUsername(clientID,newUserName);
        } catch (Exception e){
            sendMessage(new ExceptionResponse(e.getMessage()));
            return false;
        }
    }

    /**
     * Updating the user's Avatar
     * @param newAvatar The new Avatar of the user
     * @return True when avatar has been successfully changed in user profile settign
     */
    private boolean updateAvatar(int newAvatar) {
        try{
            return profileSettings.editAvatar(clientID, String.valueOf(newAvatar));
        } catch (Exception e){
            sendMessage(new ExceptionResponse(e.getMessage()));
            return false;
        }
    }

    /**
     * Sending requests and responses over the socket
     *
     * @param object request/ response objects
     */
    protected void sendMessage(Object object) {
        System.out.println(this + " Sent: " + object);
        try {
            bufferedWriter.writeObject(object);
            bufferedWriter.flush();
        } catch (IOException e) {
            e.printStackTrace();
            closeEverything(socket, bufferedReader, bufferedWriter);
        }
    }

    /**
     * Close the client socket
     *
     * @param socket client socket
     * @param bufferedReader Object Stream Reader
     * @param bufferedWriter Object Stream Writer
     */
    private void closeEverything(Socket socket, ObjectInputStream bufferedReader, ObjectOutputStream bufferedWriter) {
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