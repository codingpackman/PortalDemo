package SourceGUI;

import java.io.*;
import java.util.Scanner;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import javax.swing.*;
import java.util.Random;
import java.awt.geom.AffineTransform;

public class MyPanel extends JPanel implements ActionListener, KeyListener{	
	
	Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize(); //needed for getWidth() and getHeight()
    final double PANEL_WIDTH = screenSize.getWidth(); //Sets the panels width to your screens size
    final double PANEL_HEIGHT = screenSize.getHeight(); //Sets the Panels Height to your screen size
	private int x = 3; //the players starting X position
	private int y = 3; //the players starting Y position
	
	private int level = 0; //the starting level (if you want to try a specific level change this from a number between 0 and 5) Note: levels 4 and 5 might be laggy because they are pretty large
	
	LevelMap generate = new LevelMap(level); //creates a new levelMap that builds the layout
	private ArrayList<int[]> openSides = new ArrayList<int[]>(); //creates an array to stor the opensides
	Player player = new Player(x, y, 0, 0, level); //creates a new player
	private static final long serialVersionUID = 1L; //needed for keyListener
	private int[] xCords = new int[4]; //the xCords of the openSides corners
	private int[] yCords = new int[4]; //the yCords of the openSides corners
	private boolean checkPortal; //checks if portalOne exists
	private boolean checkPortal2; //checks if portalTwo exists
	private boolean tutorial = true; //checks if the tutorial is running
	private boolean hasMoved = false; //checks if the player has moved
	private boolean hasLooked = false; //checks if the player has looked around
	private boolean hasJumped = false; //check if the player has jumped
	private boolean placedPortalOne = false; //checks if the player is trying to place the red portal
	private boolean placedPortalTwo = false; //checks if the player is trying to place the yellow portal
	private boolean win = false; //checks if the player has won
	Timer time; //the timer
	
	
	/**
	 * Initializes the level layout so that the open sides can be called later
	 */
	MyPanel(){
		generate.findOpenSides(); //finds all the open sides
		openSides = generate.sortOpenSide(player.newPlayerX(), player.newPlayerY(), (int) player.newPlayerZ()); //sorts the open sides to figure out which are closest to the player
		
		time = new Timer(10, this); //starts the timer
        time.start(); //starts the repeating timer
        
        this.setFocusable(true); //used with the draw method
        this.requestFocusInWindow(); //used with the draw method
        this.addKeyListener(this); //adds the keyListener
         
	}
	
