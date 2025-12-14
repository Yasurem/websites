import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class GUIPractice {
    public static void main(String[] args) {
        // Create frame (container)
        JFrame frame = new JFrame("My First GUI");

        // Set Frame Size
        frame.setSize(400, 500);

        // Set button and button message
        JButton button = new JButton("Click me!");

        // Set layout manager to FlowLayout
        // Arranges components in a line, one after another
        frame.setLayout(new FlowLayout());

        // Add a label beside the button
        JLabel label = new JLabel("Waiting");
        

        // Event Listener
        // ActionListener - object behavior
        button.addActionListener(new ActionListener() {
            // Required redefinition
            public void actionPerformed(ActionEvent e) {
                label.setText("Done!");
                JOptionPane.showInternalMessageDialog(frame.getContentPane(), 
                                                      label.getText(), 
                                                      "Watup", 
                                                      JOptionPane.INFORMATION_MESSAGE);
            }
        });


        // Add the objects inside the frame
        frame.add(button);
        frame.add(label);
        frame.setVisible(true);
    }
}
