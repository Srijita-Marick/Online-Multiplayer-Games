package GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class ExampleScene extends Scene {

    private TextArea text ;

    public ExampleScene(Window window) {
        // This is an example of some things you can do using java swing and JFrame

        JPanel panel = new JPanel(); // Panels are like the background/container for each scene it will hold elements such as buttons
        panel.setBounds(0, 0, screenSize.width, screenSize.height); // Set frame equal to size
        panel.setBackground(CustomColor.LIGHTGREEN); // Colors can be added in the CustomColor class
        panel.setLayout(null); // Layout sets how the items will be stored in container



        // Don't forget to add panels to your windows
        window.add(panel);

        JButton button = new JButton();
        button.setBounds((screenSize.width / 4) - 200, (screenSize.height / 2) - 100, 200, 100); // Center button in middle of screen.
        button.setBackground(CustomColor.LIGHTPINK); // Set color of button
        button.setText("Button 1"); // Set the text on a button
        button.setFont(new Font("Comic Sans MS", Font.PLAIN, 20)); // Set font of text on button
        button.setFocusable(false); // Removes the ability to interact with keyboard
        button.addActionListener(this); // Action listeners allow the button to function

        // I would suggest searching other things you can do to a JButton because there is a few some others are setting
        // A border, or change the text position within the button, or make the button invisible

        panel.add(button);// Also add stuff to panels.

        // There's function I've made in Scene that is useful for creating buttons.
        // I haven't done this yet for any of the buttons but try and position items as a percent of the screen rather
        // than a set value e.g (screenSize.width / 2) - 100
        panel.add(createButton("Button 2", (screenSize.width * 3 / 4) - 200, (screenSize.height / 2) - 100, 200, 100, CustomColor.LIGHTPINK));



        // text area
        text = new TextArea("", 1, 1, TextArea.SCROLLBARS_NONE); // This removes the scroll bars on a text area.
        text.setBounds((screenSize.width / 2) - 300, (screenSize.height / 2) - 300, 300, 300);
        text.setBackground(CustomColor.LIGHTORANGE);
        text.setText("This is some really cool text.");
        text.setFont(new Font("Times New Roman", Font.BOLD, 25));
        text.setEditable(false); // Prevents users from typing here which you may not want.
        panel.add(text);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        JButton button = (JButton) e.getSource();

        if (button.getText().equals("Button 1")) {
            text.setText("This is new text wow!");
        } else if (button.getText().equals("Button 1")) {

        }
    }
}

