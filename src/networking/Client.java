package networking;
import leaderboard.Leaderboard;
import match_making.Game;
import networking.requestMessages.*;
import networking.responseMessages.BooleanResponse;
import networking.responseMessages.ChatMessageResponse;
import networking.responseMessages.GameStateResponse;
import networking.responseMessages.ObjectResponse;

import java.io.*;
import java.net.Socket;
import java.util.EventObject;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class Client {
    private Socket socket;
    private ObjectInputStream bufferedReader;
    private ObjectOutputStream bufferedWriter;
    private BlockingQueue<Object> responseQueue = new LinkedBlockingQueue<>();
    EventObject event;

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

    public void sendMessage(Object message) {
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

    public void listenForMessages() {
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

    public void analyzeMessage(Object message) {
        switch (message){
            case ChatMessageResponse m:
                /*event = new ChatMessageEvent(this, m.message());
                for (var listener : eventListeners) {
                    listener.chatMessageReceived((ChatMessageEvent) event);
                }*/
                break;
            case GameStateResponse m:
                /*event = new ChatMessageEvent(this, m.pieces());
                for (var listener : eventListeners) {
                    listener.chatMessageReceived((GameStateEvent) event);
                }*/
                break;
            default:
                responseQueue.add(message);
                break;
        }
    }

    // THE FOLLOWING FUNCTIONS ARE TO BE CALLED BY GUI
    public boolean userLogin(String username, String password){
        // TODO: write algorithm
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

    public void LogOut(){
        LogOut logOut = new LogOut();
        sendMessage(logOut);
    }

    public boolean userRegister(String email, String password, String user, String confirmPass){
        // TODO: write algorithm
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

    public void chatMessage(int playerID, String message){
        ChatMessage chatMessage =  new ChatMessage(playerID, message);
        sendMessage(chatMessage);
    }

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

    public void movePiece(int playerID, int fromRow, int fromCol, int toCol, int toRow) {
        MovePiece movePiece = new MovePiece(playerID, fromRow, fromCol, toCol, toRow);
        sendMessage(movePiece);
    }

    public void placePiece(int playerID, int row, int col) {
        PlacePiece placePiece = new PlacePiece(playerID, row, col);
        sendMessage(placePiece);
    }

    public static void main(String[] args) throws IOException {
        Socket socket = new Socket("localhost", 12345);
        Client client = new Client(socket);
        client.listenForMessages();
    }
}

