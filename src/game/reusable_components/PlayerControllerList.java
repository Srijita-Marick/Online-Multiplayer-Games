package game.reusable_components;

import java.util.ArrayList;

public class PlayerControllerList extends ArrayList<PlayerController> {
    int currentIndex = 0;

    public PlayerControllerList(int initialCapacity) {
        super(initialCapacity);
    }

    public PlayerController current() {
        return this.get(currentIndex);
    }

    public PlayerController next() {
        currentIndex = (currentIndex + 1) % this.size();
        return this.get(currentIndex);
    }

    public PlayerController previous() {
        currentIndex = (currentIndex - 1) % this.size();
        return this.get(currentIndex);
    }
}
