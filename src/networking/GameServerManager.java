package networking;

import game.GameServerController;
import game.Piece;
import match_making.Game;
import match_making.MatchMaker;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class GameServerManager extends AbstractNetworkManager{
    private Map<Integer, ClientHandler> loggedInClients = new HashMap<>();
    private ServerSocket serverSocket;
    private MatchManager matchManager = new MatchManager();

    public GameServerManager(ServerSocket serverSocket) {  // Constructor
        super();
        this.serverSocket = serverSocket;
    }

    public void startServer() {
        try{
            while(!serverSocket.isClosed()){
                Socket clientSocket = serverSocket.accept();
                System.out.println("A new client has connected");

                ClientHandler clientHandler = new ClientHandler(clientSocket, this);

                Thread thread = new Thread(clientHandler);
                thread.start();
            }
        }
        catch(IOException e){
            stopServer();
        }
    }

    public void stopServer() {
        try{
            if (serverSocket != null) {
                serverSocket.close();
            }
        }
        catch(IOException e){
            e.printStackTrace();
        }
    }

    public static void main(String[] args) throws IOException {
        ServerSocket serverSocket = new ServerSocket(12345);
        GameServerManager server = new GameServerManager(serverSocket);
        System.out.println("Server started");
        server.startServer();
    }

    protected void registerLoggedInUser(int playerID, ClientHandler handler) {
        loggedInClients.put(playerID, handler);
    }

    protected void removeClientHandler(int clientID) {
        loggedInClients.remove(clientID);
    }
}
