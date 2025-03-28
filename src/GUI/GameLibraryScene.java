package GUI;


import org.w3c.dom.Text;

import javax.swing.*;
import javax.swing.plaf.basic.BasicScrollBarUI;
import java.awt.*;
import java.awt.Window;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.HashMap;

public class GameLibraryScene extends Scene {

    private JPanel gameLibraryPanel;
    private ArrayList<JButton> gameSelectButtons = new ArrayList<>();

    public GameLibraryScene(Window window) {
        // With the thought of making it easy to add future games I decided to not edit the .form file
        // This is because the JScrollPane was having a bug where when it was set "can't shrink" it still shrunk.
        // Buttons are also dynamically added, so I needed it to have a set size.

        gameLibraryPanel = createPanel(0, 0, window.getWidth(), window.getHeight(), CustomColor.LIGHTORANGE);

        ArrayList<String> gameNames = new ArrayList<>();

        gameNames.add("Chess");
        gameNames.add("TicTacToe");
        gameNames.add("ConnectFour");
        gameNames.add("ComingSoon");


        // JPanel containing buttons to take you to games
        JPanel gamesPanel = new JPanel();
        gamesPanel.setBackground(CustomColor.ORANGE);
        gamesPanel.setLayout(null);

        // gamesPanelHeight = (scroll panel height) * (padding + (button height and padding + (number of rows of containing at most 3 buttons)))
        double gamesPanelHeight = (window.getWidth() * 0.75) * (0.025 + (0.325 * (Math.ceil((double) gameNames.size() / 3))));
        gamesPanel.setPreferredSize(new Dimension(0, (int) gamesPanelHeight));

        // Allows the JPanel to scroll
        JScrollPane scrollPane = new JScrollPane(gamesPanel);
        scrollPane.setBorder(null);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        scrollPane.setBounds((int) (window.getWidth() * 0.125), (int) (window.getHeight() * 0.25), (int) (window.getWidth() * 0.75), (int) (window.getHeight() * 0.75)); // Fill the container

        changeScrollBarUI(scrollPane); // Changes scroll bar to have a custom look

        addSelectGameButtons(gamesPanel, scrollPane, gameNames); // add buttons to the game select area

        gameLibraryPanel.add(scrollPane);

        ////ImageIcon originalImage = new ImageIcon("src/GUI/images/" + name + "GamePreview.png");
        ////ImageIcon resizedImage = new ImageIcon(originalImage.getImage().getScaledInstance((int) width, (int) height, Image.SCALE_SMOOTH));
        JButton profileButton = new JButton(/*resizedImage*/);
        profileButton.setBounds((int) (window.getWidth() * 0.92), (int) (window.getWidth() * 0.01), (int) (window.getWidth() * 0.06), (int) (window.getWidth() * 0.06));
        profileButton.setFocusable(false);
        profileButton.setName("Profile");

        profileButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println(profileButton.getName());
            }
        });

        gameLibraryPanel.add(profileButton);

        //gameLibraryPanel.add(createGameButtons("Profile", window.getWidth() * 0.92, window.getWidth() * 0.01, window.getWidth() * 0.06, window.getWidth() * 0.06, CustomColor.LIGHTGREEN));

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
                    System.out.println("Entered text: " + enteredText);

                    ArrayList<JButton> visibleButtons = new ArrayList<>();

                    for (int i = 0; i < gameSelectButtons.size(); i++) {
                        if (!gameSelectButtons.get(i).getName().toLowerCase().contains(enteredText.toLowerCase().replace(" ", ""))) {
                            gameSelectButtons.get(i).setVisible(false);
                        } else {
                            visibleButtons.add(gameSelectButtons.get(i));
                        }
                    }

                    displayButtons(gamesPanel, scrollPane, visibleButtons);
                }
            }
        });

        gameLibraryPanel.add(gameSearchArea);

        window.add(gameLibraryPanel);
    }











    private void displayButtons(JPanel gamesPanel, JScrollPane scrollPane, ArrayList<JButton> buttons) {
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

    private void addSelectGameButtons(JPanel gamesPanel, JScrollPane scrollPane, ArrayList<String> gameNames) {
        double positionOffsetX = 0.025;
        double positionOffsetY = 0.025;
        double x = (double) scrollPane.getWidth() * positionOffsetX;
        double y = (double) scrollPane.getWidth() * positionOffsetY;
        double dimension = (double) scrollPane.getWidth() * 0.3;

        for (int i = 0; i < gameNames.size(); i++) {
            if (i % 3 == 0 && i > 0) {
                positionOffsetX = 0.025;
                x = (double) scrollPane.getWidth() * positionOffsetX;
                positionOffsetY += 0.325;
                y = (double) scrollPane.getWidth() * positionOffsetY;
            }

            gamesPanel.add(createGameButtons(gameNames.get(i), x, y, dimension, dimension, CustomColor.LIGHTGREEN));
            positionOffsetX += 0.325;
            x = (double) scrollPane.getWidth() * positionOffsetX;
        }
    }

    public JButton createGameButtons(String name, double x, double y, double width, double height, Color color) {
        ImageIcon originalImage = new ImageIcon("src/GUI/images/" + name + "GamePreview.png");
        ImageIcon resizedImage = new ImageIcon(originalImage.getImage().getScaledInstance((int) width, (int) height, Image.SCALE_SMOOTH));
        JButton button = new JButton(resizedImage);
        button.setBounds((int) x, (int) y, (int) width, (int) height);
        button.setFocusable(false);
        button.setName(name);

        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println(button.getName());
            }
        });

        gameSelectButtons.add(button);

        return button;
    }

    public JPanel createPanel(double x, double y, double width, double height, Color color) {
        JPanel createdPanel = new JPanel();
        createdPanel.setBounds((int) x, (int) y, (int) width, (int) height);
        createdPanel.setBackground(color);
        createdPanel.setLayout(null);

        return createdPanel;
    }

    private void changeScrollBarUI(JScrollPane scrollPane) {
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
