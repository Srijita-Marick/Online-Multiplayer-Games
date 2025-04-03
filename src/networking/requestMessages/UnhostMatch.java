package networking.requestMessages;

import match_making.Game;

import java.io.Serializable;

/**
 * A record object for requests to "unhost" a match.
 * @param playerID the ID of the player who is in said match
 */
public record UnhostMatch(Integer playerID, Game game) implements Serializable {
}
