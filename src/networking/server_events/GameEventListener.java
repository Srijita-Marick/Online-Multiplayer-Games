package networking.server_events;

import java.util.EventListener;

public interface GameEventListener extends EventListener {
    public void chatMessageReceived(ChatMessageEvent e);

    public void gameStateChanged(GameStateEvent e);

    public void exceptionOccurred(ServerExceptionEvent e);
}
