## Planning notes:

# Ranking system

## Listed Stats

**General Stats for Players**

- W/L Ratio
- Total Wins, Losses, Draws
- Number of moves in a match/average moves per match in Win or Loss scenarios
- How much real world time the player has spent in that game 
- Average moves

**Chess Specific**

- Castling moves made, total and per match 
- Number of promotions

**Connect4**

- A state to track how many times the player has won in a direction (horizontally, vertically, diagonally)

**Tic-Tac-Toe**



    * there should be a list of the rank of all the top players and what there rank is
# Matchmaking algo

K-factor Used for players with ratings:

K = 32 below 2100

K = 24 between 2100 and 2400

K = 16 above 2400

Ideally players would be matched with available players whose current rating is most similar to their own. Rating woudld then be updated after each match using the algorithm described in the ELO_SENG300_ptoject image. 

    * an algorithm that pits players of similar players against each other
# ELO
    * adding either a public elo as in something like trophies or a private number that players can't see
    * whne two players player with each other the elo formula should be fair to both winner and loser of the game
# Interface with games
    * elo should be seen in game if it is something that is publicly visible
    * the games will have to record the relevant data (who won, time it took, number of moves played, ect)and send it to the leader board
# Interface with UI
    * should let players view their own data