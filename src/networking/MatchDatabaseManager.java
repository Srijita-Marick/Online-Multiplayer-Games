package networking;

import match_making.Game;

import java.io.*;

public class MatchDatabaseManager extends AbstractDatabaseManager {

    public MatchDatabaseManager() {
    }

//    public static int getPlayerELO(int playerID, Game game) {
//        String filename = "src/networking/database/player_game_stats.csv";
//        try (BufferedReader fileReader = new BufferedReader(new FileReader(filename))) {
//            String line;
//            while ((line = fileReader.readLine()) != null) {
//                String[] values = line.split(",");
//                if (values.length == TOTAL_VALUES_PLAYER_GAME_STATS && Integer.parseInt(values[0]) == playerID) {
//                    int index = 1;
//                    switch(game){
//                        case Game.Chess: index = 1; break;
//                        case Game.ConnectFour: index = 5; break;
//                        case Game.TicTacToe: index = 9; break;
//                    }
//                    String ELOString = values[index];
//                    try {
//                        int ELO = Integer.parseInt(ELOString);
//                        fileReader.close();
//                        return ELO;
//                    } catch (NumberFormatException e) {
//                        throw new RuntimeException(e);
//                    }
//                }
//            }
//            fileReader.close();
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//        return -1;
//    }

    public static int getPlayerELO(int playerID, Game game) {
        String filename = "src/networking/database/player_game_stats.csv";
        int index = 1;
        switch(game){
            case Game.Chess: index = 1; break;
            case Game.ConnectFour: index = 5; break;
            case Game.TicTacToe: index = 9; break;
        }
        String[] values = readDatabaseFileForPlayerID(filename,playerID,TOTAL_VALUES_PLAYER_GAME_STATS);
        if (values.length > 0){
            return Integer.parseInt(values[index]);
        }
        return -1;
    }

//    public static int setPlayerELO(int playerID, Game game, int elo) {
//        String fileName = "src/networking/database/player_game_stats.csv";
//        File inputFile = new File("src/networking/database/player_game_stats.csv");
//        File tempFile = new File("src/networking/database/temp_profile.csv");
//        boolean playerFound = false;
//        try (BufferedReader reader = new BufferedReader(new FileReader(inputFile));
//             BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile))) {
//            String line;
//            while ((line = reader.readLine()) != null) {
//                String[] values = line.split(",");
//
//                // If it's the correct player, update the field
//                if (values.length == TOTAL_VALUES_PLAYER_GAME_STATS && Integer.parseInt(values[0]) == playerID) {
//                    switch(game){
//                        case Game.Chess: values[1] = String.valueOf(elo); break;
//                        case Game.ConnectFour: values[5] = String.valueOf(elo); break;
//                        case Game.TicTacToe: values[9] = String.valueOf(elo); break;
//                    }
//                    playerFound = true;
//                }
//                writer.write(String.join(",", values));
//                writer.newLine();
//            }
//            reader.close();
//            writer.close();
//
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//        if (!playerFound) {
//            return -1;
//        }
//        if (inputFile.delete() && tempFile.renameTo(inputFile)) {
//            System.out.println("File updated successfully.");
//        } else {
//            System.out.println("Error updating file.");
//        }
//        return 1;
//    }

    public static int setPlayerELO(int playerID, Game game, int elo){
        String filename = "src/networking/database/player_game_stats.csv";
        int index = 1;
        switch(game){
            case Game.Chess: index = 1; break;
            case Game.ConnectFour: index = 5; break;
            case Game.TicTacToe: index = 9; break;
        }
        return writeValueToDatabaseFileForPlayerID(filename,playerID,TOTAL_VALUES_PLAYER_GAME_STATS,String.valueOf(elo),index);
    }

