package match_making;

public class PlayerNotFoundException extends RuntimeException {
    private static final long serialVersionUID = 452947297L;


    public PlayerNotFoundException(String message) {
        super(message);
    }
}
