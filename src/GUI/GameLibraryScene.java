package GUI;

import javax.swing.*;
import javax.swing.border.BevelBorder;
import javax.swing.border.LineBorder;
import javax.swing.plaf.basic.BasicScrollBarUI;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

/**
 * Represents a players game library where all games on the system can be found. A player can find a game by searching or
 * scrolling for it. When a game is selected it will take the player to the leaderboard scene where they can start the game.
 * The player can also go to their profile page from here.
 */
public class GameLibraryScene extends Scene {
    private JScrollPane gameScrollPane = new JScrollPane();


    private JPanel searchPanel = new JPanel();

    private JTextField gameSearchArea = new JTextField();
    private JPanel gamesPanel = new JPanel();




    private JPanel buttonPanel = new JPanel();

    private JButton libraryButton = new JButton();
    private JButton homepageButton = new JButton();
    private JButton socialButton = new JButton();
    private JButton settingsButton = new JButton();



    private ArrayList<String> gameNames = new ArrayList<>();
    /**
     * Base constructor
     */
    public GameLibraryScene() {
        gameNames.add("ChessGamePreview");
        gameNames.add("TicTacToeGamePreview");
        gameNames.add("ConnectFourGamePreview");
        gameNames.add("ComingSoonGamePreview");

        initializeComponents();
        setupListeners();
    }

    /**
     * Initializes the base information of components
     */
    @Override
    protected void initializeComponents() {
        setBackground(CustomColor.BLUE_2);
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder((int) (this.getHeight() * 0.02), (int) (this.getWidth() * 0.02), (int) (this.getHeight() * 0.02), (int) (this.getWidth() * 0.02)));

        buttonPanel.setLayout(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.setBackground(CustomColor.BLUE_2);

        int buttonSize = (int) (this.getHeight() * 0.0925);

        libraryButton = createSquareButton("Library", buttonSize, buttonSize);
        libraryButton.setBorder(new LineBorder(CustomColor.DARK_BLUE_2, 3));
        homepageButton = createSquareButton("Homepage", buttonSize, buttonSize);
        socialButton = createSquareButton("Social", buttonSize, buttonSize);
        settingsButton = createSquareButton("Settings", buttonSize, buttonSize);

        System.out.println(libraryButton.getWidth());

        buttonPanel.add(libraryButton);
        buttonPanel.add(homepageButton);
        buttonPanel.add(socialButton);
        buttonPanel.add(settingsButton);

        searchPanel.setLayout(new BorderLayout());
        searchPanel.setBorder(BorderFactory.createEmptyBorder((int) (this.getHeight() * 0.02), (int) (this.getWidth() * 0.02), (int) (this.getHeight() * 0.02), (int) (this.getWidth() * 0.02)));
        searchPanel.setBackground(CustomColor.BLUE_2);

        gameSearchArea.setBackground(CustomColor.WHITE_1);
        gameSearchArea.setFont(new Font("", Font.PLAIN, 30));

        gamesPanel.setBackground(CustomColor.BLUE_1);
        gamesPanel.setLayout(new GridLayout(0, 3, (int) (this.getWidth() * 0.01), (int) (this.getWidth() * 0.01)));
        gamesPanel.setBorder(BorderFactory.createEmptyBorder((int) (this.getHeight() * 0.02), (int) (this.getWidth() * 0.01), (int) (this.getHeight() * 0.30), 0));

        // Create buttons for the gamesPanel
        for (String name: gameNames) {
                JButton gameButton = createSquareButton(name);
                gamesPanel.add(gameButton);
        }

        gameScrollPane = new JScrollPane(gamesPanel);
        gameScrollPane.setBackground(CustomColor.BLUE_2);
        gameScrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        gameScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        gameScrollPane.setBorder(new BevelBorder(1, CustomColor.DARK_BLUE_2, CustomColor.DARK_BLUE_1));
        editUIComponents();

        searchPanel.add(gameSearchArea, BorderLayout.NORTH);
        searchPanel.add(gameScrollPane, BorderLayout.CENTER);

        add(buttonPanel, BorderLayout.NORTH);
        add(searchPanel, BorderLayout.CENTER);
    }

    private static JButton createSquareButton(String name, int width, int height) {
        JButton button = new JButton();
        button.setPreferredSize(new Dimension(width, height));
        button.setName(name);
        button.setFocusable(false);
        return button;
    }

    private static JButton createSquareButton(String name) {
        JButton button = new JButton();
        button.setName(name);
        button.setFocusable(false);
        return button;
    }

