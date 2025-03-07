# Leaderboard Planning notes:

## Overview

Our primary goal is to implement both a match making algorithm that is fair and runs in a timely manner, and making a leaderboard to show the top players

## Core Responsibilities

1. Coding elo algorithm
    * making an algorithm that returns a signal number that represents the skill of a given player (this will be public)
    * this algorithm should be fair to bot player in the match and should account for if there is an elo difference
    * ths elo algorithm will use the following data to gt the new elo for the player
        1. who won the game
        2. the number of moves that were played
        3. how long the match lasted
2. Making matchmaking using the elo rating to match players of similar skill levels
3. Coding a leaderboard to show that top players with the highest elo rating
4. Challenge a player directly with similar elo that is also online
5. Start a match and wait for a player to join in a lobby


# Timeline

### March 6 - Iteration 1 complete
##### March 10 - Game Logic collecting and passing data to Leaderboard
##### March 13 - Process data that is collected from Game Logic
##### March 15 - Work with Game Logic to get started on the matchmaking
##### March 17 - Work with GUI to get the main ranked leaderboard set up
##### March 20 - Getting the elo based matchmaking set up more
### March 20 - Iteration 2 complete
### April 10 - Iteration 3 complete