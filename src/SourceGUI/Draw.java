package SourceGUI;

import java.awt.*; 
import javax.swing.*; 

public class Draw {
	private int[] xPoints = new int[4]; //gets the x cords of the squares drawn on the screen
	private int[] yPoints = new int[4]; //gets the y cords of the squares drawn on the screen
	private int wallType; //the type of wall, either a wall, portal or exit
	
	/**
	 * initializes the arrays related to each sides x and y cords
	 * @param xCords array storing the x cords of the 4 corners
	 * @param yCords array storing the y cords of the 4 corners
	 * @param type the type of block (could be a wall, portal, exit)
	 */
	public Draw(int[] xCords, int[] yCords, int type) {
		xPoints[0] = xCords[0];
		xPoints[1] = xCords[2];
		xPoints[2] = xCords[3];
		xPoints[3] = xCords[1];
		yPoints[0] = yCords[0];
		yPoints[1] = yCords[2];
		yPoints[2] = yCords[3];
		yPoints[3] = yCords[1];
		wallType = type;

	}
	
	/**
	 * draws the squares on the screen
	 * Pre: xCords and yCords must be filled
	 * Post: draws a polygon that contains the four corners of the square
	 */
    public void draw(Graphics g) {
    	Graphics2D g2D = (Graphics2D) g;
    	Polygon p = new Polygon(xPoints, yPoints, 4); //creates a new polygon where each corner is at the point at each index of the x and y cord array 
    	if(wallType == 3) { //wall type 3 means its is an exit and is coloured green
    		g2D.setColor(Color.GREEN);
    	} else if(wallType == 0) { //wall type 0 means its a regular wall and is grey
    		g2D.setColor(Color.GRAY);
    	}
    	else if(wallType == 1) { //wall type 1 means its the red portal and is colour red
    		g2D.setColor(Color.RED);
    	} else { //if type equals 2 then is the second yellow portal
    		g2D.setColor(Color.YELLOW);
    	}
    	g.fillPolygon(p); //draws the polygon with its specified colour
    	g2D.setColor(Color.BLUE);
    	g.drawPolygon(p); //adds a blue outline to all the drawn polygons
    }
}
