package GUI.Games;

import GUI.CustomColor;
import GUI.Scene;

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

public abstract class GameScene extends Scene {

    private JPanel gamePanel = new JPanel(new GridLayout(1, 1));
    protected JSplitPane splitPane;
    private JPanel opponent = new JPanel(new GridBagLayout());
    private JPanel textPane = new JPanel(new BorderLayout(5, 0));
    private JTextField messageInput = new JTextField();
    private JTextArea opponentName = new JTextArea();
    private JPanel gameArea = new JPanel(new BorderLayout());
    private JScrollPane chatPane;
    private JPanel topOfGame = new JPanel();
    private JPanel botOfGame = new JPanel();
    protected JPanel game = new JPanel(new BorderLayout());
    private JButton sendMessageButton = new JButton();
    private JTextPane chatMessages = new JTextPane();
    private JPanel communicationPanel = new JPanel(new BorderLayout());
    private final String FONT = "";

    protected final int SIDE_BORDER = 10;

    GameScene () {
        this.add(gamePanel);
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
        communicationPanel.setBackground(chatBG);
        communicationPanel.setBorder(BorderFactory.createLineBorder(chatBG, 2));
        opponent.setBackground(chatBG);
        opponentName.setBackground(chatBG);
        textPane.setBackground(chatBG);

        // Text Areas and Send Button
        sendMessageButton.setBackground(CustomColor.WHITE_1);
        chatMessages.setBackground(CustomColor.WHITE_1);

        splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, gameArea, communicationPanel);
        splitPane.setDividerLocation(this.getWidth() * 7/10);
        splitPane.setResizeWeight(1);
        splitPane.setDividerSize(SIDE_BORDER);
        splitPane.setBackground(chatBG);
        splitPane.setUI(new BasicSplitPaneUI() {
            @Override
            public BasicSplitPaneDivider createDefaultDivider() {
                BasicSplitPaneDivider divider = super.createDefaultDivider();
                divider.setBackground(chatBG);
                return divider;
            }
        });

        game.setPreferredSize(new Dimension(-1, this.getHeight()));
        game.setLayout(new GridLayout(1, 1));

        // TODO get opponents name
        opponentName.setText("Opponents Name Here");
        opponentName.setForeground(CustomColor.WHITE_1);
        opponentName.setFocusable(false);
        opponentName.setFont(new Font(FONT, Font.PLAIN, this.getHeight() / 50));

        textPane.setAlignmentX(Component.LEFT_ALIGNMENT);
        textPane.setBorder(BorderFactory.createLineBorder(textPane.getBackground(), 5));

        topOfGame.setBackground(CustomColor.DARK_BLUE_2);

        botOfGame.setBackground(topOfGame.getBackground());

        messageInput.setBackground(CustomColor.WHITE_1);
        messageInput.setFont(new Font(FONT, Font.PLAIN, this.getHeight() / 50));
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

        chatPane = new JScrollPane(chatMessages);

        gamePanel.add(splitPane);
        communicationPanel.add(opponent, BorderLayout.PAGE_START);
        communicationPanel.add(chatPane, BorderLayout.CENTER);
        communicationPanel.add(textPane, BorderLayout.PAGE_END);
        opponent.add(opponentName);

        textPane.add(messageInput, BorderLayout.CENTER);
        textPane.add(sendMessageButton, BorderLayout.LINE_END);
        
        gameArea.add(topOfGame, BorderLayout.PAGE_START);
        gameArea.add(game, BorderLayout.CENTER);
        gameArea.add(botOfGame, BorderLayout.PAGE_END);
    }

    @Override
    protected void initializeComponents() {
        /*
        TODO: optional?
        to make code neater
         */
    }

    @Override
    protected void setupListeners() {
        /*
        TODO: optional?
        to make code neater
         */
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
     * for error messages
     * @param message the message to send
     */
    public void addMessage(String message) {
        try {
            // TODO make centered?
            StyledDocument doc = chatMessages.getStyledDocument();
            // Bolds message
            Style boldStyle = chatMessages.addStyle("Bold", null);
            StyleConstants.setBold(boldStyle, true);
            doc.insertString(doc.getLength(), message, boldStyle);
        } catch(BadLocationException e) {
            e.printStackTrace();
        }
    }

    /**
     * Submits text from messageInput is the field is not empty
     */
    private void sendMessage() {
        if (!messageInput.getText().isEmpty()) {
            // TODO send message to networking? Someone lol
            addMessage(messageInput.getText(), "Player");
            messageInput.setText(null);
        }
    }
}
