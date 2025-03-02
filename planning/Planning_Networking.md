# Networking Planning notes:

## Use case Diagrams:
    Shows the details of connecting to the server, player interactions, and updating the state of the games.
    To be combined with other parts of the project.

## Use case description:
    Descriptions of user interactions with the server. 
    Describing how all the parts of the game connects to the server.

## Classes:
    We will have an abstract class "Network Manager".

        Two classes will extend from this class:
            
            GameServerManager:
                Resposible for
                Player interactions such as messaging and chat feature in the game.
                Updating the state of the game.
                
                Used for Game Logic and Matchmaking parts of the project.

            DatabaseManager:
                Resposible for
                Connecting to the server to access stored information.

                Used for Authentication and Matchmaking & leaderboard parts of the project.

## Class Structure Diagram:
    Illustrating classes that will be combined with other parts of the project.
                
                
    