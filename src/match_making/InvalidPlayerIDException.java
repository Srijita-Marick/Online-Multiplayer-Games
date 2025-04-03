package match_making;

public class InvalidPlayerIDException extends RuntimeException {
    private static final long serialVersionUID = 452947297L;


    public InvalidPlayerIDException(String message) {
        super(message);
    }
}