    // Not writing an add elo function as elo fluctuates upwards and downwards

//    public static int getGameWins(int playerID, Game game) {
//        String filename = "src/networking/database/player_game_stats.csv";
//        try (BufferedReader fileReader = new BufferedReader(new FileReader(filename))) {
//            String line;
//            while ((line = fileReader.readLine()) != null) {
//                String[] values = line.split(",");
//                if (values.length == TOTAL_VALUES_PLAYER_GAME_STATS && Integer.parseInt(values[0]) == playerID) {
//                    int index = 2;
//                    switch(game){
//                        case Game.Chess: index = 2; break;
//                        case Game.ConnectFour: index = 6; break;
//                        case Game.TicTacToe: index = 10; break;
//                    }
//                    String winString = values[index];
//                    try{
//                        int wins = Integer.parseInt(winString);
//                        fileReader.close();
//                        return wins;
//                    } catch (NumberFormatException e) {
//                        throw new RuntimeException(e);
//                    }
//                }
//            }
//            fileReader.close();
//        }catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//        return -1;
//    }
    public static int getGameWins(int playerID, Game game) {
        String filename = "src/networking/database/player_game_stats.csv";
        int index = 2;
        switch(game){
            case Game.Chess: index = 2; break;
            case Game.ConnectFour: index = 6; break;
            case Game.TicTacToe: index = 10; break;
        }
        String[] values = readDatabaseFileForPlayerID(filename,playerID,TOTAL_VALUES_PLAYER_GAME_STATS);
        if (values.length > 0){
            return Integer.parseInt(values[index]);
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

//    public static int getGamesPlayed(int playerID, Game game){
//        String filename = "src/networking/database/player_game_stats.csv";
//        try(BufferedReader fileReader = new BufferedReader(new FileReader(filename))){
//            String line;
//            while((line= fileReader.readLine()) != null) {
//                String[] values = line.split(",");
//                if (values.length == TOTAL_VALUES_PLAYER_GAME_STATS && Integer.parseInt(values[0]) == playerID) {
//                    int index = 3;
//                    switch(game){
//                        case Game.Chess: index = 3; break;
//                        case Game.ConnectFour: index = 7; break;
//                        case Game.TicTacToe: index = 11; break;
//                    }
//                    String gameString = values[index];
//                    try{
//                        int gamesPlayed = Integer.parseInt(gameString);
//                        fileReader.close();
//                        return gamesPlayed;
//                    } catch (NumberFormatException e) {
//                        throw new RuntimeException(e);
//                    }
//                }
//            }
//            fileReader.close();
//        }catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//        return -1;
//    }

    public static int getGamesPlayed(int playerID, Game game) {
        String filename = "src/networking/database/player_game_stats.csv";
        int index = 3;
        switch(game){
            case Game.Chess: index = 3; break;
            case Game.ConnectFour: index = 7; break;
            case Game.TicTacToe: index = 11; break;
        }
        String[] values = readDatabaseFileForPlayerID(filename,playerID,TOTAL_VALUES_PLAYER_GAME_STATS);
        if (values.length > 0){
            return Integer.parseInt(values[index]);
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
            return setGamesPlayed(playerID, games_played, game);
        }
        return -1;
    }

//    public static int getTimePlayed(int playerID, Game game){
//        String filename = "src/networking/database/player_game_stats.csv";
//        try(BufferedReader fileReader = new BufferedReader(new FileReader(filename))){
//            String line;
//            while((line= fileReader.readLine()) != null) {
//                String[] values = line.split(",");
//                if (values.length == TOTAL_VALUES_PLAYER_GAME_STATS && Integer.parseInt(values[0]) == playerID) {
//                    int index = 4;
//                    switch(game){
//                        case Game.Chess: index = 4; break;
//                        case Game.ConnectFour: index = 8; break;
//                        case Game.TicTacToe: index = 12; break;
//                    }
//                    String timeString = values[index];
//                    try{
//                        int timePlayed = Integer.parseInt(timeString);
//                        fileReader.close();
//                        return timePlayed;
//                    } catch (NumberFormatException e) {
//                        throw new RuntimeException(e);
//                    }
//                }
//            }
//            fileReader.close();
//        }catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//        return -1;
//    }
    public static int getTimePlayed(int playerID, Game game) {
        String filename = "src/networking/database/player_game_stats.csv";
        int index = 4;
        switch(game){
            case Game.Chess: index = 4; break;
            case Game.ConnectFour: index = 8; break;
            case Game.TicTacToe: index = 12; break;
        }
        String[] values = readDatabaseFileForPlayerID(filename,playerID,TOTAL_VALUES_PLAYER_GAME_STATS);
        if (values.length > 0){
            return Integer.parseInt(values[index]);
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
        System.out.println(timePlayed);
        System.out.println(newTimePlayed);
        if (timePlayed >= 0){
            timePlayed += newTimePlayed;
            System.out.println((timePlayed));
            return setTimePlayed(playerID, timePlayed, game);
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
            if (!(matchHistory.length == 1 && matchHistory[0].equals("null"))) {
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
            String filename = "src/networking/database/player_match_history.csv";
            StringBuilder stringOfMatchHistory = new StringBuilder(matchIDArray[0]);
            for (int i = 1; i < matchIDArray.length; i++) {
                stringOfMatchHistory.append("-").append(matchIDArray[i]);
            }
            return writeValueToDatabaseFileForPlayerID(filename,playerID,TOTAL_VALUES_PLAYER_MATCH_HISTORY, stringOfMatchHistory.toString(),index_of_value);
        }
        return -1;
    }

    public static void addMatchToPlayerMatchHistory(int playerID, String matchID, Game game){
        String[] currentMatchHistory = getPlayerMatchHistory(playerID, game);
        String[] newMatchHistory = new String[currentMatchHistory.length + 1];
        for (int i = 0; i < currentMatchHistory.length; i++) {
            newMatchHistory[i] = currentMatchHistory[i];
        }
        newMatchHistory[newMatchHistory.length - 1] = matchID;
        setPlayerMatchHistory(playerID, newMatchHistory, game);
    }

//    public static Game getMatchGameType(String matchID){
//        String filename = "src/networking/database/match_history.csv";
//        try(BufferedReader fileReader = new BufferedReader(new FileReader(filename))){
//            String line;
//            while((line= fileReader.readLine()) != null) {
//                String[] values = line.split(",");
//                if (values.length == TOTAL_VALUES_MATCH_HISTORY && values[0].equals(matchID)) {
//                    String typeStringValue = values[1];
//                    if (typeStringValue.equals("Chess")){
//                        fileReader.close();
//                        return Game.Chess;
//                    }
//                    else if (typeStringValue.equals("ConnectFour")){
//                        fileReader.close();
//                        return Game.ConnectFour;
//                    }
//                    else if (typeStringValue.equals("TicTacToe")){
//                        fileReader.close();
//                        return Game.TicTacToe;
//                    }
//                }
//            }
//            fileReader.close();
//        }catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//        return null; // FAILURE
//    }

    public static Game getMatchGameType(String matchID) {
        String filename = "src/networking/database/match_history.csv";
        String[] values = readDatabaseFileForMatchID(filename,matchID,TOTAL_VALUES_MATCH_HISTORY);
        if (values.length > 0) {
            String typeStringValue = values[1];
            if (typeStringValue.equals("Chess")) {
                return Game.Chess;
            } else if (typeStringValue.equals("ConnectFour")) {
                return Game.ConnectFour;
            } else if (typeStringValue.equals("TicTacToe")) {
                return Game.TicTacToe;
            }
        }
        return null;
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

//    public static int[] getPlayersOfMatch(String matchID){
//        String filename = "src/networking/database/match_history.csv";
//        try(BufferedReader fileReader = new BufferedReader(new FileReader(filename))){
//            String line;
//            while((line= fileReader.readLine()) != null) {
//                String[] values = line.split(",");
//                if (values.length == TOTAL_VALUES_MATCH_HISTORY && values[0].equals(matchID)) {
//                    int playerID1 = Integer.parseInt(values[2]);
//                    int playerID2 = Integer.parseInt(values[3]);
//                    fileReader.close();
//                    return new int[]{playerID1, playerID2};
//                }
//            }
//            fileReader.close();
//        }catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//        return new int[0]; // FAILURE
//    }
    public static int[] getPlayersOfMatch(String matchID){
        String filename = "src/networking/database/match_history.csv";
        String[] values = readDatabaseFileForMatchID(filename,matchID,TOTAL_VALUES_MATCH_HISTORY);
        if (values.length > 0) {
            return new int[]{Integer.parseInt(values[1]), Integer.parseInt(values[2])};
        }
        return new int[0];
    }
    public static int setPlayersOfMatch(String matchID, int player1ID, int player2ID){
        if (matchID.length() == MATCH_ID_LENGTH && player1ID != player2ID){
            String filename = "src/networking/database/match_history.csv";
            writeValueToDatabaseFileForMatchID(filename, matchID, TOTAL_VALUES_MATCH_HISTORY,String.valueOf(player1ID),2);
            writeValueToDatabaseFileForMatchID(filename, matchID, TOTAL_VALUES_MATCH_HISTORY,String.valueOf(player2ID),3);
        }
        return -1;
    }

//    public static String getOutcomeOfMatch(String matchID){
//        String filename = "src/networking/database/match_history.csv";
//        try(BufferedReader fileReader = new BufferedReader(new FileReader(filename))){
//            String line;
//            while((line= fileReader.readLine()) != null) {
//                String[] values = line.split(",");
//                if (values.length == TOTAL_VALUES_MATCH_HISTORY && values[0].equals(matchID)) {
//                    fileReader.close();
//                    return values[4];
//                }
//            }
//            fileReader.close();
//        }catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//        return null; // FAILURE
//    }

    public static String getOutcomeOfMatch(String matchID){
        String filename = "src/networking/database/match_history.csv";
        String[] values = readDatabaseFileForMatchID(filename,matchID,TOTAL_VALUES_MATCH_HISTORY);
        if (values.length > 0){
            return values[4];
        }
        return null;
    }
    public static int setOutcomeOfMatch(String matchID, String outcome){
        if (matchID.length() == MATCH_ID_LENGTH) {
            if (!(outcome.equals("Winner") || outcome.equals("Draw"))) {
                outcome = "Undefined";
            }
            String filename = "src/networking/database/match_history.csv";
            return writeValueToDatabaseFileForMatchID(filename,matchID,TOTAL_VALUES_MATCH_HISTORY,outcome,4);
        }
        return -1;

    }

//    public static int getWinningPlayerOfMatch(String matchID){
//        String filename = "src/networking/database/match_history.csv";
//        try(BufferedReader fileReader = new BufferedReader(new FileReader(filename))){
//            String line;
//            while((line= fileReader.readLine()) != null) {
//                String[] values = line.split(",");
//                if (values.length == TOTAL_VALUES_MATCH_HISTORY && values[0].equals(matchID)) {
//                    if (values[4].equals("Winner")){
//                        int winningPlayerID = Integer.parseInt(values[5]);
//                        fileReader.close();
//                        return winningPlayerID;
//                    }
//                    else{
//                        return -1;
//                    }
//                }
//            }
//            fileReader.close();
//        }catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//        return -1; // FAILURE
//    }
    public static int getWinningPlayerOfMatch(String matchID){
        String filename = "src/networking/database/match_history.csv";
        if(getOutcomeOfMatch(matchID).equals("Winner")){
            String[] values = readDatabaseFileForMatchID(filename,matchID,TOTAL_VALUES_MATCH_HISTORY);
            if (values.length > 0){
                return Integer.parseInt(values[5]);
            }
        }
        return -1;
    }

    /**
     * WARNING: PLAYER FIELDS AND OUTCOME FIELDS MUST BE FILLED OUT FIRST IN ORDER TO SET A WINNING PLAYER
     */
    public static int setWinningPlayerOfMatch(String matchID, int playerID){
        if (matchID.length() == MATCH_ID_LENGTH) {
            int[] players = getPlayersOfMatch(matchID);
            if (players.length == 2){
                if (players[0] == playerID || players[1] == playerID && getOutcomeOfMatch(matchID).equals("Winner")){
                    String filename = "src/networking/database/match_history.csv";
                    writeValueToDatabaseFileForMatchID(filename,matchID,TOTAL_VALUES_MATCH_HISTORY,String.valueOf(playerID),5);
                }
            }
        }
        return -1; //Failure
    }

//    public static int getTotalMovesOfMatch(String matchID){
//        String filename = "src/networking/database/match_history.csv";
//        try(BufferedReader fileReader = new BufferedReader(new FileReader(filename))){
//            String line;
//            while((line= fileReader.readLine()) != null) {
//                String[] values = line.split(",");
//                if (values.length == TOTAL_VALUES_MATCH_HISTORY && values[0].equals(matchID)) {
//                    fileReader.close();
//                    return Integer.parseInt(values[6]);
//                }
//            }
//            fileReader.close();
//        }catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//        return -1; // FAILURE
//    }
    public static int getTotalMovesOfMatch(String matchID){
        String filename = "src/networking/database/match_history.csv";
        String[] values = readDatabaseFileForMatchID(filename,matchID,TOTAL_VALUES_MATCH_HISTORY);
        if (values.length > 0){
            return Integer.parseInt(values[6]);
        }
        return -1;
    }
    public static int setTotalMovesOfMatch(String matchID, int totalMoves){
        if (matchID.length() == MATCH_ID_LENGTH && totalMoves >= 0) {
            String filename = "src/networking/database/match_history.csv";
            writeValueToDatabaseFileForMatchID(filename,matchID,TOTAL_VALUES_MATCH_HISTORY,String.valueOf(totalMoves),6);
        }
        return -1; // FAILURE
    }

//    public static int getMatchTimeOfMatch(String matchID){
//        String filename = "src/networking/database/match_history.csv";
//        try(BufferedReader fileReader = new BufferedReader(new FileReader(filename))){
//            String line;
//            while((line= fileReader.readLine()) != null) {
//                String[] values = line.split(",");
//                if (values.length == TOTAL_VALUES_MATCH_HISTORY && values[0].equals(matchID)) {
//                    fileReader.close();
//                    return Integer.parseInt(values[7]);
//                }
//            }
//            fileReader.close();
//        }catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//        return -1; // FAILURE
//    }
    public static int getMatchTimeOfMatch(String matchID){
        String filename = "src/networking/database/match_history.csv";
        String[] values = readDatabaseFileForMatchID(filename,matchID,TOTAL_VALUES_MATCH_HISTORY);
        if (values.length > 0){
            return Integer.parseInt(values[7]);
        }
        return -1;
    }

    public static int setMatchTimeOfMatch(String matchID, int matchTime){
        if (matchID.length() == MATCH_ID_LENGTH && matchTime >= 0) {
            String filename = "src/networking/database/match_history.csv";
            writeValueToDatabaseFileForMatchID(filename,matchID,TOTAL_VALUES_MATCH_HISTORY,String.valueOf(matchTime),7);
        }
        return -1; // FAILURE
    }

    // IF OUTCOME IS A WINNER
    public static int matchComplete(String matchID, Game game, int player1ID, int player2ID, String outcome, int winningPlayerID, int totalMoves,int matchTime){
        if (playerExists(player1ID) && playerExists(player2ID) && outcome.equals("Winner")) {
            String gameString = "Chess";
            switch (game) {
                case Chess: gameString = "Chess"; break;
                case ConnectFour: gameString = "ConnectFour"; break;
                case TicTacToe: gameString = "TicTacToe"; break;
            }
            addLineToFile("src/networking/database/match_history.csv", String.format("%s~%s~%d~%d~%s~%d~%d~%d",matchID,gameString,player1ID,player2ID,outcome,winningPlayerID,totalMoves,matchTime));
            addMatchToPlayerMatchHistory(player1ID,matchID,game);
            addMatchToPlayerMatchHistory(player2ID,matchID,game);
            addGamePlayed(player1ID,game);
            addGamePlayed(player2ID,game);
            addTimePlayed(player1ID,game,matchTime);
            addTimePlayed(player2ID,game,matchTime);
            addGameWin(winningPlayerID,game);
            return 1;
        }

        return -1;
    }

    // IF OUTCOME IS ANYTHING OTHER THAN WINNER
    public static int matchComplete(String matchID, Game game, int player1ID, int player2ID, String outcome, int totalMoves,int matchTime){
        if (playerExists(player1ID) && playerExists(player2ID)) {
            String gameString = "Chess";
            switch (game) {
                case Chess: gameString = "Chess"; break;
                case ConnectFour: gameString = "ConnectFour"; break;
                case TicTacToe: gameString = "TicTacToe"; break;
            }
            addLineToFile("src/networking/database/match_history.csv", String.format("%s~%s~%d~%d~%s~-1~%d~%d",matchID,gameString,player1ID,player2ID,outcome,totalMoves,matchTime));
            addMatchToPlayerMatchHistory(player1ID,matchID,game);
            addMatchToPlayerMatchHistory(player2ID,matchID,game);
            addGamePlayed(player1ID,game);
            addGamePlayed(player2ID,game);
            addTimePlayed(player1ID,game,matchTime);
            addTimePlayed(player2ID,game,matchTime);
            return 1;
        }

        return -1;
    }
}
