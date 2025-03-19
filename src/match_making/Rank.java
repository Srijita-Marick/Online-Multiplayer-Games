package match_making;

public enum Rank {

    //ELO rank name
    BRONZE(0,99),
    SILVER(100,199),
    GOLD(200,299),
    PLATINUM(300,399),
    EMERALD(400,499),
    DIAMOND(500,599);

    //ENUM ELO variable
    private final int minimumELO;
    private final int maximumELO;

    Rank(int minimumELO,int maximumELO){
        this.minimumELO = minimumELO;
        this.maximumELO = maximumELO;
    }

    //Return minimum ELO
    public int getMinimumELO(){
        return this.minimumELO;
    }

    //Return maximum ELO
    public int getMaximumELO(){
        return this.maximumELO;
    }
}
