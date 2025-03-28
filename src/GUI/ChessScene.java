package GUI;

import javax.swing.*;
import java.awt.*;

public class ChessScene extends GameScene {

    private JPanel chessPanel;
    private JSplitPane splitPane;
    private JPanel opponent;
    private JPanel textPane;
    private JTextField textField1;
    private JTextArea textArea1;
    private JPanel gameArea;
    private JScrollPane chatPane;

    public ChessScene(Window window) {
        window.add(chessPanel);

        chessPanel.setBackground(CustomColor.DARK_BLUE_2);

        splitPane.setDividerLocation(window.getWidth() * 4/5);
        splitPane.setResizeWeight(1);
        splitPane.setDividerSize(2);

        opponent.setBackground(CustomColor.WHITE_1);

        textPane.setPreferredSize(new Dimension(-1, window.getHeight()/30));
        textPane.setBackground(CustomColor.DARK_BLUE_1);

        textField1.setPreferredSize(new Dimension(-1, window.getHeight()/30));
        textField1.setFont(new Font("Comic Sans", 0, 20));
        textField1.setBackground(CustomColor.WHITE_1);

        textArea1.setText("Opponents Name Here");
        textArea1.setFocusable(false);
        textArea1.setBackground(CustomColor.WHITE_1);

        gameArea.setBackground(CustomColor.BLUE_2);
    }
}
