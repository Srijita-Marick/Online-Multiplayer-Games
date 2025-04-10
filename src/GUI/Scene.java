package GUI;

import networking.Client;

import javax.swing.*;
import javax.swing.plaf.basic.BasicScrollBarUI;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;

public abstract class Scene extends JPanel {
//    public Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();

    public JPanel buttonPanel = new JPanel();
    public JButton libraryButton = new JButton();
    public JButton homepageButton = new JButton();
    public JButton socialButton = new JButton();
    public JButton settingsButton = new JButton();

    protected final Client client;

    public Scene(Client client) {
        setSize(Toolkit.getDefaultToolkit().getScreenSize());
        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                resizeComponents();
                assignImages();
            }
        });
        setLayout(new GridLayout(1, 1));
        this.client = client;
    }

    /**
     * Create a button with a set size.
     * @param name button name.
     * @param width button width.
     * @param height button height.
     * @return the new button.
     */
    public JButton createButton(String name, int width, int height) {
        JButton button = new JButton();
        button.setPreferredSize(new Dimension(width, height));
        button.setName(name);
        button.setFocusable(false);
        button.setBackground(CustomColor.DARK_BLUE_1);

        return button;
    }

    /**
     * Create a button without a set size.
     * @param name button name.
     * @return the new button.
     */
    public JButton createButton(String name) {
        JButton button = new JButton();
        button.setName(name);
        button.setFocusable(false);
        button.setBackground(CustomColor.DARK_BLUE_1);

        return button;
    }

    /**
     * Initializes menu buttons related to scene switching used in game library and profile scenes.
     */
    public void initializeMenuButtons() {
        buttonPanel.setLayout(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.setBackground(CustomColor.BLUE_2);

        int buttonSize = (int) (this.getHeight() * 0.0925);

        libraryButton = createButton("Library", buttonSize, buttonSize);
        homepageButton = createButton("Homepage", buttonSize, buttonSize);
        socialButton = createButton("Social", buttonSize, buttonSize);
        settingsButton = createButton("Settings", buttonSize, buttonSize);

        buttonPanel.add(libraryButton);
        buttonPanel.add(homepageButton);
        buttonPanel.add(socialButton);
        buttonPanel.add(settingsButton);
    }

    /**
     * Initializes menu button listeners related to scene switching used in game library and profile scenes.
     */
    public void setupMenuButtonListeners() {
        libraryButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateScene();
                showScene(App.GAME_LIBRARY);
            }
        });

        homepageButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateScene();
                showScene(App.PROFILE_HOME);
            }
        });

        socialButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateScene();
                showScene(App.PROFILE_SOCIAL);
            }
        });

        settingsButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateScene();
                showScene(App.PROFILE_SETTINGS);

            }
        });
    }

    /**
     * Adds Images to the menu buttons related to scene switching used in game library and profile scenes.
     */
    public void addMenuButtonImages() {
        settingsButton.setIcon(getButtonImage("SettingButton.png", settingsButton.getWidth(), settingsButton.getHeight()));
        socialButton.setIcon(getButtonImage("SocialButton.png", socialButton.getWidth(), socialButton.getHeight()));
        homepageButton.setIcon(getButtonImage("ProfileButton.png", homepageButton.getWidth(), homepageButton.getHeight()));
        libraryButton.setIcon(getButtonImage("GameLibraryButton.png", libraryButton.getWidth(), libraryButton.getHeight()));
    }

    /**
     * Gets an image from the images folder which can then be added to components.
     * @param fileName name of the image.
     * @param width width to size image to.
     * @param height height to size image to.
     * @return the resized image.
     */
    public ImageIcon getButtonImage(String fileName, int width, int height) {
        ImageIcon original = new ImageIcon("src/GUI/images/" + fileName);
        ImageIcon resized = new ImageIcon(original.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH));
        return resized;
    }

    /**
     * Replaces built in scrollbars with custom one.
     */
    public void editUIScrollPane(JScrollPane scrollPane) {
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        scrollPane.getVerticalScrollBar().setBlockIncrement(32);

        scrollPane.getVerticalScrollBar().setUI(new BasicScrollBarUI() {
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
     * Get access to the top level of the application.
     * @return a reference to the top level of the application.
     */
    protected App getApp() {
        return (App) getTopLevelAncestor();
    }

    /**
     * Gets the size of the top level of the application.
     * @return a Dimension object which is the size of the top level of the application.
     */
    protected Dimension getAppSize() {
        return getApp().getSize();
    }

    /**
     * Call this method to show/swap scenes.
     * <br>
     * This method should be used in some action listener. E.g., for a button or keyboard input.
     * @param title the title of the scene to swap to
     *              <br> (refer to constant Strings declared in the top level of the application)
     */
    protected void showScene(String title) {
        getApp().showScene(title);
    }

//    protected void removeScene(String title) {
//        getApp().
//    }

    /**
     * Call this method to launch a leaderBoard.
     * @param game the game to launch
     */
    protected void launchLeaderboard(String game) {
        getApp().add(new LeaderboardScene(client, game), "L"+game);
        showScene("L"+game);
    }

    /**
     * Method for initializing the components of a scene.
     * <p>
     *
     * </p>
     * Some of the scenes had this method, and it seemed like a nice way to split up some of the code so it is more readable.
     */
    protected abstract void initializeComponents();

    /**
     * Method for resizing the components for a scene.
     * <p>
     *
     * </p>
     */
    protected abstract void resizeComponents();

    /**
     * used to update the scene
     */
    protected abstract void updateScene(); // TODO Bug where it only updates the scene when you click off the scene

    /**
     * Method for initializing the listeners for a scene.
     * <p>
     *
     * </p>
     * Some of the scenes had this method, and it seemed like a nice way to split up some of the code so it is more readable.
     */
    protected abstract void setupListeners();

    /**
     * Method for assigning images
     * <p>
     *
     * </p>
     * Some of the scenes had this method, and it seemed like a nice way to split up some of the code so it is more readable.
     */
    protected abstract void assignImages();

    /*
    TODO: It would be good to add an abstract method for setting the size of scene components
     in relation to the result of getParent() or some constants when a parent is not available. (getParent() == null)
    Motivation: size cannot always be set on construction using the getParent() method,
    because a scene may not always have access to a parent reference, particularly not during initial construction.
    SO: if there were an updateSize() method or something of the like it would be helpful to call that method
    on componentResized events (see the addComponentListener chunk of code in the constructor for Scene above).
    And in the updateSize() method, it could check if there is a parent available, and if so,
    size and space the components in the scene in relation to that parent, and if no parent is available,
    size and space the components in the scene in relation to some constants.
     */
}
