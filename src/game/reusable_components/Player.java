package game.reusable_components;

public abstract class Player implements Team {
    private Enum<Teams> team;
    private AbstractPiece selectedPiece;

    public AbstractPiece getSelectedPiece() {
        return selectedPiece;
    }

    public void setSelectedPiece(AbstractPiece selectedPiece) {
        this.selectedPiece = selectedPiece;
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
