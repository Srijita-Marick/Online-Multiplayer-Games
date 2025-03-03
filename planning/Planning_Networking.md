# Networking Planning notes:

## Use case Diagrams:
    Shows the details of connecting to the server, player interactions, and updating the state of the games.
    To be combined with other parts of the project.

        Main:
            Players join a game lobby.
            Player send/recieves chat messages.
            Game state updates are synced accross all players.
            Server handles matchmaking and player assignments.

## Use case description:
    Descriptions of user interactions with the server. 
    Describing how all the parts of the game connects to the server.
    Player Actions:
        Logging in and establishing a connection with the game server.
        Sending game actions (eg. moving a chess piece) to the server.
        Receiving updates from the server (eg. opponent's move).
        Chatting with other players in a game session.

    Server Responsibilities:
        Managing active game sessions.
        Handling real time interactions, including in-game messaging.
        Ensuring that the game state is consistent across all players.
        Managing Matchmaking and queuing players.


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

            NetworkManager:
                Resposible for
                Handling server communication, ensuring smooth data transmission between clients and server

                Provides a base structure for subclasses to implement specific networking tasks.

## Class Structure Diagram:
    Illustrating classes that will be combined with other parts of the project.
        Will illustrate how NetworkManager, GameServerManager, and DatabaseManager interact with other parts of the system. 

        Includes connections to external components (game logic, GUI, and Authentication modules.)
                
                
    