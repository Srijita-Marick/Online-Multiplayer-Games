package networking;

import java.io.*;
import java.net.Socket;
import java.util.Map;
import org.json.JSONObject;

public class ClientHandler implements Runnable {
    private Socket socket;
    private BufferedReader bufferedReader;
    private BufferedWriter bufferedWriter;
    private String clientName;

    public ClientHandler(Socket socket) {
        try {
            this.socket = socket;
            this.bufferedWriter = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
            this.bufferedReader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        } catch (IOException e) {
            closeEverything();
        }
    }

    @Override
    public void run() {
        try {
            String received;
            while ((received = bufferedReader.readLine()) != null) {
                Map<String, Object> requestData = JsonConverter.fromJson(received);
                String requestType = (String) requestData.get("type");

                // Switch case to handle different types of requests
                switch (requestType) {
                    case "register":
                        handleRegister(requestData);
                        break;
                    case "login":
                        handleLogin(requestData);
                        break;
                    case "message":
                        handleMessage(requestData);
                        break;
                    default:
                        sendResponse("error", "Invalid request type");
                }
            }
        } catch (IOException e) {
            closeEverything();
        }
    }

    private void handleRegister(Map<String, Object> data) {
        String username = (String) data.get("username");
        String password = (String) data.get("password");

        if (AuthHandler.registerUser(username, password)) {
            sendResponse("register_success", "Registration successful");
        } else {
            sendResponse("register_fail", "User already exists");
        }
    }

    private void handleLogin(Map<String, Object> data) {
        String username = (String) data.get("username");
        String password = (String) data.get("password");

        if (AuthHandler.authenticateUser(username, password)) {
            this.clientName = username;
            sendResponse("login_success", "Login successful");
        } else {
            sendResponse("login_fail", "Invalid credentials");
        }
    }

    private void handleMessage(Map<String, Object> data) {
        String message = (String) data.get("message");
        System.out.println(clientName + ": " + message);
    }

    private void sendResponse(String type, String message) {
        try {
            bufferedWriter.write(JsonConverter.toJson(type, Map.of("message", message)));
            bufferedWriter.newLine();
            bufferedWriter.flush();
        } catch (IOException e) {
            closeEverything();
        }
    }

    private void closeEverything() {
        try {
            if (bufferedReader != null) bufferedReader.close();
            if (bufferedWriter != null) bufferedWriter.close();
            if (socket != null) socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

//commit