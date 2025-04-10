package GUI;

import networking.Client;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GameOverScene extends Scene{
    private JPanel gameOverPanel;
    private ImageIcon victoryBG;
    private ImageIcon lossBG;

    private JLabel labelToContinue;
    private JButton continueButton;

    private boolean wonGame = true;

    private int width = 1000;

    public GameOverScene(App app) {
        super(app.getClient());

        victoryBG = new ImageIcon("src/GUI/images/VictoryBG.png");
        lossBG = new ImageIcon("src/GUI/images/LossBG.png");

        initializeComponents();
        setupListeners();
    }

    /**
     * Method for initializing the components of a scene.
     * <p>
     *
     * </p>
     * Some of the scenes had this method, and it seemed like a nice way to split up some of the code so it is more readable.
     */
    @Override
    protected void initializeComponents() {

    }

    /**
     * Method for resizing the components for a scene.
     * <p>
     *
     * </p>
     */
    @Override
    protected void resizeComponents() {

    }

    @Override
    protected void updateScene() {

    }

    /**
     * Method for initializing the listeners for a scene.
     * <p>
     *
     * </p>
     * Some of the scenes had this method, and it seemed like a nice way to split up some of the code so it is more readable.
     */
    @Override
    protected void setupListeners() {
        continueButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("Continue pressed.");
                // You can switch scenes here like:
                // app.setScene(new MainMenuScene(app));
            }
        });
    }

    /**
     * Method for assigning images
     * <p>
     *
     * </p>
     * Some of the scenes had this method, and it seemed like a nice way to split up some of the code so it is more readable.
     */
    @Override
    protected void assignImages() {

    }
}
