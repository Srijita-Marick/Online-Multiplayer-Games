# Leaderboard Planning notes:

### Ranking system
# Main Leaderboard

- There should be a list of the rank of all the top players and what there rank is

# ELO

- adding a public elo as in something like chess.com 
- when two players player with each other the elo formula should be fair to both winner and loser of the game

# General Stat List For Players

- Note each game will have it's own separate so players will have a win rate for chess and a different win rate for tic tac toe
- W/L Ratio
- Total Wins, Losses, Draws
- Number of moves in a match/average moves per match in Win or Loss scenarios
- How much real world time the player has spent in that game 
- Average moves

### Matchmaking
# Matchmaking Algorithm and Automatic Matching

K-factor Used for players with ratings:

K = 32 below 2100

K = 24 between 2100 and 2400

K = 16 above 2400 

- Ideally players would be matched with available players whose current rating is most similar to their own. Ratings would then be updated after each match using the algorithm described in the ELO_SENG300_project image. 

# Challenge a Player

- Challenge a player directly with similar elo that is also online 

# Match Hosting

- Start a match and wait for a player to join in a lobby


### DatabaseManager/NetworkManager:
# Interface with UI

- Should let players view their own data/stats

# Interface with games

- Elo should be seen in game it is publicly visible
- The games will have to record the relevant data (who won, time it took, number of moves played, ect)and send it to the network, at the end of every game, that way leader board can get the data off the network


> Completion date: Before Iteration 2
- Game Logic collecting and passing data to Leaderboard
- Process data that is collected from Game Logic
- Making the processed data available to GUi and Game Logic so both can display the stats in the right places
- Work with Game Logic to get started on the matchmaking
- Work with GUI to get the main ranked leaderboard set up