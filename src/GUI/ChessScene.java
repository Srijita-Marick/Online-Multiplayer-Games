package GUI;

import javax.swing.*;
import java.awt.*;

public class ChessScene extends GameScene {

    private JPanel chessPanel;

    ChessScene(Window window) {
        super(window);
        int boardLength = window.getWidth()/2;

        chessPanel.setBackground(CustomColor.BLUE_2);
        chessPanel.setLayout(new GridLayout(1, 1));

        ImageIcon testImage = new ImageIcon("resources/chess/tempChessBoard.jpg");
        ImageIcon resizedImage = new ImageIcon(testImage.getImage().getScaledInstance(boardLength, boardLength, Image.SCALE_SMOOTH));
        JLabel picLabel = new JLabel(resizedImage);
        chessPanel.add(picLabel);

        game.add(chessPanel);
    }
}
