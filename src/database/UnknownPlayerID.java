package database;

public class UnknownPlayerID extends Exception {
    private static final long serialVersionUID = 3842176950L;

    /**
     * Create an exception without an error message
     */
    public UnknownPlayerID(){}

    /**
     *Create an exception with an error message
     *
     * @param message
     *          The error message to use
     */

    public UnknownPlayerID(String message) {
        super(message);
    }
}
