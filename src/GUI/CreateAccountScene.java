package GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CreateAccountScene extends Scene {

    private JPanel createAccountPanel;
    private JFormattedTextField createAccountFormattedTextField;
    private JTextArea textArea1;
    private JButton backButton;
    private JButton submitButton;

    public CreateAccountScene(Window window) {
        window.add(createAccountPanel);

        // Adjust the size of the JTextArea
        textArea1.setRows(3); // Set the number of rows
        textArea1.setColumns(15); // Set the number of columns
        textArea1.setPreferredSize(new Dimension(150, 50)); // Set specific size
        textArea1.setLineWrap(true); // Optional: Wrap text
        textArea1.setWrapStyleWord(true); // Optional: Wrap by words

        // If the text area is inside a JScrollPane, adjust it too
        JScrollPane scrollPane = new JScrollPane(textArea1);
        scrollPane.setPreferredSize(new Dimension(150, 50));

        // Add the scrollPane instead of the text area (if applicable)
        createAccountPanel.add(scrollPane);

        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new LoginScene(window);
                createAccountPanel.setVisible(false);
            }
        });

        submitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new GameLibraryScene(window);
                createAccountPanel.setVisible(false);
            }
        });
    }

    private void createUIComponents() {
        // Custom JTextArea initialization
        textArea1 = new JTextArea(3, 15); // 3 rows, 15 columns
        textArea1.setPreferredSize(new Dimension(150, 50)); // Ensure fixed size
    }
}
