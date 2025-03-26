package networking;

import match_making.Match;

public class ClientHandler{
    // This is Client Handler Class

    public ClientHandler() { // Constructor
        super();
    }

    public void synchronizeMatchStates(Match match) {
        System.out.println("Synchronizing match state for " + match);
    }
}