    private void assignImages() {
        try {
            settingsButton.setIcon(getButtonImage("SettingButton.png", settingsButton.getWidth(), settingsButton.getHeight()));
            socialButton.setIcon(getButtonImage("SocialButton.png", socialButton.getWidth(), socialButton.getHeight()));
            homepageButton.setIcon(getButtonImage("ProfileButton.png", homepageButton.getWidth(), homepageButton.getHeight()));
            libraryButton.setIcon(getButtonImage("GameLibraryButton.png", libraryButton.getWidth(), libraryButton.getHeight()));

            for (Component component : gamesPanel.getComponents()) {
                JButton button = (JButton) component;
                button.setIcon(getButtonImage( button.getName() + ".png", button.getWidth(), button.getHeight()));
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    private ImageIcon getButtonImage(String fileName, int width, int height) {
            ImageIcon original = new ImageIcon("src/GUI/images/" + fileName);
            ImageIcon resized = new ImageIcon(original.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH));
            return resized;
    }



    @Override
    protected void resizeComponents() {
        int numCols = 3;
        int buttonSize = (int) ((double) gameScrollPane.getWidth() / numCols - gameScrollPane.getVerticalScrollBar().getWidth() - this.getWidth() * 0.02);
        for (Component button : gamesPanel.getComponents()) {
            if (button instanceof JButton) {
                button.setPreferredSize(new Dimension(buttonSize, buttonSize));
                button.revalidate();
            }
        }

        gamesPanel.setBorder(BorderFactory.createEmptyBorder((int) (this.getHeight() * 0.02), (int) (this.getWidth() * 0.01), (int) (this.getHeight() * 0.30), 0));
    }


    /**
     * Adds specific listeners to certain swing items
     */
    @Override
    protected void setupListeners() {
        gameScrollPane.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                resizeComponents();
                assignImages();
            }
        });

        libraryButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                swapScene(Window.GAME_LIBRARY);
            }
        });

        homepageButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                swapScene(Window.PROFILE_HOME);
            }
        });

        socialButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                swapScene(Window.PROFILE_SOCIAL);
            }
        });

        settingsButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                swapScene(Window.PROFILE_SETTINGS);
            }
        });
    }





        /*
            gameLibraryPanel = new JPanel();
            gameLibraryPanel.setBackground(CustomColor.BLUE_2);
            gameLibraryPanel.setLayout(null);

            // Games Panel Height = (scroll panel height) * ( top/bot padding + (button height and padding + (number of rows of containing at most 3 buttons)))

            gamesPanel = new JPanel();
            gamesPanel.setBackground(CustomColor.BLUE_1);
            gamesPanel.setLayout(null);


            scrollPane = new JScrollPane(gamesPanel);
            scrollPane.setBorder(null);
            scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);


            gameSearchArea = new JTextField();

            gameSearchArea.setBackground(CustomColor.WHITE_1);
            gameSearchArea.setFont(new Font("", Font.PLAIN, (int) (gameSearchArea.getHeight() * 0.80)));
            gameSearchArea.setForeground(CustomColor.GRAY);
            gameSearchArea.setText("search");


            settingButton = new JButton();


            ImageIcon settingButtonImage = new ImageIcon("src/GUI/images/SettingButton.png");
            ImageIcon resizedSettingButtonImage = new ImageIcon(settingButtonImage.getImage().getScaledInstance(settingButton.getWidth(), settingButton.getHeight(), Image.SCALE_SMOOTH));
            settingButton.setIcon(resizedSettingButtonImage);

            socialButton = new JButton();

            /*ImageIcon socialButtonImage = new ImageIcon("src/GUI/images/SocialButton.png");
            ImageIcon resizedSocialButtonImage = new ImageIcon(socialButtonImage.getImage().getScaledInstance(socialButton.getWidth(), socialButton.getHeight(), Image.SCALE_SMOOTH));
            socialButton.setIcon(resizedSocialButtonImage);

            profileButton = new JButton();

            ImageIcon profileButtonImage = new ImageIcon("src/GUI/images/ProfileButton.png");
            ImageIcon resizedProfileButtonImage = new ImageIcon(profileButtonImage.getImage().getScaledInstance(profileButton.getWidth(), profileButton.getHeight(), Image.SCALE_SMOOTH));
            profileButton.setIcon(resizedProfileButtonImage);


            gameLibraryButton = new JButton();

            ImageIcon gameLibraryButtonImage = new ImageIcon("src/GUI/images/GameLibraryButton.png");
            ImageIcon resizedGameLibraryButtonImage = new ImageIcon(gameLibraryButtonImage.getImage().getScaledInstance(gameLibraryButton.getWidth(), gameLibraryButton.getHeight(), Image.SCALE_SMOOTH));
            gameLibraryButton.setIcon(resizedGameLibraryButtonImage);
            gameLibraryButton.setBorder(BorderFactory.createLineBorder(CustomColor.WHITE_2, 3));



            gameLibraryPanel.add(settingButton);
            gameLibraryPanel.add(socialButton);
            gameLibraryPanel.add(profileButton);
            gameLibraryPanel.add(gameLibraryButton);

            gameLibraryPanel.add(gameSearchArea);
            gameLibraryPanel.add(scrollPane);
            //addGameSelectButtons(gameNames);

            this.add(gameLibraryPanel);

             */



        /*
        settingButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
//                gameLibraryPanel.setVisible(false);
//                new ProfileSettingsScene(); // TODO Temporary panel switch method remove later.
                swapScene(GUI.Window.PROFILE_SETTINGS);
            }
        });

        socialButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
//                gameLibraryPanel.setVisible(false);
//                new ProfileSocialScene(); // TODO Temporary panel switch method remove later.
                swapScene(GUI.Window.PROFILE_SOCIAL);
            }
        });

        profileButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
//                gameLibraryPanel.setVisible(false);
//                new ProfileHomepageScene(); // TODO Temporary panel switch method remove later.
                swapScene(GUI.Window.PROFILE_HOME);
            }
        });

        gameLibraryButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
//                gameLibraryPanel.setVisible(false);
//                new GameLibraryScene(); // TODO Temporary panel switch method remove later.
                swapScene(GUI.Window.GAME_LIBRARY);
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
                    findGameSearchResults();
                }
            }
        });

         */



