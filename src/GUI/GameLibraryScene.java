package GUI;

import javax.swing.*;
import javax.swing.plaf.basic.BasicScrollBarUI;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.ArrayList;

public class GameLibraryScene extends Scene {

    private JPanel scenePanel;
    public GameLibraryScene(Window window) {
        scenePanel = createPanel(0, 0, window.getWidth(), window.getHeight(), CustomColor.LIGHTORANGE);

        // JPanel containing buttons to take you to games
        JPanel gameSelectPanel = new JPanel();
        gameSelectPanel.setBackground(CustomColor.ORANGE);
        gameSelectPanel.setLayout(null);
        gameSelectPanel.setPreferredSize(new Dimension(0, window.getWidth() / 2));

        // Allows the JPanel to scroll
        JScrollPane scrollPane = new JScrollPane(gameSelectPanel);
        scrollPane.setBorder(null);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        scrollPane.setBounds((int) (window.getWidth() * 0.125), (int) (window.getHeight() * 0.15), (int) (window.getWidth() * 0.75), (int) (window.getHeight() * 0.75)); // Fill the container

        changeScrollBarUI(scrollPane); // Changes scroll bar to have a custom look

        addSelectGameButtons(gameSelectPanel, scrollPane); // add buttons to the game select area

        scenePanel.add(scrollPane);
        scenePanel.add(createButton("Profile", window.getWidth() * 0.92, window.getWidth() * 0.01, window.getWidth() * 0.06, window.getWidth() * 0.06, CustomColor.LIGHTGREEN));

        window.add(scenePanel);
    }

    // Add buttons with consistent positioning
    private  void addSelectGameButtons(JPanel panel, JScrollPane scrollPane) {
        ArrayList<String> buttonNames = new ArrayList<>();

        buttonNames.add("Chess");
        buttonNames.add("Tic Tac Toe");
        buttonNames.add("Connect 4");
        buttonNames.add("Coming Soon!");

        double positionOffset = 0.025;
        double x = (double) scrollPane.getWidth() * positionOffset;
        double y = (double) scrollPane.getWidth() * positionOffset;
        double dimension = (double) scrollPane.getWidth() * 0.3;

        for (int i = 0; i < buttonNames.size(); i++) {
            if (i % 3 == 0 && i > 0) {
                positionOffset = 0.025;
                x = (double) scrollPane.getWidth() * positionOffset;
                positionOffset += 0.325;
                y = (double) scrollPane.getWidth() * positionOffset;
            }

            panel.add(createButton(buttonNames.get(i), x, y, dimension, dimension, CustomColor.LIGHTGREEN));
            positionOffset += 0.325;
            x = (double) scrollPane.getWidth() * positionOffset;
        }
    }


    private void changeScrollBarUI(JScrollPane scrollPane) {
        scrollPane.getVerticalScrollBar().setUI(new BasicScrollBarUI() {
            @Override
            protected void configureScrollBarColors() {
                this.thumbColor = CustomColor.GREEN; // the bar that moves
                this.trackColor = CustomColor.ORANGE; // the track for the bar
                this.scrollBarWidth = 20;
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


    @Override
    public void actionPerformed(ActionEvent e) {
        JButton button = (JButton) e.getSource();

        if (button.getText().equals("Profile")) { // Take player to profile
            new ProfileScene((Window) scenePanel.getTopLevelAncestor());
            scenePanel.setVisible(false);

        } else if (button.getText().equals("Chess")) { // Take player to Chess leaderboard and game start
            new LeaderboardScene((Window) scenePanel.getTopLevelAncestor(), "Chess");
            scenePanel.setVisible(false);

        } else if (button.getText().equals("Tic Tac Toe")) { // Take player to Tic Tac Toe leaderboard and game start
            new LeaderboardScene((Window) scenePanel.getTopLevelAncestor(), "Tic Tac Toe");
            scenePanel.setVisible(false);

        } else if (button.getText().equals("Connect 4")) { // Take player to Connect 4 leaderboard and game start
            new LeaderboardScene((Window) scenePanel.getTopLevelAncestor(), "Connect 4");
            scenePanel.setVisible(false);

        }
    }
}
