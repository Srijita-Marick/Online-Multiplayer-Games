package networking.requestMessages;

/**
 * A record object for requests to forfeit a match.
 * @param playerID ID of the player who would like to forfeit
 */
public record ForfeitMatch(Integer playerID) {
}