	/**
	 * calls for the open sides coordinates and calls the draw class to draw the squares on the screen
	 * Pre: layout must already be generated
	 * Post: draws the open sides
	 */
	public void paintComponent(Graphics g){
        super.paintComponent(g);
        Graphics2D g2D = (Graphics2D) g;
    	g2D.setColor(Color.GRAY); //sets the background to be the same colour as the wallblocks
    	g.fillRect(0, 0, 3000, 2000); //creates the background
        for(int i = openSides.size() - 1; i > -1; i--) { //generates the cords of the openSides in order from farthest to closest because the last drawn side has the highest order
        	xCords = generate.getPointX(openSides.get(i), player.newPlayerX(), player.newPlayerY(), player.angleX());
        	yCords =  generate.getPointY(openSides.get(i), player.newPlayerX(), player.newPlayerY(), player.newPlayerZ(), player.angleX(), player.angleY());
        	boolean work; //filler boolean (just used because I wanted to use return instead of break) I forgot that you can do this with void but am to lazy to fix it
        	if(checkPortal == true) {
        		work = generate.findPortal(xCords, yCords, openSides.get(i), 1); //figures out if the openSide is in the center of the screen to place a portal
        	}
        	if(checkPortal2 == true) {
        		work = generate.findPortal(xCords, yCords, openSides.get(i), 2);
        	}
        	
        	Draw poly = new Draw(xCords, yCords, openSides.get(i)[4]); //draws the openSide
    		poly.draw(g);
        }
        g2D.setColor(Color.ORANGE);
    	g.fillOval((int) PANEL_WIDTH / 2 - 5, (int) PANEL_HEIGHT / 2 - 5, 10, 10); //draws the circle in the center where the portals are being checked
    	
    	if(tutorial == true && level == 0) {
        	g2D.setColor(Color.LIGHT_GRAY); //draws the grey box that holds the tutorial text
        	g.fillRect((int) (PANEL_WIDTH / 2 - 400), (int) (PANEL_HEIGHT - 300), 800, 200);
        	g2D.setColor(Color.BLACK);
        	g.drawRect((int) (PANEL_WIDTH / 2 - 400), (int) (PANEL_HEIGHT - 300), 800, 200);
        	g2D.setFont(new Font("Calibri", Font.BOLD, 20));
        	if(hasMoved == false) { //text shown because the player performs any actions
        		g2D.drawString("This is Portal, to play Portal you must walk through linked portals you place on the wall to", (int) (PANEL_WIDTH / 2 - 390), (int) (PANEL_HEIGHT - 260));
        		g2D.drawString("get to the exit of each level.", (int) (PANEL_WIDTH / 2 - 120), (int) (PANEL_HEIGHT - 220));
        		g2D.drawString("To understand some basic controls lets start with moving", (int) (PANEL_WIDTH / 2 - 240), (int) (PANEL_HEIGHT - 180));
        		g2D.drawString("Use W, A, S, D to move forward, left, backwards, and right", (int) (PANEL_WIDTH / 2 - 250), (int) (PANEL_HEIGHT - 140));
        	} else if(hasLooked == false) { //text shown when the player has moved around
        		g2D.drawString("Now that you are moving, lets get you looking around.", (int) (PANEL_WIDTH / 2 - 230), (int) (PANEL_HEIGHT - 220));
        		g2D.drawString("Use J and L to look left and right and I and K to look up and down", (int) (PANEL_WIDTH / 2 - 270), (int) (PANEL_HEIGHT - 180));
        	} else if(hasJumped == false) { //text shown when the player has looked around
        		g2D.drawString("As well you can get up short gaps by jumping.", (int) (PANEL_WIDTH / 2 - 220), (int) (PANEL_HEIGHT - 220));
        		g2D.drawString("Try pressing the C button to give yourself some air", (int) (PANEL_WIDTH / 2 - 230), (int) (PANEL_HEIGHT - 180));
        	} else if(placedPortalOne == false) { //text shown when the player has jumped
        		g2D.drawString("Now looking around you can see a green square, that is the exit", (int) (PANEL_WIDTH / 2 - 270), (int) (PANEL_HEIGHT - 260));
        		g2D.drawString("Luckily for us we have some portals to get up there", (int) (PANEL_WIDTH / 2 - 230), (int) (PANEL_HEIGHT - 220));
        		g2D.drawString("Place a portal infront of you by pressing the letter Q", (int) (PANEL_WIDTH / 2 - 235), (int) (PANEL_HEIGHT - 180));
        		g2D.drawString("Make sure this portal is on a wall and not the ground roof or on a wall next to the ground", (int) (PANEL_WIDTH / 2 - 380), (int) (PANEL_HEIGHT - 140));
        	} else if(placedPortalTwo == false) { //text shown when portal one has been placed
        		g2D.drawString("Remember, portals should be on a wall, not the ground, roof or on a wall next to the ground", (int) (PANEL_WIDTH / 2 - 390), (int) (PANEL_HEIGHT - 240));
        		g2D.drawString("Now look up and you will see a ledge", (int) (PANEL_WIDTH / 2 - 180), (int) (PANEL_HEIGHT - 200));
        		g2D.drawString("Try pressing the E button over that ledges to place a second portal up there", (int) (PANEL_WIDTH / 2 - 350), (int) (PANEL_HEIGHT - 160));
        	} else { //text shown when portal two has been placed
        		g2D.drawString("Now walk through the red portal to teleport up onto the ledge", (int) (PANEL_WIDTH / 2 - 240), (int) (PANEL_HEIGHT - 240));
        		g2D.drawString("When you teleport to the ledge walk to the exit to finish the level", (int) (PANEL_WIDTH / 2 - 270), (int) (PANEL_HEIGHT - 200));
        		g2D.drawString("Now test you puzzle skills on 3 more difficult levels", (int) (PANEL_WIDTH / 2 - 230), (int) (PANEL_HEIGHT - 160));
        	} //by the way what did you think of my tutorial, I thought it was pretty cool (I didnt want to learn JButtons)
        }
    	if(win == true) { //creates a win screen if the player has won (It just says You Won because I'm to lazy to do anything extra
        	g2D.setColor(Color.WHITE);
        	g2D.setFont(new Font("Calibri", Font.BOLD, 200));
        	g.fillRect(0, 0, (int) PANEL_WIDTH + 1, (int) PANEL_HEIGHT + 1);
        	g2D.setColor(Color.BLACK);
        	g.drawString("YOU WIN", (int) PANEL_WIDTH / 2 - 200, (int) PANEL_HEIGHT / 2);
        }
        
    }
	
