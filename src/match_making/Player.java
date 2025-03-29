package match_making;

public class Player {
    private int ID;
    private int ELO;

    public int getID() {
        return ID;
    }

    public int getELO() {
        return ELO;
    }

    public Player(int ID, int ELO) {
        this.ID = ID;
        this.ELO = ELO;
    }
}
