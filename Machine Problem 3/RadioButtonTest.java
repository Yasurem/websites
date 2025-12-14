import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.concurrent.Flow;

public class RadioButtonTest extends JFrame{

    // Prepare objects
    private JTextField textField;
    private Font plainFont, boldFont, italicFont, boldItalicFont;
    private JRadioButton plainButton, boldButton, italicButton, boldItalicButton;
    private ButtonGroup radioGroup;

    public RadioButtonTest() {
        super("JM's Radio Button");

        // Get content pane and set its layout
        Container container = getContentPane(); // Create container (Serves as the JFrame object)
        container.setLayout(new FlowLayout());

        // Create text field
        textField = new JTextField("Change the font style!", 25);
        container.add(textField);

        // Create Radio Buttons (no functionalities yet)
        plainButton = new JRadioButton( "Plain", true );
        container.add(plainButton);

        boldButton = new JRadioButton("Bold", false);
        container.add(boldButton);

        italicButton = new JRadioButton("Italic", false);
        container.add(italicButton);

        boldItalicButton = new JRadioButton("Bold-Italic", false);
        container.add(boldItalicButton);

        // Group the buttons
        radioGroup = new ButtonGroup(); // Create button object
        radioGroup.add(plainButton);
        radioGroup.add(boldButton);
        radioGroup.add(italicButton);
        radioGroup.add(boldItalicButton);

        // Create the font equivalents for the buttons
        plainFont = new Font("Arial", Font.PLAIN, 14);
        boldFont = new Font("Arial", Font.BOLD, 14);
        italicFont = new Font("Arial", Font.ITALIC, 14);
        boldItalicFont = new Font("Arial", Font.BOLD + Font.ITALIC, 14); // You can add two properties

        // Set initial font
        textField.setFont(plainFont);

        // Create the events for the buttons
        plainButton.addItemListener(new RadioButtonHandler(plainFont));
        boldButton.addItemListener(new RadioButtonHandler(boldFont));
        italicButton.addItemListener(new RadioButtonHandler(italicFont));
        boldItalicButton.addItemListener(new RadioButtonHandler(boldItalicFont));

        setSize(300, 100);
        setVisible(true);
    }

    private class RadioButtonHandler implements ItemListener{
        private Font font;

        public RadioButtonHandler(Font f) {
            font = f;
        }

        public void itemStateChanged(ItemEvent event) {
            textField.setFont(font);
        }
    }

    public static void main(String[] args) {
        RadioButtonTest application = new RadioButtonTest();
        application.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}

