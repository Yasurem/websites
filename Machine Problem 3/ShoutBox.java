import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.concurrent.Flow;

public class ShoutBox {

    public static void main(String[] args) {
        JFrame frame = new JFrame("The Shout Box");
        frame.setSize(900, 900);
        frame.setLayout(new BorderLayout());
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setBackground(Color.decode("#1c4587"));

        // Components
        JTextField textField = new JTextField(20);
        JLabel label = new JLabel("Say whatever the fuck you want!", SwingConstants.CENTER);
        label.setForeground(Color.white);

        // Panel
        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout());

        // Set buttons
        JButton shoutButton = new JButton("SHOUT!");
        shoutButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                label.setText(textField.getText().toUpperCase());
                label.setForeground(Color.white);
            }
        });

        JButton clearButton = new JButton("Clear");
        clearButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                label.setText("");
                textField.setText("");
            }
        });

        // Add buttons
        panel.add(shoutButton);
        panel.add(clearButton);

        // Add label and panel to frame
        frame.add(textField, BorderLayout.NORTH);
        frame.add(label, BorderLayout.CENTER);
        frame.add(panel, BorderLayout.SOUTH);

        frame.setVisible(true);
    }

}
