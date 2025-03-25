package match_making;

public class Player {
    public int ID;
    public int ELO;
    public String status;
    public Player(int ID, int ELO, String status) {
        this.ID = ID;
        this.ELO = ELO;
        this.status = status;
    }
}
