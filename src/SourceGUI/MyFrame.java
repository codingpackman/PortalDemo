package SourceGUI;

import javax.swing.JFrame;

import SourceGUI.MyPanel;

/* MyFrame.java
 * Planet Jumper Game
 * Ethan Packer
 * ICS3UE
 * Jun/07/2023
 */

public class MyFrame extends JFrame {


    
	private static final long serialVersionUID = 1L;
	MyPanel panel;

	/**
	 * displays the JFrame
	 */
    MyFrame() {

        panel = new MyPanel(); //creates a new JPanel on the JFrame (this reduced lag for some reason)

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //exit out of the application

        this.add(panel); //adds JPaenel
        this.pack();
        this.setLocationRelativeTo(null);
        this.setVisible(true); //make frame visible
        this.setExtendedState(JFrame.MAXIMIZED_BOTH); //sets the game to full screen

    }
}