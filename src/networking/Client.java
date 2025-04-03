package networking;
import leaderboard.Leaderboard;
import match_making.Game;
import match_making.MatchChallenge;
import networking.requestMessages.*;
import networking.responseMessages.BooleanResponse;
import networking.responseMessages.ChatMessageResponse;
import networking.responseMessages.GameStateResponse;
import networking.responseMessages.ObjectResponse;
import networking.server_events.ChatMessageEvent;
import networking.server_events.GameStateEvent;
import networking.server_events.ServerEventListener;

import java.io.*;
import java.net.Socket;
import java.util.ArrayList;
import java.util.EventObject;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class Client {
    private Socket socket;
    private ObjectInputStream bufferedReader;
    private ObjectOutputStream bufferedWriter;
    private BlockingQueue<Object> responseQueue = new LinkedBlockingQueue<>();
    private ArrayList<ServerEventListener> eventListeners = new ArrayList<>();
    EventObject event;

    /**
     * Constructor a client socket
     *
     * @param socket client socket
     */
    public Client(Socket socket) {
        try{
            this.socket = socket;
            this.bufferedWriter = new ObjectOutputStream(socket.getOutputStream());
            this.bufferedReader = new ObjectInputStream(socket.getInputStream());
        }
        catch (IOException e) {
            closeEverything(socket, bufferedReader, bufferedWriter);
        }
    }

    /**
     * Add a listener to an array list of ServerEventListener
     *
     * @param listener an instance of ServerEventListener
     */
    public void addEventListener(ServerEventListener listener) {
        this.eventListeners.add(listener);
    }

    /**
     * Send object message over the socket to the server side
     *
     * @param message object to be sent over the socket
     */
    private void sendMessage(Object message) {
        try {
            if (socket.isConnected()) {
                bufferedWriter.writeObject(message);
                bufferedWriter.flush();
            }
        }
        catch (IOException e){
            closeEverything(socket, bufferedReader, bufferedWriter);
        }
    }

    /**
     * Listen for the responses from the sever through the socket
     */
    private void listenForMessages() {
        new Thread(new Runnable() {
            @Override
            public void run() {
                while (socket.isConnected()) {
                    try{
                        Object message;
                        while ((message = bufferedReader.readObject()) != null) {
                            analyzeMessage(message);
                        }
                    }
                    catch (IOException | ClassNotFoundException e) {
                        closeEverything(socket, bufferedReader, bufferedWriter);
                    }
                }
            }
        }).start();
    }

    /**
     * Close the client socket
     *
     * @param socket client socket
     * @param bufferedReader Object input reader
     * @param bufferedWriter Object output writer
     */
    public void closeEverything(Socket socket, ObjectInputStream bufferedReader, ObjectOutputStream bufferedWriter) {
        try {
            if(bufferedWriter != null) {
                bufferedWriter.close();
            }
            if(bufferedReader != null) {
                bufferedReader.close();
            }
            if(socket != null){
                socket.close();
            }
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Analyze message according to the response type, followed by appropriate actions
     *
     * @param message Object received from the server as a response
     */
    public void analyzeMessage(Object message) {
        switch (message){
            case ChatMessageResponse m:
                event = new ChatMessageEvent(this, m.message());
                for (var listener : eventListeners) {
                    listener.chatMessageReceived((ChatMessageEvent) event);
                }
                break;
            case GameStateResponse m:
                event = new GameStateEvent(this, m.pieces());
                for (var listener : eventListeners) {
                    listener.gameStateChanged((GameStateEvent) event);
                }
                break;
            default:
                responseQueue.add(message);
                break;
        }
    }

    // THE FOLLOWING FUNCTIONS ARE TO BE CALLED BY GUI

    /**
     * User requests to log into the game system
     *
     * @param username Username
     * @param password Password
     * @return boolean value whether the request is successful or not
     */
    public boolean userLogin(String username, String password){
        LogIn logIn = new LogIn(username, password);
        sendMessage(logIn);
        BooleanResponse booleanResponse;
        try {
            booleanResponse = (BooleanResponse) responseQueue.take();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return booleanResponse.bool();
    }

    /**
     * User requests to log out of the game
     */
    // TODO: Need to confirm with Profile team
    public void LogOut(){
        LogOut logOut = new LogOut();
        sendMessage(logOut);
    }

    /**
     * User wants to create a new account in the database
     *
     * @param email Email
     * @param password Password
     * @param user Username
     * @param confirmPass Confirmed Password
     * @return boolean value whether the request is successful or not
     */
    public boolean userRegister(String email, String password, String user, String confirmPass){
        Register register = new Register(email, password, user, confirmPass);
        sendMessage(register);
        BooleanResponse booleanResponse;
        try {
            booleanResponse = (BooleanResponse) responseQueue.take();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return booleanResponse.bool();
    }

    /**
     * User wants to delete the current account from the whole system
     *
     * @param userId User ID
     * @param currentPassword Current Password to verify
     * @return boolean value whether the request is successful or not
     */
    public boolean deleteProfile(String userId, String currentPassword){
        DeleteProfile deleteProfile = new DeleteProfile(userId, currentPassword);
        sendMessage(deleteProfile);
        BooleanResponse booleanResponse;
        try {
            booleanResponse = (BooleanResponse) responseQueue.take();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return booleanResponse.bool();
    }

    /**
     * User requests to update the bio of the profile
     *
     * @param user Username
     * @param newBio New bio to be updated
     * @return boolean value whether the request is successful or not
     */
    public boolean updateBio(String user, String newBio){
        UpdateBio updateBio = new UpdateBio(user, newBio);
        sendMessage(updateBio);
        BooleanResponse booleanResponse;
        try {
            booleanResponse = (BooleanResponse) responseQueue.take();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return booleanResponse.bool();
    }

    /**
     * User wants to update its username
     *
     * @param userId UserID
     * @param newUserName New Username
     * @return boolean value whether the request is successful or not
     */
    public boolean updateUsername(String userId, String newUserName){
        UpdateUsername updateUsername = new UpdateUsername(userId, newUserName);
        sendMessage(updateUsername);
        BooleanResponse booleanResponse;
        try {
            booleanResponse = (BooleanResponse) responseQueue.take();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return booleanResponse.bool();
    }

    /**
     * User wants to update the password
     *
     * @param userId UserID
     * @param currentPassword CurrentPassword
     * @param newPassword New Password
     * @param retypeNewPassword Confirmed New Password
     * @return boolean value whether the request is successful or not
     */
    public boolean updatePassword(String userId, String currentPassword, String newPassword, String retypeNewPassword){
        UpdatePassword updatePassword = new UpdatePassword(userId, currentPassword, newPassword, retypeNewPassword);
        sendMessage(updatePassword);
        BooleanResponse booleanResponse;
        try {
            booleanResponse = (BooleanResponse) responseQueue.take();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return booleanResponse.bool();
    }

    /**
     * User wants to update its email
     *
     * @param userId UserID
     * @param newEmail New Email
     * @param verificationCodeProvided 2-Factor Authentication
     * @return boolean value whether the request is successful or not
     */
    public boolean updateEmail(String userId, String newEmail, String verificationCodeProvided){
        UpdateEmail updateEmail = new UpdateEmail(userId, newEmail, verificationCodeProvided);
        sendMessage(updateEmail);
        BooleanResponse booleanResponse;
        try {
            booleanResponse = (BooleanResponse) responseQueue.take();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return booleanResponse.bool();
    }

    /**
     * User wants to update its avatar
     *
     * @param userId User ID
     * @param newAvatar New Avatar
     * @return boolean value whether the request is successful or not
     */
    public boolean updateAvatar(String userId, String newAvatar){
        UpdateAvatar updateAvatar = new UpdateAvatar(userId, newAvatar);
        sendMessage(updateAvatar);
        BooleanResponse booleanResponse;
        try {
            booleanResponse = (BooleanResponse) responseQueue.take();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return booleanResponse.bool();
    }

    /**
     * User wants to find a game to play in the system
     *
     * @param playerID Player ID
     * @param game Game Name
     * @return boolean value whether the request is successful or not
     */
    public boolean findGame(int playerID, Game game){
        switch (game) {
            case Game.TicTacToe -> {
                FindGame findGame = new FindGame(playerID, Game.TicTacToe);
                sendMessage(findGame);
            }
            case Game.Chess -> {
                FindGame findGame = new FindGame(playerID, Game.Chess);
                sendMessage(findGame);
            }
            case Game.ConnectFour -> {
                FindGame findGame = new FindGame(playerID, Game.ConnectFour);
                sendMessage(findGame);
            }
            default -> throw new IllegalStateException("Unexpected value: " + game);
        }
        BooleanResponse booleanResponse;
        try {
            booleanResponse = (BooleanResponse) responseQueue.take();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return booleanResponse.bool();
    }

    /**
     * User wants to host a match in the system
     *
     * @param playerID Player ID
     * @param game Game Name
     */
    // TODO: void might be changed into boolean
    public void hostMatch(int playerID, Game game){
        switch (game) {
            case Game.TicTacToe -> {
                HostMatch hostMatch = new HostMatch(playerID, Game.TicTacToe);
                sendMessage(hostMatch);
            }
            case Game.Chess -> {
                HostMatch hostMatch = new HostMatch(playerID, Game.Chess);
                sendMessage(hostMatch);
            }
            case Game.ConnectFour -> {
                HostMatch hostMatch = new HostMatch(playerID, Game.ConnectFour);
                sendMessage(hostMatch);
            }
            default -> throw new IllegalStateException("Unexpected value: " + game);
        }
    }

    /**
     * User wants to unhost a match
     *
     * @param playerID Player ID
     * @param game Game Name
     */
    // TODO: void might be changed into boolean
    public void unhostMatch(int playerID, Game game){
        switch (game) {
            case Game.TicTacToe -> {
                UnhostMatch unhostMatch = new UnhostMatch(playerID, Game.TicTacToe);
                sendMessage(unhostMatch);
            }
            case Game.Chess -> {
                UnhostMatch unhostMatch = new UnhostMatch(playerID, Game.Chess);
                sendMessage(unhostMatch);
            }
            case Game.ConnectFour -> {
                UnhostMatch unhostMatch = new UnhostMatch(playerID, Game.ConnectFour);
                sendMessage(unhostMatch);
            }
            default -> throw new IllegalStateException("Unexpected value: " + game);
        }
    }

    /**
     * User wants to join a game in the current system
     *
     * @param playerID Player ID
     * @param hostID Host ID
     * @param game Game Name
     */
    // TODO: void might be changed into boolean
    public void joinMatch(int playerID, int hostID, Game game){
        switch (game) {
            case Game.TicTacToe -> {
                JoinMatch joinMatch = new JoinMatch(playerID, hostID);
                sendMessage(joinMatch);
            }
            case Game.Chess -> {
                JoinMatch joinMatch = new JoinMatch(playerID, hostID);
                sendMessage(joinMatch);
            }
            case Game.ConnectFour -> {
                JoinMatch joinMatch = new JoinMatch(playerID, hostID);
                sendMessage(joinMatch);
            }
            default -> throw new IllegalStateException("Unexpected value: " + game);
        }
    }

    /**
     * User wants to accept a challenge
     *
     * @param game Game Name
     * @param challengerID Challenger ID
     * @param challengedID Challenged ID
     * @return boolean value whether the request is successful or not
     */
    public boolean acceptChallenge(Game game, int challengerID, int challengedID) {
        switch (game) {
            // TODO: acceptChallenge might have game as a new parameter
            case Game.TicTacToe -> {
                AcceptChallenge acceptChallenge = new AcceptChallenge(challengerID, challengedID);
                sendMessage(acceptChallenge);
            }
            case Game.Chess -> {
                AcceptChallenge acceptChallenge = new AcceptChallenge(challengerID, challengedID);
                sendMessage(acceptChallenge);
            }
            case Game.ConnectFour -> {
                AcceptChallenge acceptChallenge = new AcceptChallenge(challengerID, challengedID);
                sendMessage(acceptChallenge);
            }
            default -> throw new IllegalStateException("Unexpected value: " + game);
        }
        BooleanResponse booleanResponse;
        try {
            booleanResponse = (BooleanResponse) responseQueue.take();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return booleanResponse.bool();
    }

    /**
     * User wants to request a leaderboard
     *
     * @param game Game Name
     * @return a Leaderboard object
     */
    public Leaderboard requestLeaderboard(Game game) {
        switch (game) {
            case Game.TicTacToe -> {
                RequestLeaderboard requestLeaderboard = new RequestLeaderboard(Game.TicTacToe);
                sendMessage(requestLeaderboard);

                ObjectResponse objectResponse;
                try {
                    objectResponse = (ObjectResponse) responseQueue.take();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                return (Leaderboard) objectResponse.data();
            }
            case Game.Chess -> {
                RequestLeaderboard requestLeaderboard = new RequestLeaderboard(Game.Chess);
                sendMessage(requestLeaderboard);

                ObjectResponse objectResponse;
                try {
                    objectResponse = (ObjectResponse) responseQueue.take();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                return (Leaderboard) objectResponse.data();
            }
            case Game.ConnectFour -> {
                RequestLeaderboard requestLeaderboard = new RequestLeaderboard(Game.ConnectFour);
                sendMessage(requestLeaderboard);

                ObjectResponse objectResponse;
                try {
                    objectResponse = (ObjectResponse) responseQueue.take();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                return (Leaderboard) objectResponse.data();
            }
            default -> throw new IllegalStateException("Unexpected value: " + game);
        }
    }

    /**
     * User sends a chat message to other players
     *
     * @param playerID Player ID
     * @param message Chat Message Content
     */
    public void chatMessage(int playerID, String message){
        ChatMessage chatMessage =  new ChatMessage(playerID, message);
        sendMessage(chatMessage);
    }

    /**
     * User wants to deregister from a challenge
     *
     * @param game Game Name
     * @param matchChallenge Match that the user wants to challenge
     * @return boolean value whether the request is successful or not
     */
    public boolean registerChallenge(Game game, MatchChallenge matchChallenge) {
        switch (game) {
            // TODO: acceptChallenge might have game as a new parameter
            case Game.TicTacToe -> {
                RegisterChallenge registerChallenge = new RegisterChallenge(matchChallenge);
                sendMessage(registerChallenge);
            }
            case Game.Chess -> {
                RegisterChallenge registerChallenge = new RegisterChallenge(matchChallenge);
                sendMessage(registerChallenge);
            }
            case Game.ConnectFour -> {
                RegisterChallenge registerChallenge = new RegisterChallenge(matchChallenge);
                sendMessage(registerChallenge);
            }
            default -> throw new IllegalStateException("Unexpected value: " + game);
        }
        BooleanResponse booleanResponse;
        try {
            booleanResponse = (BooleanResponse) responseQueue.take();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return booleanResponse.bool();
    }

    /**
     * User wants to deregister from a challenge
     *
     * @param game Game Name
     * @param challengerID Challenger ID
     * @param challengedID Challenged ID
     * @return boolean value whether the request is successful or not
     */
    public boolean deregisterChallenge(Game game, int challengerID, int challengedID) {
        switch (game) {
            // TODO: acceptChallenge might have game as a new parameter
            case Game.TicTacToe -> {
                DeregisterChallenge deregisterChallenge = new DeregisterChallenge(challengerID, challengedID);
                sendMessage(deregisterChallenge);
            }
            case Game.Chess -> {
                DeregisterChallenge deregisterChallenge = new DeregisterChallenge(challengerID, challengedID);
                sendMessage(deregisterChallenge);
            }
            case Game.ConnectFour -> {
                DeregisterChallenge deregisterChallenge = new DeregisterChallenge(challengerID, challengedID);
                sendMessage(deregisterChallenge);
            }
            default -> throw new IllegalStateException("Unexpected value: " + game);
        }
        BooleanResponse booleanResponse;
        try {
            booleanResponse = (BooleanResponse) responseQueue.take();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return booleanResponse.bool();
    }

    /**
     * User wants to forfeit a match
     *
     * @param playerID Player ID
     * @return boolean value whether the request is successful or not
     */
    public boolean forfeitMatch(int playerID){
        ForfeitMatch forfeitMatch = new ForfeitMatch(playerID);
        sendMessage(forfeitMatch);
        BooleanResponse booleanResponse;
        try {
            booleanResponse = (BooleanResponse) responseQueue.take();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return booleanResponse.bool();
    }

    /**
     * Player wants to move a piece in the game
     *
     * @param playerID Player ID
     * @param fromRow Initial Row
     * @param fromCol Initial Column
     * @param toCol Destination Column
     * @param toRow Destination Row
     */
    public void movePiece(int playerID, int fromRow, int fromCol, int toCol, int toRow) {
        MovePiece movePiece = new MovePiece(playerID, fromRow, fromCol, toCol, toRow);
        sendMessage(movePiece);
    }

    /**
     * User wants to place a piece in the game (Tic-tac-toe)
     *
     * @param playerID Player ID
     * @param row Row
     * @param col Column
     */
    public void placePiece(int playerID, int row, int col) {
        PlacePiece placePiece = new PlacePiece(playerID, row, col);
        sendMessage(placePiece);
    }

    public static void main(String[] args) throws IOException {
        // This is to create a client socket and connect to the server
        Socket socket = new Socket("localhost", 12345);
        Client client = new Client(socket);
        client.listenForMessages(); // Listen to the messages from the server
    }
}