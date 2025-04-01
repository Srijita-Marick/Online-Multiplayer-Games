package networking;
import java.io.*;
import java.net.Socket;
import java.util.*;
import org.json.JSONObject;

public class Client {
    private Socket socket;
    private BufferedReader bufferedReader;
    private BufferedWriter bufferedWriter;
    private final Object lock = new Object();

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

    // Format the data into Map to be sent via socket
    private Map<String, Object> formatData(String string, ArrayList<Object> arrayList) {
        Map<String, Object> map = new HashMap<>();
        map.put("type", string);
        for (int i = 0; i < arrayList.size(); i++) {
            map.put("data" + i+1, arrayList.get(i));
        }
        return map;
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
        }
    }
}

