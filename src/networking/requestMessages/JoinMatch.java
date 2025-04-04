package networking.requestMessages;

import match_making.Game;

import java.io.Serializable;

/**
 * A record object for requests to join a match.
 * @param playerID ID of the player requesting to join
 * @param hostID ID of the player who they are attempting to join
 */
public record JoinMatch(Integer playerID, Integer hostID, Game game) implements Serializable {

}
