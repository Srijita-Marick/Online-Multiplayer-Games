package networking;

import java.io.IOException;
import java.net.Socket;

//sending info over sockets in JSON
//Working on it still

public abstract class AbstractNetworkManager {

    /**
     *
     * Handle transission of data bettwen client and server
     * Send info over sockets in JSON
     * GameServerManager: Sends over a socket to a client.
     * DatabaseManager: Simulates sending by writing to a file
     *
     *
     * @param message The JSON string to send
     * @param destination The target Can be: (Socket for GameServerManager) (Integer playerID for DatabaseManager).
     * @throws IOException If an I/O error occurs
     */
    public abstract void sendMessage(String message, Object destination) throws IOException;




    /**
     * Receives a JSON message from somewhere
     *
     * GameServerManager: Reads from a socket
     * DatabaseManager: Reads from a file
     *
     * @param source The source  (Socket for GameServerManager, Integer playerID for DatabaseManager)
     * @return The received JSON string, or null if no message is available
     * @throws IOException If an I/O error occurs
     */
    public abstract String receiveMessage(Object source) throws IOException;




    /**
     * Initializes the network manager where it will set things up before sending/recieving can begin
     *
     * GameServerManager: Sets up the ServerSocket -> Opens a serversocet and gets ready to accept players
     * DatabaseManager: Ensures CSV files are ready to read/write
     *
     * @throws IOException If an error occurs during initialization
     */
    public abstract void initialize() throws IOException;




    /**
     * Shuts down the network manager when individual done
     *
     * GameServerManager: Closes the ServerSocket and stops the server
     * DatabaseManager: Closes any open file streams
     *
     * @throws IOException If an error occurs during shutdown
     */
    public abstract void shutdown() throws IOException;


    /**
     * Checks if the network manager is active/running
     *
     * GameServerManager: Checks if the ServerSocket is open (might return !serverSocket.isClosed())
     * DatabaseManager: Checks if system is initialized and files are accessible
     *
     * @return True if active, false otherwise
     */
    public abstract boolean isActive();

}




