import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ShapeShifter extends JFrame {
    
    // 1. State Variable: This remembers what we are currently drawing
    private int clickCount = 0;
    private DrawingPanel canvas; 

    public ShapeShifter() {
        super("The Traffic Light");
        
        // 2. The Architecture: using BorderLayout (North, South, Center, etc.)
        setLayout(new BorderLayout()); 

        // Create the Custom Drawing Panel and put it in the CENTER
        canvas = new DrawingPanel();
        canvas.setBackground(Color.WHITE);
        add(canvas, BorderLayout.CENTER);  // [cite: 377]

        // Create the Button and put it in the SOUTH
        JButton btn = new JButton("Switch Color");
        add(btn, BorderLayout.SOUTH);  // [cite: 374]

        // 3. The Foundation: Registering the Event Listener
        // We use an "Anonymous Inner Class" here for the listener
        btn.addActionListener(new ActionListener() { 
            public void actionPerformed(ActionEvent e) {
                // Toggle the state (true -> false -> true)
                clickCount++;
                clickCount %= 3;
                
                // IMPORTANT: Tell the canvas to redraw itself immediately
                canvas.repaint(); 
            }
        });

        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    // 4. The Advanced: Custom Graphics Subclass
    // This class exists solely to override how it paints pixels
    private class DrawingPanel extends JPanel {
        @Override
        public void paintComponent(Graphics g) {
            super.paintComponent(g);  // Step 1: Clear the screen [cite: 452]

            if (clickCount == 0) {
                g.setColor(Color.RED); // Set the paintbrush color
            } else if(clickCount == 1){
                g.setColor(Color.YELLOW); // Set the paintbrush color
            } else {
                 g.setColor(Color.GREEN); // Set the paintbrush color
            }

            // Step 2: Draw the shape based on the current state variable
            g.fillOval(100, 50, 200, 200); // Draw Circle
        }
    }

    public static void main(String[] args) {
        new ShapeShifter();
    }
}