package networking;
import java.io.*;
import java.net.Socket;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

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
}

