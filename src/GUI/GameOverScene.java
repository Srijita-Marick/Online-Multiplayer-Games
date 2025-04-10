package GUI;

import networking.Client;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class GameOverScene extends Scene{
    private static final String VICTORY_BG;
    private static final String WINNER_BG;

    private JPanel gameEndBackground = new JPanel();
    private JPanel gameOverPanel = new JPanel();
    //private ImageIcon victoryBG;
    //private ImageIcon lossBG;
    private JButton continueButton = new JButton();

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
        continueButton.setText("Continue");
        continueButton.setBackground(CustomColor.GREEN_2);

        gameOverPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
        gameOverPanel.add(continueButton);

        gameEndBackground.setLayout(new GridLayout(1, 1));
        ImageIcon background;
        if (victory) {
            background = new ImageIcon();
        } else {
            background = new ImageIcon();
        }

        add(gameEndBackground, BorderLayout.CENTER);
        add(gameOverPanel, BorderLayout.SOUTH);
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
                showScene(App.GAME_LIBRARY);
//                getApp().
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
        /*
        if (victory) {
            BufferedImage victoryBG = ImageIO.read(new File("src/GUI/images/VictoryBG.png"));
            JLabel picLabel = new JLabel(new ImageIcon(victoryBG));
            gameEndBackground.add(picLabel);
        } else {
            BufferedImage lossBG = ImageIO.read(new File("src/GUI/images/LossBG.png"));
            JLabel picLabel = new JLabel(new ImageIcon(lossBG));
            gameEndBackground.add(picLabel);
        }

         */
    }
}
