package GUI;

import javax.swing.*;
import javax.swing.plaf.basic.BasicScrollBarUI;
import java.awt.*;
import java.awt.Window;
import java.awt.event.*;
import java.util.ArrayList;

/**
 * Represents a players game library where all games on the system can be found. A player can find a game by searching or
 * scrolling for it. When a game is selected it will take the player to the leaderboard scene where they can start the game.
 * The player can also go to their profile page from here.
 */
public class GameLibraryScene extends Scene {
    private JPanel gameLibraryPanel;
    private ArrayList<JButton> gameSelectButtons = new ArrayList<>();
    private JPanel gamesPanel;
    private JScrollPane scrollPane;
    private JButton profileButton;
    private JTextField gameSearchArea;
    private ArrayList<String> gameNames = new ArrayList<>();

    /**
     * Base constructor
     *
     * @param window: the window to add swing elements to
     */
    public GameLibraryScene(Window window) {
        gameNames.add("Chess");
        gameNames.add("TicTacToe");
        gameNames.add("ConnectFour");
        gameNames.add("ComingSoon");

        initializeComponents(window);
        setupListeners(window);
    }

    /**
     * Initializes the base information of components
     *
     * @param window: the window to add swing elements to
     */
    private void initializeComponents(Window window) {
        gameLibraryPanel = new JPanel();
        gameLibraryPanel.setBounds(0, 0, window.getWidth(), window.getHeight());
        gameLibraryPanel.setBackground(CustomColor.BLUE_2);
        gameLibraryPanel.setLayout(null);

        // Games Panel Height = (scroll panel height) * ( top/bot padding + (button height and padding + (number of rows of containing at most 3 buttons)))
        double gamesPanelHeight = (window.getWidth() * 0.75) * (0.050 + (0.325 * (Math.ceil((double) gameNames.size() / 3))));
        gamesPanel = new JPanel();
        gamesPanel.setBackground(CustomColor.BLUE_1);
        gamesPanel.setLayout(null);
        gamesPanel.setPreferredSize(new Dimension(0, (int) gamesPanelHeight));

        // Allows the JPanel to scroll
        scrollPane = new JScrollPane(gamesPanel);
        scrollPane.setBorder(null);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        scrollPane.setBounds((int) (window.getWidth() * 0.125), (int) (window.getHeight() * 0.25), (int) (window.getWidth() * 0.75), (int) (window.getHeight() * 0.75)); // Fill the container
        createUIComponents(); // Changes scroll bar to have a custom look

        gameSearchArea = new JTextField();
        gameSearchArea.setBounds((int) (window.getWidth() * 0.25), (int) (window.getHeight() * 0.15), (int) (window.getWidth() * 0.50), (int) (window.getHeight() * 0.05));
        gameSearchArea.setBackground(CustomColor.WHITE_1);
        // TODO choose and set the font
        gameSearchArea.setFont(new Font("", Font.PLAIN, (int) (gameSearchArea.getHeight() * 0.80)));
        gameSearchArea.setForeground(CustomColor.GRAY);
        gameSearchArea.setText("search");

        profileButton = createButton("ProfileButton", window.getWidth() * 0.92, window.getWidth() * 0.01, window.getWidth() * 0.06, window.getWidth() * 0.06);

        gameLibraryPanel.add(gameSearchArea);
        gameLibraryPanel.add(profileButton);
        gameLibraryPanel.add(scrollPane);
        addGameSelectButtons(gameNames);

        window.add(gameLibraryPanel);
    }


