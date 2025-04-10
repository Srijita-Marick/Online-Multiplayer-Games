package GUI;

import networking.Client;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GameOverScene extends Scene{
    private JLabel gameEndBackground;
    private JPanel gameOverPanel;
    private ImageIcon victoryBG;
    private ImageIcon lossBG;
    private JButton continueButton;

    private boolean victory;

    public GameOverScene(Client client, boolean victory) {
        super(client);

        this.victory = victory;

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
        setLayout(new BorderLayout());
        setBackground(CustomColor.BLUE_2);

        continueButton.setName("Continue");
        continueButton.setBackground(CustomColor.GREEN_2);

        add(gameEndBackground, BorderLayout.CENTER);
        add(continueButton, BorderLayout.SOUTH);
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
                // TODO set scene to game library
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
        if (victory) {
            victoryBG = getButtonImage("src/GUI/images/VictoryBG.png", this.getWidth(), this.getHeight());
            gameEndBackground.setIcon(victoryBG);
        } else {
            lossBG = getButtonImage("src/GUI/images/LossBG.png", this.getWidth(), this.getHeight());
            gameEndBackground.setIcon(victoryBG);
        }
    }
}
