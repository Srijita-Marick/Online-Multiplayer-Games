package networking;
import java.io.*;
import java.net.Socket;
import java.util.*;
import org.json.JSONObject;

public class Client {
    private Socket socket;
    private ObjectInputStream bufferedReader;
    private ObjectOutputStream bufferedWriter;
    private final Object lock = new Object();
    private Object lastMessage;

    public Client(Socket socket) {
        try{
            this.socket = socket;
            this.bufferedReader = new ObjectInputStream(socket.getInputStream());
            this.bufferedWriter = new ObjectOutputStream(socket.getOutputStream());
        }
        catch (IOException e) {
            closeEverything(socket, bufferedReader, bufferedWriter);
        }
    }

    public void sendMessage(Object messageToSend) {
        try {
            if (socket.isConnected()) {
                bufferedWriter.writeObject(messageToSend);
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
                            synchronized (lock) {
                                lastMessage = message;
                            }
                        }
                    }
                    catch (IOException e) {
                        closeEverything(socket, bufferedReader, bufferedWriter);
                    } catch (ClassNotFoundException e) {
                        throw new RuntimeException(e);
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

    // Format the data into Map to be sent via socket
    private Map<String, Object> formatData(String string, ArrayList<Object> arrayList) {
        Map<String, Object> map = new HashMap<>();
        map.put("type", string);
        for (int i = 0; i < arrayList.size(); i++) {
            map.put("data" + i+1, arrayList.get(i));
        }
        return map;
    }

    public static String convertToJSON(String type, Map<String, Object> data) {
        JSONObject json = new JSONObject();
        json.put("type", type);  // First parameter (request type)

        // Add all other parameters dynamically with generic object support
        int counter = 1;  // Counter for naming keys like "data1", "data2"
        for (Map.Entry<String, Object> entry : data.entrySet()) {
            json.put("data" + counter, entry.getValue());  // Change key format
            counter++;
        }

        return json.toString();  // Convert JSONObject to JSON String
    }

    // FROM JSON TO DATA
    public static Map<String, Object> convertToData(String jsonString) {
        JSONObject json = new JSONObject(jsonString);
        Map<String, Object> data = new HashMap<>();

        String type = json.getString("type");  // Extract type

        Iterator<String> keys = json.keys();
        while (keys.hasNext()) {
            String key = keys.next();
            if (key.startsWith("data")) {  // Extract dynamic keys
                data.put(key, json.get(key));
            }
        }

        return data;
    }
}

