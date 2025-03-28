package networking;

import match_making.Match;

public class MatchSynchronizer extends GameServerManager{
    // This is MatchSynchronizer Class

    public MatchSynchronizer() { // Constructor
        super();
    }

    public void synchronizeMatchStates(Match match) {
        System.out.println("Synchronizing match state for " + match);
    }
}
