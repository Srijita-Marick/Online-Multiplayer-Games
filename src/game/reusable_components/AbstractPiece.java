package game.reusable_components;

public abstract class AbstractPiece implements Team {
    private int x;
    private int y;
    private Enum<Teams> team;

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    @Override
    public Enum<Teams> getTeam() {
        return this.team;
    }

    @Override
    public boolean setTeam(Enum<Teams> team) {
        this.team = team;
        return true;
    }
}
