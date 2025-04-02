package networking;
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

    // THESE FUNCTIONS ARE TO BE CALLED BY GUI
    public boolean userLogin(String username, String password) throws InterruptedException {
        // TODO: write algorithm
        return true;
    }

    public boolean userRegister(String email, String password, String user, String confirmPass) throws InterruptedException {
        // TODO: write algorithm
        return true;
    }

    public boolean updateProfile(String user, String newBio) throws InterruptedException {
        // TODO: write algorithm
        return true;
    }

    public static void main(String[] args) throws IOException {
        Socket socket = new Socket("localhost", 12345);
        Client client = new Client(socket);
        client.listenForMessages();
    }
}