	/**
	 * action method repeats every tick of the timer and checks if the player has won and resorts the open sides to find the new closest to the players
	 * Pre: none
	 * Post: updates every tick
	 */
	public void actionPerformed(ActionEvent e) {
		//action performed runs every tick of the timer
		player.setLevelLayout(generate.getLayout()); //gives the player the updated levelLayout (only really important when the level changes)
		openSides = generate.sortOpenSide(player.newPlayerX(), player.newPlayerY(), (int) player.newPlayerZ()); //re-generates the the sorted openSides as the player moves
		player.check(); //runs some movement stuff in the player class
		if(player.isCompleted()) { //checks if the level has been completed (the player is looking into the exit)
			level += 1; //level increases by one
			if(level > 5) { //there is only 5 levels so if the level is greater then 5 the player wins
				win = true;
			}
			if(win == false) {  //runs the first time the new level is generated and resets the player positoin and generates the new levelLayout
				generate = new LevelMap(level);
				generate.findOpenSides();
				player = new Player(x, y, 0, 0, level);
				openSides = generate.sortOpenSide(player.newPlayerX(), player.newPlayerY(), (int) player.newPlayerZ());
			}
		}
		repaint(); //repaints the drawn items to reduce lag
	}
	
	/**
	 * performs movement when the keys are typed
	 * Pre: none
	 * Post: tells player that certain things are true after key is pressed
	 */
	public void keyTyped(KeyEvent e){
		if (e.getKeyChar() == 'a') {
            player.setMovingLeft(true); //tells the game your want to move left
            hasMoved = true;
        }
        if (e.getKeyChar() == 'd') {
            player.setMovingRight(true); //tells the game your want to move right
            hasMoved = true;
        }
        if (e.getKeyChar() == 'w') {
            player.setMovingUp(true); //tells the game your want to move up
            hasMoved = true;
        }
        if (e.getKeyChar() == 's') {
            player.setMovingDown(true); //tells the game your want to move down
            hasMoved = true;
        }
        
        if (e.getKeyChar() == 'j') {
            player.setLookingLeft(true); //tells the game your want to look left
            hasLooked = true;
        }
        if (e.getKeyChar() == 'l') {
            player.setLookingRight(true); //tells the game your want to look right
            hasLooked = true;
        }
        if (e.getKeyChar() == 'k') {
            player.setLookingUp(true); //tells the game your want to look up
            hasLooked = true;
        }
        if (e.getKeyChar() == 'i') {
            player.setLookingDown(true); //tells the game your want to look down
            hasLooked = true;
        }
        if(e.getKeyChar() == 'c'){
        	player.setJumping(true); //tells the game you want to jump
        	hasJumped = true;
        }
        if(e.getKeyChar() == 'q'){
        	checkPortal = true; //tells the game you are trying to place a portal 1
        	placedPortalOne = true;
        }
        if(e.getKeyChar() == 'e'){
        	checkPortal2 = true; //tells the game you are trying to place a portal 2
        	placedPortalTwo = true;
        }
	}
	
	/**
	 * not used
	 * Pre: none
	 * Post: none
	 */
	public void keyPressed(KeyEvent e) {
		
	}
	
	/**
	 * stops movement when the keys are released
	 * Pre: none
	 * Post: tells player that certain things are false after key is released
	 */
	public void keyReleased(KeyEvent e) {
		if(e.getKeyChar() == 'a'){
			player.setMovingLeft(false);
        }
        if(e.getKeyChar() == 'd'){
        	player.setMovingRight(false);
        }
        if(e.getKeyChar() == 'w'){
        	player.setMovingUp(false);
        }
        if(e.getKeyChar() == 's'){
        	player.setMovingDown(false);
        }
        
        if(e.getKeyChar() == 'j'){
			player.setLookingLeft(false);
        }
        if(e.getKeyChar() == 'l'){
        	player.setLookingRight(false);
        }
        if(e.getKeyChar() == 'k'){
        	player.setLookingUp(false);
        }
        if(e.getKeyChar() == 'i'){
        	player.setLookingDown(false);
        }
        if(e.getKeyChar() == 'c'){
        	player.setJumping(false);
        }
        if(e.getKeyChar() == 'q'){
        	checkPortal = false;
        }
        if(e.getKeyChar() == 'e'){
        	checkPortal2 = false;
        }
	}
}
