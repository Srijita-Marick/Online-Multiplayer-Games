package networking;

import match_making.Game;
import match_making.Match;
import match_making.Player;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class DatabaseManager extends AbstractNetworkManager{
    // This is DatabaseManager Class

    public DatabaseManager() { // Constructor
        super();
    }
    public Player[] getPlayersInQueue(){
        // READ FROM DATABASE FOR ALL PLAYER IDs CURRENTLY QUEUED
        return null;
    }

    public int getPlayerELO(int playerID){
        // READ FROM DATABASE MATCHING PLAYER ID WITH AN ELO
        int elo = 0;
        return elo;
    }

    public void updatePlayerElo(int playerID, int elo){
        // WRITE TO DATABASE
    }

    public int getPlayerID(String playerUsername){
        return 123456789;
    }

    public String getPlayerPass(int playerID) throws Exception {
        String filename = "player_profile_info.csv";
        try(BufferedReader fileReader = new BufferedReader(new FileReader(filename))){ // Read the file
            String line;
            while((line= fileReader.readLine()) != null) {
                String[] values = line.split(","); // Split the string by comma
                if(values.length > 1 && values[0].equals(playerID)){
                    return values[1];
                }
            }
        }catch (IOException e) {
            throw new RuntimeException(e);
        }
        return "Username not found";
    }

    public void setPlayerPass(int playerID, String playerPass){
        List<String> fileContent = new ArrayList<>();
        boolean userFound = false;
        String filename = "player_profile_info.csv";
        try (BufferedReader fileReader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = fileReader.readLine()) != null) {
                String[] values = line.split(",");
                if (values.length > 1 && values[0].equals(playerID)) {
                    fileContent.add(playerID + "," + playerPass);
                    userFound = true;
                } else {
                    fileContent.add(line);
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        if (!userFound) {
            fileContent.add(playerID + "," + playerPass);
        }
        try (BufferedWriter fileWriter = new BufferedWriter(new FileWriter(filename))) {
            for (String line : fileContent) {
                fileWriter.write(line);
                fileWriter.newLine();
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public String getEmail(int playerID){
        String filename = "player_profile_info.csv";
        try(BufferedReader fileReader = new BufferedReader(new FileReader(filename))){ // Read the file
            String line;
            while((line= fileReader.readLine()) != null) {
                String[] values = line.split(","); // Split the string by comma
                if(values.length > 1 && values[0].equals(playerID)){
                    return values[2];
                }
            }
        }catch (IOException e) {
            throw new RuntimeException(e);
        }
        return "email not found";
    }

    public void setEmail(int playerID, String email){

    }

    public String getBio(int playerID){
        String filename = "player_profile_info.csv";
        try(BufferedReader fileReader = new BufferedReader(new FileReader(filename))){ // Read the file
            String line;
            while((line= fileReader.readLine()) != null) {
                String[] values = line.split(","); // Split the string by comma
                if(values.length > 1 && values[0].equals(playerID)){
                    return values[3];
                }
            }
        }catch (IOException e) {
            throw new RuntimeException(e);
        }
        return "Bio not found";
    }

    public void setBio(int playerID, String bio){

    }

    public String getPrivacyLevel(int playerID){
        String filename = "player_profile_info.csv";
        try(BufferedReader fileReader = new BufferedReader(new FileReader(filename))){ // Read the file
            String line;
            while((line= fileReader.readLine()) != null) {
                String[] values = line.split(","); // Split the string by comma
                if(values.length > 1 && values[0].equals(playerID)){
                    return values[4];
                }
            }
        }catch (IOException e) {
            throw new RuntimeException(e);
        }
        return "Privacy level not found";
    }

    public void setPrivacyLevel(int playerID, String privacyLevel){

    }


}
