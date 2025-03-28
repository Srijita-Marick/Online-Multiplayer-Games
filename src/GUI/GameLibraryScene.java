package GUI;

import javax.swing.*;
import javax.swing.plaf.basic.BasicScrollBarUI;
import java.awt.*;
import java.awt.Window;
import java.awt.event.*;
import java.util.ArrayList;

public class GameLibraryScene extends Scene {

    // TODO simplify and optimize code as I did a very bad job of doing that. My apologies for the spaghetti code everyone

    // TODO apply proper color design and pixel art where applicable

    private JPanel gameLibraryPanel;
    private ArrayList<JButton> gameSelectButtons = new ArrayList<>();
    private JPanel gamesPanel;
    private JScrollPane scrollPane;

    public GameLibraryScene(Window window) {

        gameLibraryPanel = new JPanel();
        gameLibraryPanel.setBounds(0, 0, window.getWidth(), window.getHeight());
        gameLibraryPanel.setBackground(CustomColor.LIGHTORANGE);
        gameLibraryPanel.setLayout(null);

        ArrayList<String> gameNames = new ArrayList<>();

        gameNames.add("Chess");
        gameNames.add("TicTacToe");
        gameNames.add("ConnectFour");
        gameNames.add("ComingSoon");

        // JPanel containing buttons to take you to games
        gamesPanel = new JPanel();
        gamesPanel.setBackground(CustomColor.ORANGE);
        gamesPanel.setLayout(null);

        // gamesPanelHeight = (scroll panel height) * ( top/bot padding + (button height and padding + (number of rows of containing at most 3 buttons)))
        double gamesPanelHeight = (window.getWidth() * 0.75) * (0.050 + (0.325 * (Math.ceil((double) gameNames.size() / 3))));
        gamesPanel.setPreferredSize(new Dimension(0, (int) gamesPanelHeight));

        // Allows the JPanel to scroll
        scrollPane = new JScrollPane(gamesPanel);
        scrollPane.setBorder(null);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        scrollPane.setBounds((int) (window.getWidth() * 0.125), (int) (window.getHeight() * 0.25), (int) (window.getWidth() * 0.75), (int) (window.getHeight() * 0.75)); // Fill the container

        changeScrollBarUI(); // Changes scroll bar to have a custom look

        addGameSelectButtons(gameNames); // add buttons to the game select area

        gameLibraryPanel.add(scrollPane);


        // TODO replace with a create button function call, probably redo the existing one.
        JButton profileButton = new JButton();
        profileButton.setBounds((int) (window.getWidth() * 0.92), (int) (window.getWidth() * 0.01), (int) (window.getWidth() * 0.06), (int) (window.getWidth() * 0.06));
        profileButton.setFocusable(false);
        profileButton.setName("Profile");
        ImageIcon originalImage = new ImageIcon("src/GUI/images/toProfileButton.png");
        ImageIcon resizedImage = new ImageIcon(originalImage.getImage().getScaledInstance(profileButton.getWidth(), profileButton.getHeight(), Image.SCALE_SMOOTH));
        profileButton.setIcon(resizedImage);

        profileButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println(profileButton.getName());
            }
        });

        gameLibraryPanel.add(profileButton);

        // TODO give TextFields it's own function.
        TextField gameSearchArea = new TextField();
        gameSearchArea.setBounds((int) (window.getWidth() * 0.25), (int) (window.getHeight() * 0.15), (int) (window.getWidth() * 0.50), (int) (window.getHeight() * 0.05));
        gameSearchArea.setBackground(CustomColor.LIGHTGREEN);
        gameSearchArea.setFont(new Font("", Font.PLAIN, (int) (gameSearchArea.getHeight() * 0.80)));
        gameSearchArea.setText("search");

        gameSearchArea.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (gameSearchArea.getText().equals("search")) {
                    gameSearchArea.setText("");
                }
            }
        });

        gameSearchArea.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                // Check if the pressed key is the Enter key
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    String enteredText = gameSearchArea.getText();

                    ArrayList<JButton> visibleButtons = new ArrayList<>();

                    // TODO bug where gamesPanel does not resize to fit the number of currently displayed buttons

                    for (JButton gameSelectButton : gameSelectButtons) {
                        if (!gameSelectButton.getName().toLowerCase().contains(enteredText.toLowerCase().replace(" ", ""))) {
                            gameSelectButton.setVisible(false);
                        } else {
                            visibleButtons.add(gameSelectButton);
                        }
                    }

                    displayGameSelectButtons(visibleButtons);
                }
            }
        });

        gameLibraryPanel.add(gameSearchArea);

        window.add(gameLibraryPanel);
    }


    private void addGameSelectButtons(ArrayList<String> gameNames) {
        double dimension = (double) scrollPane.getWidth() * 0.3;
        ArrayList<JButton> gameSelectButtons = new ArrayList<>();

        for (String gameName : gameNames) {
            JButton gameSelectButton = createGameButtons(gameName, dimension, dimension);
            gameSelectButtons.add(gameSelectButton);
            gamesPanel.add(gameSelectButton);
        }

        displayGameSelectButtons(gameSelectButtons);
    }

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

    public JButton createGameButtons(String name, double width, double height) {
        ImageIcon originalImage = new ImageIcon("src/GUI/images/" + name + "GamePreview.png");
        ImageIcon resizedImage = new ImageIcon(originalImage.getImage().getScaledInstance((int) width, (int) height, Image.SCALE_SMOOTH));
        JButton button = new JButton(resizedImage);
        button.setSize((int) width, (int) height);
        button.setFocusable(false);
        button.setName(name);

        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println(button.getName());
                // TODO switch between panels
            }
        });

        gameSelectButtons.add(button);

        return button;
    }


    private void changeScrollBarUI() {
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        scrollPane.getVerticalScrollBar().setBlockIncrement(32);

        scrollPane.getVerticalScrollBar().setUI(new BasicScrollBarUI() {
            @Override
            protected void configureScrollBarColors() {
                this.thumbColor = CustomColor.GREEN; // the bar that moves
                this.trackColor = CustomColor.ORANGE; // the track for the bar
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
