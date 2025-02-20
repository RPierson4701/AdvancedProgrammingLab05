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

public class RecolorLabel implements Runnable, ChangeListener {
    
    private JSlider redSlider;
    private JSlider greenSlider;
    private JSlider blueSlider;
    private JLabel outerText;
    private JLabel redText;
    private JLabel greenText;
    private JLabel blueText;
    private String textToChange;
    private JPanel colorizePanel;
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
        

        //Construct sliders with correct range (0-255)
        redSlider = new JSlider(0, 255, 255);
        greenSlider = new JSlider(0, 255, 255);
        blueSlider = new JSlider(0, 255, 255);

        redSlider.addChangeListener(this);
        greenSlider.addChangeListener(this);
        blueSlider.addChangeListener(this);

        //Add sliders to frame
        colorizePanel.add(redSlider);

        colorizePanel.add(greenSlider);

        colorizePanel.add(blueSlider);

        //Add panel to frame and make window visible
        frame.add(colorizePanel);
        frame.pack();
        frame.setVisible(true);
    }

    public void stateChanged(ChangeEvent e){
        
        //Creates placeholders to store color values
        if (!redSlider.getValueIsAdjusting()){
            redVal = redSlider.getValue();
        }
        if (!greenSlider.getValueIsAdjusting()){
            greenVal = greenSlider.getValue();
        }
        if (!blueSlider.getValueIsAdjusting()){
            blueVal = blueSlider.getValue();
        }
        outerText.setForeground(new Color(redVal, greenVal, blueVal));
    }
    public static void main(String[] args){
        // The main method is responsible for creating a thread that
        // will construct and show the graphical user interface.
        javax.swing.SwingUtilities.invokeLater(new RecolorLabel());
    }
}