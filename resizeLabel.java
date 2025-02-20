import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;
import javax.swing.event.*;

/**
 * The size of the word "Text" is resized based on the
 * selection chosen by the user in a radio button menu.
 *
 * @author Riley Pierson and Gavin Clark
 * @version 2/20/2025
 */
public class ResizeLabel implements Runnable, ItemListener
{
    private JComboBox<String> resizeLabel;
    private JLabel outerText;
    private String textToChange;
    private JPanel resizePanel;
    private Font small;
    private Font med;
    private Font lg;
    
     @Override
    public void run() {
        //Outer Frame instatiation
        JFrame.setDefaultLookAndFeelDecorated(true);
        JFrame frame = new JFrame();
        frame.setPreferredSize(new Dimension(800, 425));
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        resizePanel = new JPanel();
        textToChange = "Text";
        outerText = new JLabel(textToChange);
        outerText.setFont(small);
        
        resizePanel.add(outerText);
        
        //Labels that will resize the text
        resizeLabel = new JComboBox<String>();
        resizeLabel.addItem("Small");
        resizeLabel.addItem("Medium");
        resizeLabel.addItem("Large");
        resizeLabel.setSelectedItem("Small"); 
        
        //Listen for user to adjust size
        //resizeLabel.addActionListener(this);
        resizeLabel.addItemListener(this);
        
        //Adding labels to drop down panel
        resizePanel.add(resizeLabel);
        //Adding our resizePanel to the order panel to appear with rest of options
        frame.add(resizePanel);
        
        //Fonts for our sizeChanged method
        small = new Font("Text", Font.PLAIN, 15);
        med = new Font("Text", Font.PLAIN, 30);
        lg = new Font("Text", Font.PLAIN, 60);
        
        frame.pack();
        frame.setVisible(true);
    }
    
    /**
     * Method to be called when the size is changed
     * 
     * @param e the ItemEvent that trigged the method call
     */
    @Override
    public void itemStateChanged(ItemEvent e){
        if (resizeLabel.getSelectedItem().equals("Medium")){
            outerText.setFont(med);
        }
        else if (resizeLabel.getSelectedItem().equals("Large")){
            outerText.setFont(lg);
        }
        else{
            outerText.setFont(small);
        }
    }
    
    /**
     * Main method to construct our object and launch a thread
     * to run it.
     * 
     * @param args not used
     */
    public static void main(String args[]) {

        // The main method is responsible for creating a thread that
        // will construct and show the graphical user interface.
        javax.swing.SwingUtilities.invokeLater(new ResizeLabel());
    }
}