    /**
     * Adds specific listeners to certain swing items
     *
     * @param window: the window to add listeners to
     */
    private void setupListeners(Window window) {
        profileButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println(profileButton.getName());
                // TODO switch between panels
            }
        });

        gameSearchArea.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (gameSearchArea.getText().equals("search")) {
                    gameSearchArea.setText("");
                    gameSearchArea.setForeground(Color.BLACK);
                }
            }
        });

        gameSearchArea.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                // Check if the pressed key is the Enter key
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    displayGameSearchResults(window);
                }
            }
        });
    }


    /**
     * Displays the game select buttons that fit the users search results
     *
     * @param window: the window to add info to
     */
    private void displayGameSearchResults(Window window) {
        String enteredText = gameSearchArea.getText();

        ArrayList<JButton> visibleButtons = new ArrayList<>();

        for (JButton gameSelectButton : gameSelectButtons) {
            if (!gameSelectButton.getName().toLowerCase().contains(enteredText.toLowerCase().replace(" ", ""))) {
                gameSelectButton.setVisible(false);
            } else {
                visibleButtons.add(gameSelectButton);
            }
        }

        double gamesPanelHeight = (window.getWidth() * 0.75) * (0.050 + (0.325 * (Math.ceil((double) visibleButtons.size() / 3))));
        gamesPanel.setPreferredSize(new Dimension(0, (int) gamesPanelHeight));
        displayGameSelectButtons(visibleButtons);
    }

    /**
     * Adds a game select buttons for each game
     *
     * @param gameNames: list of games names to be displayed
     */
    private void addGameSelectButtons(ArrayList<String> gameNames) {
        double dimension = (double) scrollPane.getWidth() * 0.3;

        for (String gameName : gameNames) {
            JButton gameSelectButton = createButton(gameName + "GamePreview",0.0, 0.0, dimension, dimension);
            gameSelectButtons.add(gameSelectButton);
            gamesPanel.add(gameSelectButton);

        }

        displayGameSelectButtons(gameSelectButtons);
    }

    /**
     * Displays buttons in the game select area
     *
     * @param buttons: list of buttons to display
     */
    private void displayGameSelectButtons(ArrayList<JButton> buttons) {
        double positionOffsetX = 0.025;
        double positionOffsetY = 0.025;
        double x = (double) scrollPane.getWidth() * positionOffsetX;
        double y = (double) scrollPane.getWidth() * positionOffsetY;

        for (int i = 0; i < buttons.size(); i++) {
            if (i % 3 == 0 && i > 0) {
                positionOffsetX = 0.025;
                x = (double) scrollPane.getWidth() * positionOffsetX;
                positionOffsetY += 0.325;
                y = (double) scrollPane.getWidth() * positionOffsetY;
            }

            buttons.get(i).setLocation((int) x, (int) y);
            buttons.get(i).setVisible(true);

            positionOffsetX += 0.325;
            x = (double) scrollPane.getWidth() * positionOffsetX;
        }
    }

    /**
     * Creates a button
     *
     * @param name: name of button
     * @param x: x coordinate of button
     * @param y: y coordinate of button
     * @param width: width of button
     * @param height: height of button
     */
    public JButton createButton(String name, double x, double y, double width, double height) {
        ImageIcon originalImage = new ImageIcon("src/GUI/images/" + name + ".png");
        ImageIcon resizedImage = new ImageIcon(originalImage.getImage().getScaledInstance((int) width, (int) height, Image.SCALE_SMOOTH));
        JButton button = new JButton(resizedImage);
        button.setBounds((int) x, (int)y, (int) width, (int) height);
        button.setFocusable(false);
        button.setName(name);

        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println(button.getName());
                // TODO switch between panels
            }
        });

        return button;
    }

    /**
     * Replaces built in scrollbar with custom one.
     */
    private void createUIComponents() {
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        scrollPane.getVerticalScrollBar().setBlockIncrement(32);

        scrollPane.getVerticalScrollBar().setUI(new BasicScrollBarUI() {
            @Override
            protected void configureScrollBarColors() {
                this.thumbColor = CustomColor.DARK_BLUE_1; // the bar that moves
                this.trackColor = CustomColor.BLUE_1; // the track for the bar
                this.scrollBarWidth = (int) (scrollPane.getWidth() * 0.015);
            }
            @Override
            protected JButton createDecreaseButton(int orientation) {
                // Remove the bottom button of scroll panel
                return setButtonSizeZero();
            }

            @Override
            protected JButton createIncreaseButton(int orientation) {
                // Remove the top button of scroll panel
                return setButtonSizeZero();
            }

            private JButton setButtonSizeZero() {
                // Set the button size to 0 so it essentially dne
                JButton button = new JButton();
                button.setPreferredSize(new Dimension(0, 0));
                return button;
            }
        });
    }
}
