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
    public static final int TOTAL_VALUES_PLAYER_GAME_STATS = 13;
    public static final int TOTAL_VALUES_PLAYER_MATCH_HISTORY = 4;
    public static final int TOTAL_VALUES_MATCH_HISTORY = 7;
    public static final int MATCH_ID_LENGTH = 13; // Size TBD but we can immediately rule out any calls with an incorrect size.
    public static final int PLAYER_ID_LENGTH = 9; // Size TBD


    public DatabaseManager() { // Constructor
        super();
    }
    public Player[] getPlayersInQueue(){
        // READ FROM DATABASE FOR ALL PLAYER IDs CURRENTLY QUEUED
        return null;
    }

    public static String[] readDatabaseFileForPlayerID(String filename, int playerID, int total_values_const){
        try(BufferedReader fileReader = new BufferedReader(new FileReader(filename))){
            String line;
            while((line= fileReader.readLine()) != null) {
                String[] values = line.split(",");
                if (values.length == total_values_const && Integer.valueOf(values[0]) == playerID) {
                    return values;
                }
            }
        }catch (IOException e) {
            throw new RuntimeException(e);
        }
        return new String[0]; // FAILURE
    }

    public static int writeValueToDatabaseFileForPlayerID(String filename, int playerID, int total_values_const, String value, int index_of_value){
        if (index_of_value > 0) {
            File inputFile = new File(filename);
            File tempFile = new File("src/networking/database/temp.csv");
            boolean playerFound = false;
            try (BufferedReader reader = new BufferedReader(new FileReader(inputFile));
                 BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    String[] values = line.split(",");

                    // If it's the correct player, update the field
                    if (values.length == total_values_const && Integer.valueOf(values[0]) == playerID) {
                        values[index_of_value] = value;
                        playerFound = true;
                    }
                    // Ensure correct CSV format (fill missing fields)
                    //if (values.length < total_values_const) {
                    //    values = Arrays.copyOf(values, total_values_const);
                    //    for (int i = 0; i < total_values_const; i++) {
                    //        if (values[i] == null) values[i] = "null";
                    //    }
                    //}
                    writer.write(String.join(",", values));
                    writer.newLine();
                }

            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            if (!playerFound) {
                return -1;
            }
            if (inputFile.delete() && tempFile.renameTo(inputFile)) {
                System.out.println("File updated successfully.");
            } else {
                System.out.println("Error updating file.");
            }
        }
        return 1;
    }

    public static int writeValueToDatabaseFileForMatchID(String filename, String matchID, int total_values_const, String value, int index_of_value){
        if (index_of_value > 0) {
            File inputFile = new File(filename);
            File tempFile = new File("src/networking/database/temp.csv");
            boolean playerFound = false;
            try (BufferedReader reader = new BufferedReader(new FileReader(inputFile));
                 BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    String[] values = line.split(",");

                    // If it's the correct match, update the field
                    if (values.length == total_values_const && values[0].equals(matchID)) {
                        values[index_of_value] = value;
                        playerFound = true;
                    }
                    writer.write(String.join(",", values));
                    writer.newLine();
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            if (!playerFound) {
                return -1;
            }
            if (inputFile.delete() && tempFile.renameTo(inputFile)) {
                System.out.println("File updated successfully.");
            } else {
                System.out.println("Error updating file.");
            }
        }
        return 1;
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

                    if (!(friendListString.length == 1 && friendListString[0] == "null")) {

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
    public static void addFriend(int playerID, int friendID){

    }
    public static void removeFriend(int playerID, int friendID){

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


    /*
        FUNCTIONS PRIMARILY FOR MATCHMAKING AND LEADERBOARD, ALL THAT RELATE TO PLAYER STATS
     */


    public static int getPlayerELO(int playerID, Game game){
        String filename = "src/networking/database/player_game_stats.csv";
        try(BufferedReader fileReader = new BufferedReader(new FileReader(filename))){
            String line;
            while((line= fileReader.readLine()) != null) {
                String[] values = line.split(",");
                if (values.length == TOTAL_VALUES_PLAYER_GAME_STATS && Integer.valueOf(values[0]) == playerID) {
                    int index = 1;
                    switch(game){
                        case Game.Chess: index = 1; break;
                        case Game.ConnectFour: index = 5; break;
                        case Game.TicTacToe: index = 9; break;
                    }
                    String ELOString = values[index];
                    try{
                        int ELO = Integer.parseInt(ELOString);
                        return ELO;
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

    public static int setPlayerElo(int playerID, Game game, int elo){
        String fileName = "src/networking/database/player_game_stats.csv";
        File inputFile = new File("src/networking/database/player_game_stats.csv");
        File tempFile = new File("src/networking/database/temp_profile.csv" );
        boolean playerFound = false;
        try (BufferedReader reader = new BufferedReader(new FileReader(inputFile));
             BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] values = line.split(",");

                // If it's the correct player, update the field
                if (values.length == TOTAL_VALUES_PLAYER_GAME_STATS && Integer.valueOf(values[0]) == playerID) {
                    switch(game){
                        case Game.Chess: values[1] = String.valueOf(elo); break;
                        case Game.ConnectFour: values[5] = String.valueOf(elo); break;
                        case Game.TicTacToe: values[9] = String.valueOf(elo); break;
                    }
                    playerFound = true;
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

    // Not writing an add elo function as elo fluctuates upwards and downwards

    public static int getGameWins(int playerID, Game game){
        String filename = "src/networking/database/player_game_stats.csv";
        try(BufferedReader fileReader = new BufferedReader(new FileReader(filename))){
            String line;
            while((line= fileReader.readLine()) != null) {
                String[] values = line.split(",");
                if (values.length == TOTAL_VALUES_PLAYER_GAME_STATS && Integer.valueOf(values[0]) == playerID) {
                    int index = 2;
                    switch(game){
                        case Game.Chess: index = 2; break;
                        case Game.ConnectFour: index = 6; break;
                        case Game.TicTacToe: index = 10; break;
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

    public static int setGameWins(int playerID, int gameWins, Game game){
        int index_of_value = 2;
        switch (game){
            case Game.Chess: index_of_value = 2; break;
            case Game.ConnectFour: index_of_value = 6; break;
            case Game.TicTacToe: index_of_value = 10; break;
        }
        String filename = "src/networking/database/player_game_stats.csv";
        return writeValueToDatabaseFileForPlayerID(filename,playerID,TOTAL_VALUES_PLAYER_GAME_STATS,String.valueOf(gameWins),index_of_value);
    }
    public static int addGameWin(int playerID, Game game){
        int game_wins = getGameWins(playerID, game);
        if (game_wins >= 0){
            game_wins += 1;
            return setGameWins(playerID, game_wins, game);
        }
        return -1;
    }

    public static int getGamesPlayed(int playerID, Game game){
        String filename = "src/networking/database/player_game_stats.csv";
        try(BufferedReader fileReader = new BufferedReader(new FileReader(filename))){
            String line;
            while((line= fileReader.readLine()) != null) {
                String[] values = line.split(",");
                if (values.length == TOTAL_VALUES_PLAYER_GAME_STATS && Integer.valueOf(values[0]) == playerID) {
                    int index = 3;
                    switch(game){
                        case Game.Chess: index = 3; break;
                        case Game.ConnectFour: index = 7; break;
                        case Game.TicTacToe: index = 11; break;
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

    public static int setGamesPlayed(int playerID, int gamesPlayed, Game game){
        int index_of_value = 3;
        switch (game){
            case Game.Chess: index_of_value = 3; break;
            case Game.ConnectFour: index_of_value = 7; break;
            case Game.TicTacToe: index_of_value = 11; break;
        }
        String filename = "src/networking/database/player_game_stats.csv";
        return writeValueToDatabaseFileForPlayerID(filename,playerID,TOTAL_VALUES_PLAYER_GAME_STATS,String.valueOf(gamesPlayed),index_of_value);
    }
    public static int addGamePlayed(int playerID, Game game){
        int games_played = getGamesPlayed(playerID, game);
        if (games_played >= 0){
            games_played += 1;
            return setGameWins(playerID, games_played, game);
        }
        return -1;
    }

    public static int getTimePlayed(int playerID, Game game){
        String filename = "src/networking/database/player_game_stats.csv";
        try(BufferedReader fileReader = new BufferedReader(new FileReader(filename))){
            String line;
            while((line= fileReader.readLine()) != null) {
                String[] values = line.split(",");
                if (values.length == TOTAL_VALUES_PLAYER_GAME_STATS && Integer.valueOf(values[0]) == playerID) {
                    int index = 4;
                    switch(game){
                        case Game.Chess: index = 4; break;
                        case Game.ConnectFour: index = 8; break;
                        case Game.TicTacToe: index = 12; break;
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

    public static int setTimePlayed(int playerID, int timePlayed, Game game){
        int index_of_value = 4;
        switch (game){
            case Game.Chess: index_of_value = 4; break;
            case Game.ConnectFour: index_of_value = 8; break;
            case Game.TicTacToe: index_of_value = 12; break;
        }
        String filename = "src/networking/database/player_game_stats.csv";
        return writeValueToDatabaseFileForPlayerID(filename,playerID,TOTAL_VALUES_PLAYER_GAME_STATS,String.valueOf(timePlayed),index_of_value);
    }

    public static int addTimePlayed(int playerID, Game game, int newTimePlayed){
        int timePlayed = getTimePlayed(playerID, game);
        if (timePlayed >= 0){
            timePlayed += newTimePlayed;
            return setGameWins(playerID, timePlayed, game);
        }
        return -1;
    }


    /*
        ALL FUNCTIONS RELATING TO GAME HISTORY
     */

    public static String[] getPlayerMatchHistory(int playerID, Game game) {
        String[] values = readDatabaseFileForPlayerID("src/networking/database/player_match_history.csv", playerID, TOTAL_VALUES_PLAYER_MATCH_HISTORY);
        if (values.length > 0){
            int index = 1;
            switch(game){
                case Game.Chess: index = 1; break;
                case Game.ConnectFour: index = 2; break;
                case Game.TicTacToe: index = 3; break;
            }
            String[] matchHistory = values[index].split("-");
            if (!(matchHistory.length == 1 && matchHistory[0] == "null")) {
                return matchHistory;
            }
        }
        return new String[0]; // FAILURE
    }

    public static int setPlayerMatchHistory(int playerID, String[] matchIDArray, Game game){
        if (matchIDArray.length > 0) {
            int index_of_value = 1;
            switch (game) {
                case Game.Chess: index_of_value = 1;break;
                case Game.ConnectFour: index_of_value = 2;break;
                case Game.TicTacToe: index_of_value = 3;break;
            }
            String filename = "src/networking/database/player_game_stats.csv";
            StringBuilder stringOfMatchHistory = new StringBuilder(matchIDArray[0]);
            for (int i = 1; i < matchIDArray.length; i++) {
                stringOfMatchHistory.append("-").append(matchIDArray[i]);
            }
            return writeValueToDatabaseFileForPlayerID(filename,playerID,TOTAL_VALUES_PLAYER_MATCH_HISTORY, stringOfMatchHistory.toString(),index_of_value);
        }
        return -1;
    }

    // DETERMINE ADDING A MATCH TO DATABASE AFTER IT FINISHES HERE
    public static void addMatchToPlayerMatchHistory(int playerID, String matchID, Game game){
        String[] currentMatchHistory = getPlayerMatchHistory(playerID, game);
        String[] newMatchHistory = new String[currentMatchHistory.length + 1];
        for (int i = 0; i < currentMatchHistory.length; i++) {
            newMatchHistory[i] = currentMatchHistory[i];
        }
        newMatchHistory[newMatchHistory.length - 1] = matchID;
        setPlayerMatchHistory(playerID, newMatchHistory, game);
    }

    public static Game getMatchGameType(String matchID){
        String filename = "src/networking/database/match_history.csv";
        try(BufferedReader fileReader = new BufferedReader(new FileReader(filename))){
            String line;
            while((line= fileReader.readLine()) != null) {
                String[] values = line.split(",");
                if (values.length == TOTAL_VALUES_MATCH_HISTORY && values[0].equals(matchID)) {
                    String typeStringValue = values[1];
                    if (typeStringValue.equals("Chess")){
                        return Game.Chess;
                    }
                    else if (typeStringValue.equals("ConnectFour")){
                        return Game.ConnectFour;
                    }
                    else if (typeStringValue.equals("TicTacToe")){
                        return Game.TicTacToe;
                    }
                }
            }
        }catch (IOException e) {
            throw new RuntimeException(e);
        }
        return null; // FAILURE
    }
    public static int setMatchGameType(String matchID, Game game){
        if (matchID.length() == MATCH_ID_LENGTH){
            String filename = "src/networking/database/match_history.csv";
            String gameType = "Chess";
            switch (game){
                case Chess: gameType = "Chess"; break;
                case ConnectFour: gameType = "ConnectFour"; break;
                case TicTacToe: gameType = "TicTacToe"; break;
            }
            writeValueToDatabaseFileForMatchID(filename, matchID, TOTAL_VALUES_MATCH_HISTORY,gameType,1);
        }
        return -1;
    }

    public static int[] getPlayersOfMatch(String matchID){
        String filename = "src/networking/database/match_history.csv";
        try(BufferedReader fileReader = new BufferedReader(new FileReader(filename))){
            String line;
            while((line= fileReader.readLine()) != null) {
                String[] values = line.split(",");
                if (values.length == TOTAL_VALUES_MATCH_HISTORY && values[0].equals(matchID)) {
                    int playerID1 = Integer.valueOf(values[2]);
                    int playerID2 = Integer.valueOf(values[3]);
                    return new int[]{playerID1, playerID2};
                }
            }
        }catch (IOException e) {
            throw new RuntimeException(e);
        }
        return null; // FAILURE
    }
    public static int setPlayersOfMatch(String matchID, int player1ID, int player2ID){
        if (matchID.length() == MATCH_ID_LENGTH && player1ID != player2ID){
            String filename = "src/networking/database/match_history.csv";
            writeValueToDatabaseFileForMatchID(filename, matchID, TOTAL_VALUES_MATCH_HISTORY,String.valueOf(player1ID),2);
            writeValueToDatabaseFileForMatchID(filename, matchID, TOTAL_VALUES_MATCH_HISTORY,String.valueOf(player2ID),3);
        }
        return -1;

    }

    public static String getOutcomeOfMatch(String matchID){
        String filename = "src/networking/database/match_history.csv";
        try(BufferedReader fileReader = new BufferedReader(new FileReader(filename))){
            String line;
            while((line= fileReader.readLine()) != null) {
                String[] values = line.split(",");
                if (values.length == TOTAL_VALUES_MATCH_HISTORY && values[0].equals(matchID)) {
                    return values[4];
                }
            }
        }catch (IOException e) {
            throw new RuntimeException(e);
        }
        return null; // FAILURE
    }

    public static int getWinningPlayerOfMatch(String matchID){
        String filename = "src/networking/database/match_history.csv";
        try(BufferedReader fileReader = new BufferedReader(new FileReader(filename))){
            String line;
            while((line= fileReader.readLine()) != null) {
                String[] values = line.split(",");
                if (values.length == TOTAL_VALUES_MATCH_HISTORY && values[0].equals(matchID)) {
                    if (values[4].equals("Winner")){
                        int winningPlayerID = Integer.valueOf(values[5]);
                        return winningPlayerID;
                    }
                    else{
                        return -1;
                    }
                }
            }
        }catch (IOException e) {
            throw new RuntimeException(e);
        }
        return -1; // FAILURE
    }

    public static int getTotalMovesOfMatch(String matchID){
        String filename = "src/networking/database/match_history.csv";
        try(BufferedReader fileReader = new BufferedReader(new FileReader(filename))){
            String line;
            while((line= fileReader.readLine()) != null) {
                String[] values = line.split(",");
                if (values.length == TOTAL_VALUES_MATCH_HISTORY && values[0].equals(matchID)) {
                    return Integer.valueOf(values[6]);
                }
            }
        }catch (IOException e) {
            throw new RuntimeException(e);
        }
        return -1; // FAILURE
    }


}
