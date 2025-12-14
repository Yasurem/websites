package Practice;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class another {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Echo App");
        frame.setSize(400, 500);
        frame.setLayout(new FlowLayout());

        // 1. Create components
        JTextField field = new JTextField(15); // Width of 15 columns
        JButton button = new JButton("Echo");
        JLabel label = new JLabel("...");

        // 2. Add logic
        button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Get text from field, put it into label
                label.setText(field.getText());
            }
        });

        // 3. Add to frame
        frame.add(field);
        frame.add(button);
        frame.add(label);

        frame.setVisible(true);
    }
}