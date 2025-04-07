package networking;
import leaderboard.Leaderboard;
import match_making.Game;
import match_making.MatchChallenge;
import networking.requestMessages.*;
import networking.responseMessages.*;
import networking.server_events.ChatMessageEvent;
import networking.server_events.GameStateEvent;
import networking.server_events.ServerEventListener;

import java.io.*;
import java.net.Socket;
import java.util.ArrayList;
import java.util.EventObject;
import java.util.Scanner;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class Client {
    private Socket socket;
    private ObjectInputStream streamReader;
    private ObjectOutputStream streamWriter;
    private BlockingQueue<Object> responseQueue = new LinkedBlockingQueue<>();
    private ArrayList<ServerEventListener> eventListeners = new ArrayList<>();
    EventObject event;

    /**
     * Constructor a client socket
     *
     * @param socket client socket
     */
    public Client(Socket socket) {
        try {
            this.socket = socket;
            this.streamWriter = new ObjectOutputStream(socket.getOutputStream());
            this.streamReader = new ObjectInputStream(socket.getInputStream());
        }
        catch (IOException e) {
            closeEverything(socket, streamReader, streamWriter);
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
                streamWriter.writeObject(message);
                streamWriter.flush();
            }
        }
        catch (IOException e){
            closeEverything(socket, streamReader, streamWriter);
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
                        while ((message = streamReader.readObject()) != null) {
                            analyzeMessage(message);
                        }
                    }
                    catch (IOException | ClassNotFoundException e) {
                        closeEverything(socket, streamReader, streamWriter);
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
                event = new ChatMessageEvent(this, m.from(), m.message());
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
            case ExceptionResponse m:
                // TODO: Do something please
                break;
            default:
                responseQueue.add(message);
                break;
        }
    }

    // THE FOLLOWING FUNCTIONS ARE TO BE CALLED BY GUI

    private boolean verifySignup(String code, String email, String password, String user, String confirmPass) {
        sendMessage(new VerifySignup(code, email, password, user, confirmPass));
        try {
            return responseQueue.take() instanceof BooleanResponse(boolean bool) && bool;
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    private boolean verifyPasswordChange(String code, String newPassword, String retypePassword) {
        sendMessage(new VerifyPasswordChange(code, newPassword, retypePassword));
        try {
            return responseQueue.take() instanceof BooleanResponse(boolean bool) && bool;
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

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
    public void LogOut() {
        LogOut logOut = new LogOut();
        sendMessage(logOut);
    }

    /**
     * User wants to create a new account in the database
     *
     * @param email Email
     * @return boolean value whether the request is successful or not
     */
    public boolean userRegister(String email){
        Signup signup = new Signup(email);
        sendMessage(signup);
        BooleanResponse booleanResponse;
        try {
            booleanResponse = (BooleanResponse) responseQueue.take();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return booleanResponse.bool();
    }

    /**
     * Complete the signup process with the 2FA code the user entered.
     * @param code The 2FA code for completing signup
     * @param email Email
     * @param password Password
     * @param user Username
     * @param confirmPass Confirmed Password
     * @return boolean value whether the request is successful or not
     */
    public boolean completeSignup(String code, String email, String password, String user, String confirmPass) {
        VerifySignup signup = new VerifySignup(code, email, password, user, confirmPass);
        sendMessage(signup);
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
     * @param username The username of the account to delete
     * @param password The password of the account to delete
     * @return boolean value whether the request is successful or not
     */
    public boolean deleteProfile(String username, String password){
        DeleteProfile deleteProfile = new DeleteProfile(username, password);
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
     * @param oldUsername The user's old username
     * @param newUsername The user's new username
     * @return boolean value whether the request is successful or not
     */
    public boolean updateUsername(String oldUsername, String newUsername){
        UpdateUsername updateUsername = new UpdateUsername(oldUsername, newUsername);
        sendMessage(updateUsername);
        BooleanResponse booleanResponse;
        try {
            booleanResponse = (BooleanResponse) responseQueue.take();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return booleanResponse.bool();
    }

    public boolean UpdatePassword() {
        UpdatePassword updatePassword = new UpdatePassword();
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
     * User wants to update the password
     *
     * @param code The 2FA code to complete the password change
     * @param currentPassword CurrentPassword
     * @param newPassword New Password
     * @param retypeNewPassword Confirmed New Password
     * @return boolean value whether the request is successful or not
     */
    public boolean CompleteUpdatePassword(String code, String currentPassword, String newPassword, String retypeNewPassword){
        VerifyPasswordChange updatePassword = new VerifyPasswordChange(code, newPassword, retypeNewPassword);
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
     * User wants to update their email
     *
     * @param newEmail New Email
     * @param verificationCodeProvided 2-Factor Authentication
     * @return boolean value whether the request is successful or not
     */
    public boolean updateEmail(String newEmail, String verificationCodeProvided){
        UpdateEmail updateEmail = new UpdateEmail(newEmail, verificationCodeProvided);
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
     * @param newAvatar New Avatar
     * @return boolean value whether the request is successful or not
     */
    public boolean updateAvatar(String newAvatar){
        UpdateAvatar updateAvatar = new UpdateAvatar(newAvatar);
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
     * @param game Game Name
     * @return boolean value whether the request is successful or not
     */
    public boolean findGame(Game game){
        FindGame findGame = new FindGame(game);
        sendMessage(findGame);

        BooleanResponse booleanResponse;
        try {
            booleanResponse = (BooleanResponse) responseQueue.take();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return booleanResponse.bool();
    }

    /**
     * Host a match of the given game, hosted by the player associated with this object.
     *
     * @param game Game of which type the match is to be.
     */
    // TODO: void might be changed into boolean
    public boolean hostMatch(Game game){
        sendMessage(new HostMatch(game));
        try {
            return ((BooleanResponse) responseQueue.take()).bool();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Unhost the match of the given game, hosted by the player associated with this object.
     *
     * @param game Game of which type the match is.
     */
    // TODO: void might be changed into boolean
    public boolean unhostMatch(Game game){
        sendMessage(new UnhostMatch(game));
        try {
            return ((BooleanResponse) responseQueue.take()).bool();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public ArrayList<String> requestHosts(Game game) {
        sendMessage(new RequestHosts(game));
        ArrayList<String> result;
        try {
            result = (ArrayList<String>) (((ObjectResponse) responseQueue.take()).data());
        }
        catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return result;
    }

    /**
     * Join the match, of the given game, hosted by the given player.
     *
     * @param hostUsername The username of the host of the match.
     * @param game Game of which type the match is.
     */
    // TODO: void might be changed into boolean
    public boolean joinMatch(String hostUsername, Game game){
        sendMessage(new JoinMatch(hostUsername, game));
        try {
            return ((BooleanResponse) responseQueue.take()).bool();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Accept the selected challenge.
     *
     * @param challenge The challenge being accepted
     * @return boolean value whether the request is successful or not
     */
    public boolean acceptChallenge(MatchChallenge challenge) {
        AcceptChallenge acceptChallenge = new AcceptChallenge(challenge);
        sendMessage(acceptChallenge);
        BooleanResponse booleanResponse;
        try {
            booleanResponse = (BooleanResponse) responseQueue.take();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return booleanResponse.bool();
    }

    /**
     * Request a leaderboard from the server.
     *
     * @param game Game with which the leaderboard is associated
     * @return a Leaderboard object
     */
    public Leaderboard requestLeaderboard(Game game) {
        RequestLeaderboard requestLeaderboard = new RequestLeaderboard(game);
        sendMessage(requestLeaderboard);

        ObjectResponse objectResponse;
        try {
            objectResponse = (ObjectResponse) responseQueue.take();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return (Leaderboard) objectResponse.data();
    }

    /**
     * User sends a chat message to other players in the same game
     *
     * @param message Chat Message Content
     */
    public void chatMessage(String message){
        ChatMessage chatMessage =  new ChatMessage(message);
        sendMessage(chatMessage);
    }

    /**
     * User wants to deregister from a challenge
     *
     * @param game The game in which to register the challenge
     * @param challengedUsername The username of the player to challenge
     * @return boolean value whether the request is successful or not
     */
    public boolean registerChallenge(Game game, String challengedUsername) {
        RegisterChallenge registerChallenge = new RegisterChallenge(challengedUsername, game);
        sendMessage(registerChallenge);
        BooleanResponse booleanResponse;
        try {
            booleanResponse = (BooleanResponse) responseQueue.take();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return booleanResponse.bool();
    }

    /**
     * User unregisters challenge
     *
     * @param challenge The challenge to unregister.
     * @return boolean value whether the request is successful or not
     */
    public boolean unregisterChallenge(MatchChallenge challenge) {
        var unregisterChallenge = new UnregisterChallenge(challenge);
        sendMessage(unregisterChallenge);
        BooleanResponse booleanResponse;
        try {
            booleanResponse = (BooleanResponse) responseQueue.take();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return booleanResponse.bool();
    }

    /**
     * Forfeit the current match the user is in.
     *
     * @return boolean value whether the request is successful or not
     */
    public boolean forfeitMatch(){
        ForfeitMatch forfeitMatch = new ForfeitMatch();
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
     * Player moves a piece in the game
     *
     * @param fromRow Initial Row
     * @param fromCol Initial Column
     * @param toCol Destination Column
     * @param toRow Destination Row
     */
    public void movePiece(int fromRow, int fromCol, int toCol, int toRow) {
        MovePiece movePiece = new MovePiece(fromRow, fromCol, toCol, toRow);
        sendMessage(movePiece);
    }

    /**
     * User wants to place a piece in the game (Tic-tac-toe)
     *
     * @param row Row
     * @param col Column
     */
    public void placePiece(int row, int col) {
        PlacePiece placePiece = new PlacePiece(row, col);
        sendMessage(placePiece);
    }

    /**
     * Running main on the client directly will run a command line version of the client.
     * <p>
     *     This is primarily for testing.
     * </p>
     */
    public static void main(String[] args) throws IOException {
        // This is to create a client socket and connect to the server
        Socket socket = new Socket("localhost", 12345);
        Client client = new Client(socket);
        client.listenForMessages(); // Listen to the messages from the server

        Scanner scanner = new Scanner(System.in);

        boolean invalidInput = true;
        boolean login = true;
        while (invalidInput) {
            System.out.print("Type...\n1. To login\n2. To register\n: ");
            switch (scanner.nextLine()) {
                case "1" -> {
                    login = true; invalidInput = false;
                }
                case "2" -> {
                    login = false; invalidInput = false;
                }
            }
        }

        System.out.print("Enter email: ");
        var email = scanner.nextLine();

        System.out.print("Enter name: ");
        var name = scanner.nextLine();

        System.out.print("Enter password: ");
        var password = scanner.nextLine();

        if (login) {
            client.userLogin(name, password);
        }
        else {
//            client.userRegister(email, password, name, password);
        }

        invalidInput = true;
        while (invalidInput) {
            System.out.print("Type...\n1. To host\n2. To join\n: ");
            switch (scanner.nextLine()) {
                case "1" -> {
                    invalidInput = false;
                    if (client.hostMatch(Game.Chess))
                        System.out.println("Hosted");
                }
                case "2" -> {
                    invalidInput = false;
                    var hosts = client.requestHosts(Game.Chess);
                    if (client.joinMatch(hosts.getFirst(), Game.Chess))
                        System.out.println("Joined");
                }
            }
        }

        invalidInput = true;
        while (invalidInput) {
            System.out.print("Are you sure? Answer (y or n)\n: ");
            switch (scanner.nextLine()) {
                case "y" -> {
                    invalidInput = false;
                }
                case "n" -> {
                    invalidInput = false;
                    if (client.unhostMatch(Game.Chess))
                        System.out.println("Unhosted");
                }
            }
        }
        System.out.println("----- Chat ------");
        client.addEventListener(
                new ServerEventListener() {
                    @Override
                    public void chatMessageReceived(ChatMessageEvent e) {
                        System.out.printf("%s: %s\n", e.getSender(), e.getMessage());
                    }

                    @Override
                    public void gameStateChanged(GameStateEvent e) {

                    }
                }
        );
        while (true) {
            var msg = scanner.nextLine();
            client.sendMessage(new ChatMessage(msg));
        }
    }
}