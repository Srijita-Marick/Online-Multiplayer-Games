package game.universal;

public interface Team {
    public Enum<Teams> getTeam();
    public boolean setTeam(Enum<Teams> team);
}
