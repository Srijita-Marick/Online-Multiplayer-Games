package networking;

import match_making.Game;
import match_making.Match;
import match_making.Player;

import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class DatabaseManager extends AbstractNetworkManager{
    // This is DatabaseManager Class
    public static final int TOTAL_VALUES_PROFILE = 8;

    public DatabaseManager() { // Constructor
        super();
    }
    public static Player[] getPlayersInQueue(){
        // READ FROM DATABASE FOR ALL PLAYER IDs CURRENTLY QUEUED
        return null;
    }

    public static int getPlayerELO(int playerID){
        // READ FROM DATABASE MATCHING PLAYER ID WITH AN ELO
        int elo = 0;
        return elo;
    }

    public static void updatePlayerElo(int playerID, int elo){
        // WRITE TO DATABASE
    }

    public static int getPlayerID(String playerUsername){
        return 123456789;
    }

    // CALL THIS FUNCTION FOR ACCOUNT CREATION BEFORE CHANGING THE INFO FOR PROFILE
    // needs to be completed
    public static int createNewProfile(int playerID){
        String filename = "src/networking/database/player_profile_info.csv";
        try(BufferedReader fileReader = new BufferedReader(new FileReader(filename))){ // Read the file
            String line;
            while((line= fileReader.readLine()) != null) {
                String[] values = line.split(","); // Split the string by comma
                if(values.length >= TOTAL_VALUES_PROFILE && Integer.valueOf(values[0]) == playerID){
                    return -1;
                }
            }
        }catch (IOException e) {
            throw new RuntimeException(e);
        }
        return -1;
    }
    public static String getPlayerUsername(int playerID){
        String filename = "src/networking/database/player_profile_info.csv";
        try(BufferedReader fileReader = new BufferedReader(new FileReader(filename))){ // Read the file
            String line;
            while((line= fileReader.readLine()) != null) {
                String[] values = line.split(","); // Split the string by comma
                if(values.length == TOTAL_VALUES_PROFILE && Integer.valueOf(values[0]) == playerID){
                    return values[1];
                }
            }
        }catch (IOException e) {
            throw new RuntimeException(e);
        }
        return "Username not found";
    }

    public static void setPlayerUsername(int playerID, String username){

    }

    public static String getPlayerPass(int playerID) throws Exception {
        String filename = "src/networking/database/player_profile_info.csv";
        try(BufferedReader fileReader = new BufferedReader(new FileReader(filename))){ // Read the file
            String line;
            while((line= fileReader.readLine()) != null) {
                String[] values = line.split(","); // Split the string by comma
                if(values.length == TOTAL_VALUES_PROFILE && Integer.valueOf(values[0]) == playerID){
                    return values[2];
                }
            }
        }catch (IOException e) {
            throw new RuntimeException(e);
        }
        return "User not found";
    }

    public static int setPlayerPass(int playerID, String playerPass){
        String fileName = "src/networking/database/player_profile_info.csv";
        File inputFile = new File("src/networking/database/player_profile_info.csv");
        File tempFile = new File("src/networking/database/temp_profile.csv" );
        boolean playerFound = false;

        try (BufferedReader reader = new BufferedReader(new FileReader(inputFile));
             BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile))) {

            String line;

            while ((line = reader.readLine()) != null) {
                String[] values = line.split(",");

                // If it's the correct player, update the field
                if (values.length == TOTAL_VALUES_PROFILE && Integer.valueOf(values[0]) == playerID) {
                    values[2] = playerPass;
                    playerFound = true;
                }

                // Ensure correct CSV format (fill missing fields)
                if (values.length < TOTAL_VALUES_PROFILE) {
                    values = Arrays.copyOf(values, TOTAL_VALUES_PROFILE);
                    for (int i = 0; i < TOTAL_VALUES_PROFILE; i++) {
                        if (values[i] == null) values[i] = "null";
                    }
                }

                writer.write(String.join(",", values));
                writer.newLine();
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        if(!playerFound){
            return -1;
        }
        if (inputFile.delete() && tempFile.renameTo(inputFile)) {
            System.out.println("File updated successfully.");
        } else {
            System.out.println("Error updating file.");
        }
        return 1;
    }

    public static String getEmail(int playerID){
        String filename = "src/networking/database/player_profile_info.csv";
        try(BufferedReader fileReader = new BufferedReader(new FileReader(filename))){ // Read the file
            String line;
            while((line= fileReader.readLine()) != null) {
                String[] values = line.split(","); // Split the string by comma
                if(values.length == TOTAL_VALUES_PROFILE && Integer.valueOf(values[0]) == playerID) {
                    return values[3];
                }
            }
        }catch (IOException e) {
            throw new RuntimeException(e);
        }
        return "email not found";
    }

    public static void setEmail(int playerID, String email){

    }

    public static String getBio(int playerID){
        String filename = "src/networking/database/player_profile_info.csv";
        try(BufferedReader fileReader = new BufferedReader(new FileReader(filename))){ // Read the file
            String line;
            while((line= fileReader.readLine()) != null) {
                String[] values = line.split(","); // Split the string by comma
                if(values.length == TOTAL_VALUES_PROFILE && Integer.valueOf(values[0]) == playerID){
                    return values[4];
                }
            }
        }catch (IOException e) {
            throw new RuntimeException(e);
        }
        return "Bio not found";
    }

    public static void setBio(int playerID, String bio){

    }

    public static String getPrivacyLevel(int playerID){
        String filename = "src/networking/database/player_profile_info.csv";
        try(BufferedReader fileReader = new BufferedReader(new FileReader(filename))){ // Read the file
            String line;
            while((line= fileReader.readLine()) != null) {
                String[] values = line.split(","); // Split the string by comma
                if(values.length == TOTAL_VALUES_PROFILE && Integer.valueOf(values[0]) == playerID){
                    return values[5];
                }
            }
        }catch (IOException e) {
            throw new RuntimeException(e);
        }
        return "Privacy level not found";
    }

    public static void setPrivacyLevel(int playerID, String privacyLevel){

    }
    // RETURNS A LIST OF PLAYER IDs
    public static int[] getFriendList(int playerID){
        String filename = "src/networking/database/player_profile_info.csv";
        try(BufferedReader fileReader = new BufferedReader((new FileReader(filename)))){
            String line;
            while((line = fileReader.readLine()) != null) {
                String[] values = line.split(",");
                if (values.length == TOTAL_VALUES_PROFILE && Integer.valueOf(values[0]) == playerID){
                    String friends_list_concat = values[6];
                    String[] friendListString = friends_list_concat.split("-");
                    if (friendListString.length > 1) {
                        int[] friendList = new int[friendListString.length];
                        for (int i = 0; i < friendListString.length; i++) {
                            try {
                                friendList[i] = Integer.parseInt(friendListString[i]);
                            } catch (NumberFormatException e) {
                                throw new RuntimeException(e);
                            }
                        }
                        return friendList;
                    }
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return new int[0];
    }

    public static void setFriendList(int playerID, String[] friends_list){

    }
    public static void addNewFriend(int playerID, int friendID){

    }

    // ASSUMED TO BE AN INT ALIGNING WITH A CERTAIN AVATAR ID BUT MESSAGE NETWORKING IF THIS IS NOT HOW IT SHOULD BE STORED
    public static int getAvatar(int playerID){
        String filename = "src/networking/database/player_profile_info.csv";
        try(BufferedReader fileReader = new BufferedReader(new FileReader(filename))){
            String line;
            while((line= fileReader.readLine()) != null) {
                String[] values = line.split(",");
                if (values.length == TOTAL_VALUES_PROFILE && Integer.valueOf(values[0]) == playerID) {
                    String stringId = values[7];
                    try {
                        int avatarID = Integer.parseInt(stringId);
                        return avatarID;
                    } catch (NumberFormatException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }catch (IOException e) {
            throw new RuntimeException(e);
        }
        return -1;
    }

    public static void setAvatar(int playerID, int avatarID){

    }

    public static int getGameWins(int playerID, Game game){
        String filename = "src/networking/database/player_game_history.csv";
        try(BufferedReader fileReader = new BufferedReader(new FileReader(filename))){
            String line;
            while((line= fileReader.readLine()) != null) {
                String[] values = line.split(",");
                if (values.length == TOTAL_VALUES_PROFILE && Integer.valueOf(values[0]) == playerID) {
                    int index = 0;
                    switch(game){
                        case Game.Chess: index = 1; break;
                        case Game.ConnectFour: index = 4; break;
                        case Game.TicTacToe: index = 7; break;
                    }
                    String winString = values[index];
                    try{
                        int wins = Integer.parseInt(winString);
                        return wins;
                    } catch (NumberFormatException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }catch (IOException e) {
            throw new RuntimeException(e);
        }
        return -1;
    }

    public static void setGameWins(int playerID, int gameWins, Game game){

    }
    public static void addGameWin(int playerID, Game game){

    }


    public static int getGamesPlayed(int playerID, Game game){
        String filename = "src/networking/database/player_game_history.csv";
        try(BufferedReader fileReader = new BufferedReader(new FileReader(filename))){
            String line;
            while((line= fileReader.readLine()) != null) {
                String[] values = line.split(",");
                if (values.length == TOTAL_VALUES_PROFILE && Integer.valueOf(values[0]) == playerID) {
                    int index = 0;
                    switch(game){
                        case Game.Chess: index = 2; break;
                        case Game.ConnectFour: index = 5; break;
                        case Game.TicTacToe: index = 8; break;
                    }
                    String gameString = values[index];
                    try{
                        int gamesPlayed = Integer.parseInt(gameString);
                        return gamesPlayed;
                    } catch (NumberFormatException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }catch (IOException e) {
            throw new RuntimeException(e);
        }
        return -1;
    }

    public static void setGamesPlayed(int playerID, int gamesPlayed, Game game){

    }
    public static void addGamePlayed(int playerID, Game game){

    }

    public static int getTimePlayed(int playerID, Game game){
        String filename = "src/networking/database/player_game_history.csv";
        try(BufferedReader fileReader = new BufferedReader(new FileReader(filename))){
            String line;
            while((line= fileReader.readLine()) != null) {
                String[] values = line.split(",");
                if (values.length == TOTAL_VALUES_PROFILE && Integer.valueOf(values[0]) == playerID) {
                    int index = 0;
                    switch(game){
                        case Game.Chess: index = 3; break;
                        case Game.ConnectFour: index = 6; break;
                        case Game.TicTacToe: index = 9; break;
                    }
                    String timeString = values[index];
                    try{
                        int timePlayed = Integer.parseInt(timeString);
                        return timePlayed;
                    } catch (NumberFormatException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }catch (IOException e) {
            throw new RuntimeException(e);
        }
        return -1;
    }

    public static void setTimePlayed(int playerID, int timePlayed, Game game){

    }
    public static void addTimePlayed(int playerID, Game game){

    }
}
