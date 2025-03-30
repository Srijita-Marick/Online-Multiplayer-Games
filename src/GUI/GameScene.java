package GUI;

import javax.swing.*;
import javax.swing.border.MatteBorder;
import javax.swing.plaf.basic.BasicSplitPaneDivider;
import javax.swing.plaf.basic.BasicSplitPaneUI;
import javax.swing.text.BadLocationException;
import javax.swing.text.Style;
import javax.swing.text.StyleConstants;
import javax.swing.text.StyledDocument;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

abstract class GameScene extends Scene {

    private JPanel gamePanel;
    protected JSplitPane splitPane;
    private JPanel opponent;
    private JPanel textPane;
    private JTextField messageInput;
    private JTextArea opponentName;
    private JPanel gameArea;
    private JScrollPane chatPane;
    private JPanel topOfGame;
    private JPanel botOfGame;
    protected JPanel game;
    private JButton sendMessageButton;
    private JTextPane chatMessages;
    private JPanel sendPanel;
    private JPanel messagePanel;
    protected final int SIDE_BORDER = 10;

    GameScene (Window window) {
        // TODO fix colours to look nice
        window.add(gamePanel);
        gamePanel.setBorder(new MatteBorder(0, SIDE_BORDER, 0, SIDE_BORDER, CustomColor.DARK_BLUE_2));

        /*
        BACKGROUND COLOUR INFORMATION

        gamePanel colour not seen
        splitPane colour not seen
        game colour not seen
        chatPane colour not seen

        opponent colours top right behind opponents name, recommend same colour as opponentName
        opponentName colour of background of the opponents name, recommend same colour as opponent
        textPane colour is between chat box and send button
        topOfGame colour is the top bar above the game, recommend same colour as botOfGame
        botOfGame colour is the bottom bar below the game, recommend same colour as topOfGame
        messageInput colours the inside of the chat box
        gameArea colours just below topOfGame and just above botOfGame
        sendMessageButton colours the inside of the send button
        chatMessages colours the chat area
        sendPanel colours around the send button
        messagePanel colours small areas of message section

         */

        // This makes GUI look nice
        try {
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch (Exception e) {
            e.printStackTrace();
        }


        // Chat Section background
        Color chatBG = CustomColor.DARK_BLUE_2;
        messagePanel.setBackground(chatBG);
        messagePanel.setBorder(BorderFactory.createLineBorder(chatBG, 2));
        sendPanel.setBackground(chatBG);
        opponent.setBackground(chatBG);
        opponentName.setBackground(chatBG);
        textPane.setBackground(chatBG);
        splitPane.setBackground(chatBG);
        splitPane.setUI(new BasicSplitPaneUI() {
            @Override
            public BasicSplitPaneDivider createDefaultDivider() {
                BasicSplitPaneDivider divider = super.createDefaultDivider();
                divider.setBackground(chatBG); // Change the divider color here
                return divider;
            }
        });

        // Text Areas and Send Button
        sendMessageButton.setBackground(CustomColor.WHITE_1);
        chatMessages.setBackground(CustomColor.WHITE_1);

        splitPane.setDividerLocation(window.getWidth() * 7/10);
        splitPane.setResizeWeight(1);
        splitPane.setDividerSize(SIDE_BORDER);

        game.setPreferredSize(new Dimension(-1, window.getHeight()));
        game.setLayout(new GridLayout(1, 1));

        // TODO get opponents name
        opponentName.setText("Opponents Name Here");
        opponentName.setForeground(CustomColor.WHITE_1);
        opponentName.setFocusable(false);

        textPane.setPreferredSize(new Dimension(-1, window.getHeight()/30));

        topOfGame.setMinimumSize(new Dimension(-1, window.getHeight()/30));
        topOfGame.setBackground(CustomColor.DARK_BLUE_2);
        botOfGame.setMinimumSize(topOfGame.getMinimumSize());
        botOfGame.setBackground(topOfGame.getBackground());

        opponent.setMinimumSize(new Dimension(-1, window.getHeight()/30 - 8));

        messageInput.setPreferredSize(new Dimension(-1, window.getHeight()/30));
        messageInput.setBackground(CustomColor.WHITE_1);
        messageInput.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    sendMessage();
                }
            }
        });

        gameArea.setBackground(CustomColor.DARK_BLUE_2);

        sendMessageButton.setText("Send");
        sendMessageButton.setFocusable(false);
        sendMessageButton.addActionListener(e -> sendMessage());

        chatMessages.setFocusable(false);
        // TODO make text bigger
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
