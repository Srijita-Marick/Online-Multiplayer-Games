package networking.requestMessages;

import match_making.Game;

import java.io.Serializable;

/**
 * A record object for requests to find a game via matchmaking.
 * @param playerID ID of the player requesting to find a game
 * @param game The game type that the player would like to play
 */
public record FindGame(Integer playerID, Game game) implements Serializable {
}
