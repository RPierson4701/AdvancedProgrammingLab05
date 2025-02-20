import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;
import javax.swing.event.*;

/**
 * The size of the word "Text" is resized based on the
 * selection chosen by the user in a dropdown menu.
 *
 * @author Riley Pierson and Gavin Clark
 * @version 2/19/2025
 */
public class ResizeRadio implements Runnable, ActionListener
{
    private JRadioButton smallButton, medButton, lgButton;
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
        ButtonGroup sizeRadio = new ButtonGroup();

        // "Small" size button
        smallButton = new JRadioButton("Small");
        sizeRadio.add(smallButton);
        resizePanel.add(smallButton);
        
        // "Mediuum" size button
        medButton = new JRadioButton("Medium");
        sizeRadio.add(medButton);
        resizePanel.add(medButton);

        // "Large" size button
        lgButton = new JRadioButton("Large");
        sizeRadio.add(lgButton);
        resizePanel.add(lgButton);
        
        //Listen for user to adjust size
        smallButton.addActionListener(this);
        medButton.addActionListener(this);
        lgButton.addActionListener(this);
        
        //Adding our radio buttons to the frame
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
    public void actionPerformed(ActionEvent e){
        String actionCommand = e.getActionCommand();
        if (actionCommand.equals("Medium")){
            outerText.setFont(med);
        }
        else if (actionCommand.equals("Large")){
            outerText.setFont(lg);
        }
        else if (actionCommand.equals("Small")){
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
        javax.swing.SwingUtilities.invokeLater(new ResizeRadio());
    }
}
