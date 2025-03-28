package GUI;

import javax.swing.*;
import javax.swing.text.BadLocationException;
import javax.swing.text.Style;
import javax.swing.text.StyleConstants;
import javax.swing.text.StyledDocument;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

abstract class GameScene extends Scene {

    private JPanel gamePanel;
    private JSplitPane splitPane;
    private JPanel opponent;
    private JPanel textPane;
    private JTextField messageInput;
    private JTextArea textArea1;
    private JPanel gameArea;
    private JScrollPane chatPane;
    private JPanel topOfGame;
    private JPanel botOfGame;
    public JPanel game;
    private JButton sendMessageButton;
    private JTextPane chatMessages;

    GameScene (Window window) {
        // TODO fix colours to look nice
        window.add(gamePanel);

        gamePanel.setBackground(CustomColor.DARK_BLUE_2);

        splitPane.setDividerLocation(window.getWidth() * 7/10);
        splitPane.setResizeWeight(1);
        splitPane.setDividerSize(4);
        splitPane.setBackground(CustomColor.DARK_BLUE_2);

        opponent.setBackground(CustomColor.WHITE_1);

        textPane.setPreferredSize(new Dimension(-1, window.getHeight()/30));
        //textPane.setBackground(CustomColor.WHITE_1);

        topOfGame.setMinimumSize(new Dimension(-1, (int)(window.getHeight()/30.0)));
        topOfGame.setBackground(CustomColor.DARK_BLUE_1);

        game.setPreferredSize(new Dimension(-1, window.getHeight()));
        game.setBackground(CustomColor.WHITE_1);
        game.setLayout(new GridLayout(1, 1));

        botOfGame.setMinimumSize(new Dimension(-1, window.getHeight()/30));
        botOfGame.setBackground(CustomColor.DARK_BLUE_1);

        messageInput.setPreferredSize(new Dimension(-1, window.getHeight()/30));
        messageInput.setFont(new Font("Comic Sans", 0, 12));
        messageInput.setBackground(CustomColor.WHITE_1);
        messageInput.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    sendMessage();
                }
            }
        });

        textArea1.setText("Opponents Name Here");
        textArea1.setFocusable(false);
        textArea1.setBackground(CustomColor.WHITE_1);

        gameArea.setBackground(CustomColor.DARK_BLUE_2);

        sendMessageButton.setText("Send");
        sendMessageButton.setFocusable(false);
        sendMessageButton.addActionListener(e -> sendMessage());

        chatMessages.setBackground(CustomColor.WHITE_1);
        chatMessages.setFocusable(false);
        chatMessages.setFont(new Font("Comic Sans", 0, 12));
        addTestMessages(100);
    }

    private void addTestMessages(int amount) {
        for (int i = 0; i < amount; i++) {
            addMessage("test message " + i, "Opponent");
        }
    }

    /**
     * Adds a message to the chat section
     * @param message the message the player is sending
     * @param playerName name of the player sending the message
     */
    public void addMessage(String message, String playerName) {
        // TODO have messages start at bottom of chatMessages
        // TODO make opponent appear of different side of player
        try {
            StyledDocument doc = chatMessages.getStyledDocument();

            // Bolds player name
            Style boldStyle = chatMessages.addStyle("Bold", null);
            StyleConstants.setBold(boldStyle, true);
            doc.insertString(doc.getLength(), playerName + ": ", boldStyle);
            doc.insertString(doc.getLength(), message + "\n", null);
        } catch(BadLocationException e) {
            e.printStackTrace();
        }
    }

    /**
     * Submits text from messageInput is the field is not empty
     */
    private void sendMessage() {
        if (!messageInput.getText().equals("")) {
            // TODO send message to networking? Someone lol
            addMessage(messageInput.getText(), "Player");
            messageInput.setText("");
        }
    }
}
