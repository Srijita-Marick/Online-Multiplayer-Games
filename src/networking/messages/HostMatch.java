package networking.messages;

import match_making.Game;

/**
 * A record object for requests to host a custom match.
 * @param playerID ID of the player requesting to host
 * @param game The type of game that the player would like to host
 */
public record HostMatch(int playerID, Game game) {
}
