package networking;
import game.Piece;
import leaderboard.Leaderboard;
import match_making.Game;
import networking.requestMessages.*;

import java.io.*;
import java.net.Socket;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class Client {
    private Socket socket;
    private ObjectInputStream bufferedReader;
    private ObjectOutputStream bufferedWriter;
    private BlockingQueue<Object> responseQueue = new LinkedBlockingQueue<>();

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

    // Analyze message
    public void analyzeMessage(Object message) {
        // TODO: switch cases
    }

    // THE FOLLOWING FUNCTIONS ARE TO BE CALLED BY GUI
    public boolean userLogin(String username, String password) throws InterruptedException {
        // TODO: write algorithm
        return true;
    }

    public boolean userRegister(String email, String password, String user, String confirmPass) throws InterruptedException {
        // TODO: write algorithm
        return true;
    }

    public boolean updateProfile(String user, String newBio){
        UpdateProfile updateProfile = new UpdateProfile(user, newBio);
        sendMessage(updateProfile);
        // TODO: data type to be updated
        while (!responseQueue.isEmpty()) {
            try {
                responseQueue.take();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        return true;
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
        // TODO: data type to be updated
        while (!responseQueue.isEmpty()) {
            try {
                responseQueue.take();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        return true;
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
        // TODO: data type to be updated
        while (!responseQueue.isEmpty()) {
            try {
                responseQueue.take();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        return true;
    }

    public Leaderboard requestLeaderboard(Game game) {
        switch (game) {
            case Game.TicTacToe -> {
                RequestLeaderboard requestLeaderboard = new RequestLeaderboard(Game.TicTacToe);
                sendMessage(requestLeaderboard);

                // TODO: data type to be updated
                while (!responseQueue.isEmpty()) {
                    try {
                        responseQueue.take();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
                // TODO: To be updated
                return null;
            }
            case Game.Chess -> {
                RequestLeaderboard requestLeaderboard = new RequestLeaderboard(Game.Chess);
                sendMessage(requestLeaderboard);

                // TODO: data type to be updated
                while (!responseQueue.isEmpty()) {
                    try {
                        responseQueue.take();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
                // TODO: To be updated
                return null;
            }
            case Game.ConnectFour -> {
                RequestLeaderboard requestLeaderboard = new RequestLeaderboard(Game.ConnectFour);
                sendMessage(requestLeaderboard);

                // TODO: data type to be updated
                while (!responseQueue.isEmpty()) {
                    try {
                        responseQueue.take();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
                // TODO: To be updated
                return null;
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
        // TODO: data type to be updated
        while (!responseQueue.isEmpty()) {
            try {
                responseQueue.take();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        return true;
    }

    public boolean forfeitMatch(int playerID){
        ForfeitMatch forfeitMatch = new ForfeitMatch(playerID);
        sendMessage(forfeitMatch);
        // TODO: data type to be updated
        while (!responseQueue.isEmpty()) {
            try {
                responseQueue.take();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        return true;
    }

    public Piece[][] movePiece(int playerID, int fromRow, int fromCol, int toCol, int toRow) {
        MovePiece movePiece = new MovePiece(playerID, fromRow, fromCol, toCol, toRow);
        sendMessage(movePiece);
        // TODO: data type to be updated
        while (!responseQueue.isEmpty()) {
            try {
                responseQueue.take();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        // TODO: to be updated
        return new Piece[toRow][toCol];
    }

    public Piece[][] placePiece(int playerID, int row, int col) {
        PlacePiece placePiece = new PlacePiece(playerID, row, col);
        sendMessage(placePiece);
        // TODO: data type to be updated
        while (!responseQueue.isEmpty()) {
            try {
                responseQueue.take();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        // TODO: to be updated
        return new Piece[row][col];
    }



    public static void main(String[] args) throws IOException {
        Socket socket = new Socket("localhost", 12345);
        Client client = new Client(socket);
        client.listenForMessages();
    }
}

