package networking;
import java.io.*;
import java.net.Socket;
import java.util.*;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import org.json.JSONObject;

public class Client {
    private Socket socket;
    private BufferedReader bufferedReader;
    private BufferedWriter bufferedWriter;
    private BlockingQueue<String> responseQueue = new LinkedBlockingQueue<>();

    public Client(Socket socket) {
        try{
            this.socket = socket;
            this.bufferedWriter = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
            this.bufferedReader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        }
        catch (IOException e) {
            closeEverything(socket, bufferedReader, bufferedWriter);
        }
    }

    public void sendMessage(String jsonString) {
        try {
            if (socket.isConnected()) {
                bufferedWriter.write(jsonString);
                bufferedWriter.flush();
            } else {
                System.err.println("Failed to send message: Socket is not connected.");
            }
        } catch (IOException e) {
            System.err.println("Error sending message: " + e.getMessage());
            closeEverything(socket, bufferedReader, bufferedWriter);
        }
    }

    public Object getLastMessage() {
        synchronized (lock) {
            return lastMessage;
        }
    }


    public void listenForMessages() {
        new Thread(new Runnable() {
            @Override
            public void run() {
                while (socket.isConnected()) {
                    try{
                        String jsonString;
                        while ((jsonString = bufferedReader.readLine()) != null) {
                            analyzeMessage(jsonString);
                        }
                    }
                    catch (IOException e) {
                        closeEverything(socket, bufferedReader, bufferedWriter);
                    }
                }
            }
        }).start();
    }

    public void closeEverything(Socket socket, BufferedReader bufferedReader, BufferedWriter bufferedWriter) {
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

    public static String convertToJSON(String requestType, Map<String, Object> data) {
        // Create a new JSON object and record the type of request.
        try{
            JSONObject json = new JSONObject();
            json.put("type", requestType);
            json.put("data", new JSONObject(data));
            return json.toString();
        }
        catch (Exception e){
            e.printStackTrace();
        }
        return null;
    }

    // Analyze message
    public void analyzeMessage(String jsonString) {
        JSONObject json = new JSONObject(jsonString);

        // Ensure the request has an action field
        if (!json.has("type") || !json.has("data")) {
            return;
        }

        String type = json.getString("type");  // Extract request type
        JSONObject dataObject = json.getJSONObject("data"); // Extract data as JSONObject
        Map<String, Object> dataMap = dataObject.toMap(); // Convert JSONObject to Map

        switch (type) {
            case "SENDMESSAGE":
                // Call GUI code to show messages
            case "UPDATEGAMESTATE":
                // Call GUI code to update game states in all parties
            default:
                responseQueue.offer(jsonString);
        }
    }

    // THESE FUNCTIONS ARE TO BE CALLED BY GUI
    public boolean userLogin(String username, String password) throws InterruptedException {
        Map<String, Object> data = new HashMap<>();
        data.put("username", username);
        data.put("password", password);
        String jsonString = convertToJSON("LOGIN", data);
        sendMessage(jsonString);

        String jsonResponse = responseQueue.take();
        JSONObject json = new JSONObject(jsonResponse);
        return json.getBoolean("data");
    }

    public boolean userRegister(String email, String password, String user, String confirmPass) throws InterruptedException {
        Map<String, Object> data = new HashMap<>();
        data.put("email", email);
        data.put("password", password);
        data.put("user", user);
        data.put("confirmPass", confirmPass);
        String jsonString = convertToJSON("REGISTER", data);
        sendMessage(jsonString);

        String jsonResponse = responseQueue.take();
        JSONObject json = new JSONObject(jsonResponse);
        return json.getBoolean("data");
    }

    public boolean updateProfile(String user, String newBio) throws InterruptedException {
        Map<String, Object> data = new HashMap<>();
        data.put("user", user);
        data.put("newBio", newBio);
        String jsonString = convertToJSON("UPDATEPROFILE", data);
        sendMessage(jsonString);

        String jsonResponse = responseQueue.take();
        JSONObject json = new JSONObject(jsonResponse);
        return json.getBoolean("data");
    }

    /*public ArrayList<GameStatistics> retrieveLeaderboardByWin(int accountID, String game, boolean greatestToLeast) throws InterruptedException {
        Map<String, Object> data = new HashMap<>();
        data.put("accountID", accountID);
        data.put("game", game);
        data.put("greatestToLeast", greatestToLeast);
        String jsonString = convertToJSON("LBBYFRIENDS", data);
        sendMessage(jsonString);

        String jsonResponse = responseQueue.take();
        JSONObject json = new JSONObject(jsonResponse);
        return (ArrayList<GameStatistics>) json.get("data");
    }*/

    /*public ArrayList<GameStatistics> retrieveLeaderboardByFriends(int accountID, String game, boolean greatestToLeast) throws InterruptedException {
        Map<String, Object> data = new HashMap<>();
        data.put("accountID", accountID);
        data.put("game", game);
        data.put("greatestToLeast", greatestToLeast);
        String jsonString = convertToJSON("LBBYWIN", data);
        sendMessage(jsonString);

        String jsonResponse = responseQueue.take();
        JSONObject json = new JSONObject(jsonResponse);
        return (ArrayList<GameStatistics>) json.get("data");
    }*/

    public static void main(String[] args) throws IOException {
        Socket socket = new Socket("localhost", 12345);
        Client client = new Client(socket);
        client.listenForMessages();
    }
}

