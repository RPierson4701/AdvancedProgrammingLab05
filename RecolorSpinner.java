import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;
import javax.swing.event.*;

/**
 * This program uses 3 sliders to variably recolor
 * a label, showing the RGB values of the color being used
 * 
 * @author Gavin Clark and Riley Pierson
 * @version 2/20/2025
 */

public class RecolorLabel implements Runnable, ActionListener {
    
    private JSpinner redSpinner;
    private JSpinner greenSpinner;
    private JSpinner blueSpinner;
    private JLabel outerText;
    private JLabel redText;
    private JLabel greenText;
    private JLabel blueText;
    private String textToChange;
    private JPanel colorizePanel;
    private JPanel colorNumPanel;
    private int redVal;
    private int greenVal;
    private int blueVal;
    
    public void run(){
        //Outer Frame instatiation
        JFrame.setDefaultLookAndFeelDecorated(true);
        JFrame frame = new JFrame();
        frame.setPreferredSize(new Dimension(800, 425));
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        //Create panel and add text
        colorizePanel = new JPanel();
        textToChange = "Text";
        outerText = new JLabel(textToChange);
        colorizePanel.add(outerText);

        
        //Constructs labels for the sliders
        redText = new JLabel("Red: " + redVal);
        greenText = new JLabel("Green: " + greenVal);
        blueText = new JLabel("Blue: " + blueVal);
        

        //Construct spinners with correct range (0-255)
        redSpinner = new JSpinner(255, 0, 255, 1);
        greenSpinner = new JSpinner(255, 0, 255, 1);
        blueSpinner = new JSpinner(255, 0, 255, 1);

        redSlider.addChangeListener(this);
        greenSlider.addChangeListener(this);
        blueSlider.addChangeListener(this);

        //Add sliders to frame
        colorizePanel.add(redSpinner);

        colorizePanel.add(greenSpinner);

        colorizePanel.add(blueSpinner);

        colorNumPanel = new JPanel(new GridLayout(3, 1));

        // Adding the text component to the colorNumPanel
        colorNumPanel.add(redText, BorderLayout.CENTER);
        colorNumPanel.add(greenText, BorderLayout.CENTER);
        colorNumPanel.add(blueText, BorderLayout.CENTER);

        colorizePanel.add(colorNumPanel);

        //Add panel to frame and make window visible
        frame.add(colorizePanel);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    public void actionPerformed(ActionEvent e){
        
        //Creates placeholders to store color values
        if (!redSpinner.getValueIsAdjusting()){
            redVal = Spinner.getValue();
        }
        if (!greenSpinner.getValueIsAdjusting()){
            greenVal = greenSpinner.getValue();
        }
        if (!blueSpinner.getValueIsAdjusting()){
            blueVal = blueSpinner.getValue();
        }
        outerText.setForeground(new Color(redVal, greenVal, blueVal));
        redText.setText("red: " + redVal);
        greenText.setText("green: " + greenVal);
        blueText.setText("blue: " + blueVal);
    }
    public static void main(String[] args){
        // The main method is responsible for creating a thread that
        // will construct and show the graphical user interface.
        javax.swing.SwingUtilities.invokeLater(new RecolorSpinner());
    }
}