/**
 * Replaces built in scrollbar with custom one.
 */
    private void editUIComponents() {
        gameScrollPane.getVerticalScrollBar().setUnitIncrement(16);
        gameScrollPane.getVerticalScrollBar().setBlockIncrement(32);

        gameScrollPane.getVerticalScrollBar().setUI(new BasicScrollBarUI() {
            @Override
            protected void configureScrollBarColors() {
                this.thumbColor = CustomColor.DARK_BLUE_1; // the bar that moves
                this.trackColor = CustomColor.BLUE_1; // the track for the bar
            }
            @Override
            protected JButton createDecreaseButton(int orientation) {
                // Remove the bottom button of scroll bar
                return setButtonSizeZero();
            }

            @Override
            protected JButton createIncreaseButton(int orientation) {
                // Remove the top button of scroll bar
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


    /**
     * Displays the game select buttons that fit the users search results
     */
 /*
    private void findGameSearchResults() {
        String enteredText = gameSearchArea.getText();

        ArrayList<JButton> visibleButtons = new ArrayList<>();

        for (JButton gameSelectButton : gameSelectButtons) {
            if (!gameSelectButton.getName().toLowerCase().contains(enteredText.toLowerCase().replace(" ", ""))) {
                gameSelectButton.setVisible(false);
            } else {
                visibleButtons.add(gameSelectButton);
            }
        }

        double gamesPanelHeight = (this.getWidth() * 0.75) * (0.050 + (0.325 * (Math.ceil((double) visibleButtons.size() / 3))));
        gamesPanel.setPreferredSize(new Dimension(0, (int) gamesPanelHeight));
        //displayGameSelectButtons(visibleButtons);
    }
*/
    /**
     * Adds a game select buttons for each game
     *
     * @param gameNames: list of games names to be displayed
     */
    /*
    private void addGameSelectButtons(ArrayList<String> gameNames) {
        double dimension = (double) scrollPane.getWidth() * 0.3;

        for (String gameName : gameNames) {
            JButton gameSelectButton = createButton(gameName + "GamePreview",0.0, 0.0, dimension, dimension);
            gameSelectButtons.add(gameSelectButton);
            gamesPanel.add(gameSelectButton);

        }

        displayGameSelectButtons(gameSelectButtons);
    }

     */

    /**
     * Displays buttons in the game select area
     *
     * @param buttons: list of buttons to display
     */
    /*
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

     */

    /**
     * Creates a button
     *
     * @param name: name of button
     * @param x: x coordinate of button
     * @param y: y coordinate of button
     * @param width: width of button
     * @param height: height of button
     */
    /*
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

     */

    /**
     * Replaces built in scrollbar with custom one.
     */
    /*
    private void editUIComponents() {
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

     */
}
