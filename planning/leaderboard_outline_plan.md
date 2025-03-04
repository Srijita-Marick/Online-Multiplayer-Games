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


## ELO Ranking System

The ELO ranking system works as follows:

- The expected score of player A is $ E_A =  \frac{1}{1+10^{(R_{B} - R_{A})/400}} $

- Similarly fof player B is $ E_B =  \frac{1}{1+10^{(R_{A} - R_{B})/400}} $

- To update a players' score after a match we use $ R'_{A} = R_{A} + K(S_{A} - E_{A})$ where 
$ K $ is the K-factor the maximum possible adjustment per game, and $ S_{A} $ is the actual score player A recieves in a game. 

- Standard starting ranking would be 1000.


    * there should be a list of the rank of all the top players and what there rank is
# Matchmaking algo
    * an algorithm that pits players of similar players against each other
# ELO
    * adding either a public elo as in something like trophies or a private number that players can't see
    * whne two players player with each other the elo formula should be fair to both winner and loser of the game
# Interface with games
    * elo should be seen in game if it is something that is publicly visible
    * the games will have to record the relevant data (who won, time it took, number of moves played, ect)and send it to the leader board
# Interface with UI
    * should let players view their own data