import GUI.App;

public class Main {
    public static void main(String[] args) {
        try {
            App app = new App();
        } catch (RuntimeException e) {
            System.err.println("Error: " + e);
            System.exit(769);
        }
    }
}