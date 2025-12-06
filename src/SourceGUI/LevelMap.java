package SourceGUI;
import java.awt.Dimension;
import java.awt.Toolkit;
import java.util.ArrayList;

public class LevelMap {
	Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
    final double PANEL_WIDTH = screenSize.getWidth(); //Sets the panels width to your screens size
    final double PANEL_HEIGHT = screenSize.getHeight(); //Sets the Panels Height to your screen size
	private int level; //the current level
	private wallBlock[][][] levelLayout; //the levels layout of wallblocks and air blocks
	private ArrayList<int[]> hasSides = new ArrayList<int[]>(); //array containing all open sides of the wallblocks
	private LevelLayout layout; //level layout object used to get the level layout
	private int layoutX; //the layouts x length
	private int layoutY; //the layouts y length
	private int layoutZ; //the layouts z length
	private static boolean portalOne; //if portal one exists anywhere in the map
	private static boolean portalTwo; //if portal two exists anywhere in the map
	private static int[][] portalOneLocation; //array containing the location of portal one
	private static int[][] portalTwoLocation; //array containing the location of portal two
	
	/**
	 * Initializes different fields related to the levels layout and it's size
	 * @param levelNum the current level
	 */
	public LevelMap(int levelNum) {
		level = levelNum;
		layout  = new LevelLayout(level);
		layout.buildLayout();
		layoutX = layout.getLayoutX();
		layoutY = layout.getLayoutY();
		layoutZ = layout.getLayoutZ();
		levelLayout = layout.getLevelLayout();
		portalOne = false;
		portalTwo = false;
		portalOneLocation = new int[2][3];
		portalTwoLocation = new int[2][3];
	}
	
	/**
	 * gets the levelLayout array and returns it
	 * Pre: buildLayout must already have been called
	 * Post: returns levelLayout
	 */
	public wallBlock[][][] getLayout() {
		return levelLayout;
	}
	
	/**
	 * checks every index in the levelLayout array and determines which wall cubes has sides that are open (not covered by another wall)
	 * Pre: levelLayout must have walls in it 
	 * Post: creates a new array with every open side in the entire layout
	 */
	public void findOpenSides() { 
		for(int i = 0; i < layoutZ; i++) { //checks every index of the levelLayout 3D array
			for(int g = 0; g < layoutY; g++) {
				for(int h = 0; h < layoutX; h++) {
					if(levelLayout[i][g][h].isEmpty() == true) { 
						//checks for opensides
						//done by first checking if the current index is an empty wallblock
						//then checks all surrounding wallblocks, checking up, down, left, right, forwad and backwards
						//if that wallblock is not empty then the side between the two wallblocks is open and is set to an open side
						//depending on which way the not empty block is affects which side is set to open
						
						if(h != layoutX - 1 && levelLayout[i][g][h + 1].isEmpty() == false) { //checks the wallblock one X greater
							levelLayout[i][g][h + 1].setOpenSide(3); 
						}
						if(h != 0 && levelLayout[i][g][h - 1].isEmpty() == false) { //checks the wallblock one X less
							levelLayout[i][g][h - 1].setOpenSide(4);
						}
						if(g != layoutY - 1 && levelLayout[i][g + 1][h].isEmpty() == false) { //checks the wallblock one Y greater
							levelLayout[i][g + 1][h].setOpenSide(2);
						}
						if(g != 0 && levelLayout[i][g - 1][h].isEmpty() == false) { //checks the wallblock one Y less
							levelLayout[i][g - 1][h].setOpenSide(5);
						}
						if(i != layoutZ - 1 && levelLayout[i + 1][g][h].isEmpty() == false) { //checks the wallblock one Z greater 
							levelLayout[i + 1][g][h].setOpenSide(1);
						}
						if(i != 0 && levelLayout[i - 1][g][h].isEmpty() == false) { //checks the wallblock one Z less
							levelLayout[i - 1][g][h].setOpenSide(6);
						}
					}
				}
			}
		}
	}
	
	/**
	 * sorts all the open sides so that the sides closest to the player are at the start of the arrayList
	 * Pre: findOpenSides must be called for this to work
	 * Post: returns the arrayList sideOrder which contains the location or each side orders from closet to farthers from the player
	 */
	public ArrayList<int[]> sortOpenSide(double playerX, double playerY, int playerZ) {
		
		ArrayList<int[]> upNext = new ArrayList<int[]>(); //used for BFS
		ArrayList<int[]> sideOrder = new ArrayList<int[]>(); //list that contains all open sides from closest to farthest
		boolean[][][] blockVisited = new boolean[layoutZ][layoutY][layoutX]; //visited array for BFS
		for(int i = 0; i < layoutZ; i++) { //Initializes all points of the visited array as false
			for(int g = 0; g < layoutY; g++) {
				for(int h = 0; h < layoutX; h++) {
					blockVisited[i][g][h] = false;
				}
			}
		}
		
		//figures out which open sides are closest to the player so you can draw them last
		//when they are drawn last they can be seen over othher open sides
		//uses BFS starting from the players position across the 3D array to figure out which wallblocks are the closest to the player
		
		int index = 0; //current index of the BFS
		upNext.add(new int[3]); //add the wallblock that the player is currently at
		upNext.get(upNext.size() - 1)[0] = (int) playerX;
		upNext.get(upNext.size() - 1)[1] = (int) playerY;
		upNext.get(upNext.size() - 1)[2] = playerZ;
		while(upNext.size() != index) {//stops the BFS when there is no other wallblocks to search
			int blockX = upNext.get(index)[0]; //the current wallblocks X value
			int blockY = upNext.get(index)[1]; //the current wallblocks Y value
			int blockZ = upNext.get(index)[2]; //the current wallblocks Z value
			blockVisited[blockZ][blockY][blockX] = true; //this wallblock has now been visited
			int numOpenSides = levelLayout[blockZ][blockY][blockX].getNumOpenSides(); //figures out how many open sides this wallblock has
			if(levelLayout[blockZ][blockY][blockX].isEmpty() == false) { //only check for opensides of wallblocks that are not empty
				int[] isSideOpen = levelLayout[blockZ][blockY][blockX].getOpenSides(); //gets the array of open sides
				if(numOpenSides == 1) { //if there is one open side just add it to the sort open sides array
						sideOrder.add(new int[5]);
						sideOrder.get(sideOrder.size() - 1)[0] = blockX;
						sideOrder.get(sideOrder.size() - 1)[1] = blockY;
						sideOrder.get(sideOrder.size() - 1)[2] = blockZ;
						sideOrder.get(sideOrder.size() - 1)[3] = isSideOpen[0];
						if(levelLayout[blockZ][blockY][blockX].isExit()) { //if the open side is an exit set its type to an exit when drawn
							sideOrder.get(sideOrder.size() - 1)[4] = 3;
						}
						else if(levelLayout[blockZ][blockY][blockX].isPortal(1, isSideOpen[0])) { //if the open side is the red portal set its type to 1
							sideOrder.get(sideOrder.size() - 1)[4] = 1;
						} else if(levelLayout[blockZ][blockY][blockX].isPortal(2, isSideOpen[0])) { //if the open side is the yellow portal set its type to 2
							sideOrder.get(sideOrder.size() - 1)[4] = 2;
						} else {
							sideOrder.get(sideOrder.size() - 1)[4] = 0; //if its a regular open side set its type to 0
						}
				} else if(numOpenSides > 1){ //if the wallblock has multiple open sides figure out which ones are visible to the player
					for(int i = 0; i < numOpenSides; i++) {
						boolean pass = false;
						if(isSideOpen[i] == 1) {
							if(playerZ < blockZ) { //for example side 1 is the bottom side of the wallblock and if the player is below the wallblock this side should be drawn
								pass = true;
							}
						}else if(isSideOpen[i] == 2) {
							if(playerY < blockY) {
								pass = true;
							}
						}else if(isSideOpen[i] == 3) {
							if(playerX < blockX) {
								pass = true;
							}
						}else if(isSideOpen[i] == 4) {
							if(playerX - 1 > blockX) {
								pass = true;
							}
						}else if(isSideOpen[i] == 5) {
							if(playerY - 1 > blockY) {
								pass = true;
							}
						}else if(isSideOpen[i] == 6) {
							if(playerZ > blockZ) {
								pass = true;
							}
						}
						if(pass) { //if the side is seen by the player add it to the sorted open sides list
							sideOrder.add(new int[5]);
							sideOrder.get(sideOrder.size() - 1)[0] = blockX;
							sideOrder.get(sideOrder.size() - 1)[1] = blockY;
							sideOrder.get(sideOrder.size() - 1)[2] = blockZ;
							sideOrder.get(sideOrder.size() - 1)[3] = isSideOpen[i];
							if(levelLayout[blockZ][blockY][blockX].isExit()) {
								sideOrder.get(sideOrder.size() - 1)[4] = 3;
							}
							else if(levelLayout[blockZ][blockY][blockX].isPortal(1, isSideOpen[i])) {
								sideOrder.get(sideOrder.size() - 1)[4] = 1;
							} else if(levelLayout[blockZ][blockY][blockX].isPortal(2, isSideOpen[i])) {
								sideOrder.get(sideOrder.size() - 1)[4] = 2;
							} else {
								sideOrder.get(sideOrder.size() - 1)[4] = 0;
							}
						}
					}
				}
			}
			if(blockX != layoutX - 1 && blockVisited[blockZ][blockY][blockX + 1] == false) { //for the BFS checks if the wallblock above, below, left, right, infront and behind have been visited or not
				blockVisited[blockZ][blockY][blockX + 1] = true; //if they have not been visited set them to visited and add them to the upNext list so they can be checked for open sides next
				upNext.add(new int[3]);
				upNext.get(upNext.size() - 1)[0] = blockX + 1;
				upNext.get(upNext.size() - 1)[1] = blockY;
				upNext.get(upNext.size() - 1)[2] = blockZ;
			}
			if(blockX != 0 && blockVisited[blockZ][blockY][blockX - 1] == false) {
				blockVisited[blockZ][blockY][blockX - 1] = true;
				upNext.add(new int[3]);
				upNext.get(upNext.size() - 1)[0] = blockX - 1;
				upNext.get(upNext.size() - 1)[1] = blockY;
				upNext.get(upNext.size() - 1)[2] = blockZ;
			}
			if(blockY != layoutY - 1 && blockVisited[blockZ][blockY + 1][blockX] == false) {
				blockVisited[blockZ][blockY + 1][blockX] = true;
				upNext.add(new int[3]);
				upNext.get(upNext.size() - 1)[0] = blockX;
				upNext.get(upNext.size() - 1)[1] = blockY + 1;
				upNext.get(upNext.size() - 1)[2] = blockZ;
			}
			if(blockY != 0 && blockVisited[blockZ][blockY - 1][blockX] == false) {
				blockVisited[blockZ][blockY - 1][blockX] = true;
				upNext.add(new int[3]);
				upNext.get(upNext.size() - 1)[0] = blockX;
				upNext.get(upNext.size() - 1)[1] = blockY - 1;
				upNext.get(upNext.size() - 1)[2] = blockZ;
			}
			if(blockZ != layoutZ - 1 && blockVisited[blockZ + 1][blockY][blockX] == false) {
				blockVisited[blockZ + 1][blockY][blockX] = true;
				upNext.add(new int[3]);
				upNext.get(upNext.size() - 1)[0] = blockX;
				upNext.get(upNext.size() - 1)[1] = blockY;
				upNext.get(upNext.size() - 1)[2] = blockZ + 1;
			}
			if(blockZ != 0 && blockVisited[blockZ - 1][blockY][blockX] == false) {
				blockVisited[blockZ - 1][blockY][blockX] = true;
				upNext.add(new int[3]);
				upNext.get(upNext.size() - 1)[0] = blockX;
				upNext.get(upNext.size() - 1)[1] = blockY;
				upNext.get(upNext.size() - 1)[2] = blockZ - 1;
			}	
			index += 1;
		}
		return sideOrder;
	}
	
	/**
	 * uses trig to calculate using the distance from each corner of the open side where its xCord would lie on a 2D plane
	 * Pre: this will only work properly is sortSideOrder is called before this
	 * Post: returns an array containing 4 xCords for each corner of each open side
	 */
	public int[] getPointX(int[] openSide, double playerX, double playerY, int playerAngle) {
		
		//takes an openside and figures out it's X cord's when its drawn on the JPanel
		int blockX = openSide[0]; //sets the opensides X, Y and Z cords from the levelLayout
		int blockY = openSide[1];
		int blockZ = openSide[2];
		int theOpenSide = openSide[3]; //figures out which side is the open side
		int wallType = openSide[4]; //what is the type of the wall
		boolean fail = false; //open side fails if the open side is behind the player and not shown on the JPanel
		
		int[] sideXCords = levelLayout[blockZ][blockY][blockX].getSideXVertexCords(theOpenSide); //gets the X cords of each corner of the openSide
		int[] sideYCords = levelLayout[blockZ][blockY][blockX].getSideYVertexCords(theOpenSide); //gets the Y cords of each corner of the openSide
		double[] xHypot = new double[4];
		double[] proAngle = new double[4];
		for(int i = 0; i < 4; i++) {
			xHypot[i] = Math.sqrt(Math.pow(sideXCords[i] - playerX, 2) + Math.pow(sideYCords[i] - playerY, 2)); //gets the distance between the player and each corner of the openSide ignoring the Z value
			proAngle[i] = setProAngle(sideXCords[i] - playerX, sideYCords[i] - playerY); //gets the angle between the player and each corner
		}
		double[] xDistance = new double[4];
		double[] yDistance = new double[4];

		for(int i = 0; i < 4; i++) {
			double setAngle = (playerAngle - (proAngle[i] - 90)) % 360; //adjusts the angle between the player and the corner to account for the xAngle of the player

			xDistance[i] = xHypot[i] * Math.sin(Math.toRadians(setAngle)); //gets the horizontal distance between the player and the corners
			yDistance[i] = xHypot[i] * Math.cos(Math.toRadians(setAngle)); //get the vertical distance between the player and the corners
		}
		int[] newXCords = new int[4];
		int[] failCords = new int[4];
		for(int i = 0; i < 4; i++) {
			double setAngle = (playerAngle - (proAngle[i] - 90)) % 360;
			failCords[i] = -1;
			if((setAngle <= 180 && setAngle >= 0) || (setAngle < -180)) { //checks if the player is looking at the corner and it is to the left of the player
				newXCords[i] = (int) (Math.abs(xDistance[i] / yDistance[i] * 500) * -1 + (int) PANEL_WIDTH / 2); //gets the distance the corner is from the center and make it larger multiplying it by 500
			} else if((setAngle <= 0 && setAngle >= -180) || (setAngle >= 180)) { //do the same thing for right of the player
				newXCords[i] = (int) Math.abs(xDistance[i] / yDistance[i] * 500) + (int) PANEL_WIDTH / 2;
			} else { // if the corner is behind the player dont draw it
				fail = true;
			}
		}
		if (fail == false) {
			return newXCords;
		} else {
			return failCords;
		}
		
	}
	
	/**
	 * uses trig to calculate using the distance from each corner of the open side where its yCord would lie on a 2D plane
	 * Pre: this will only work properly is sortSideOrder is called before this
	 * Post: returns an array containing 4 yCords for each corner of each open side
	 */
	public int[] getPointY(int[] openSide, double playerX, double playerY, double playerZ, int playerAngleX, int playerAngleZ) {
		int blockX = openSide[0];  //first part is same as getting the X points
		int blockY = openSide[1];
		int blockZ = openSide[2];
		int theOpenSide = openSide[3];
		int wallType = openSide[4];
		boolean fail = false;
		
		int[] sideXCords = levelLayout[blockZ][blockY][blockX].getSideXVertexCords(theOpenSide);
		int[] sideYCords = levelLayout[blockZ][blockY][blockX].getSideYVertexCords(theOpenSide);
		int[] sideZCords = levelLayout[blockZ][blockY][blockX].getSideZVertexCords(theOpenSide);
		double[] xHypot = new double[4];
		double[] proAngle = new double[4];		
		for(int i = 0; i < 4; i++) {
			xHypot[i] = Math.sqrt(Math.pow(sideXCords[i] - playerX, 2) + Math.pow(sideYCords[i] - playerY, 2));
			proAngle[i] =  setProAngle(sideXCords[i] - playerX, sideYCords[i] - playerY);
		}
		double[] yDistance = new double[4];
		double[] zDistance = new double[4];
		
		for(int i = 0; i < 4; i++) {
			double setAngle = (playerAngleX - (proAngle[i] - 90)) % 360;

			yDistance[i] = xHypot[i] * Math.cos(Math.toRadians(setAngle)); //only need the yDistance because the horizontal distance is not accounted for in getting the height
		}
		
		double[] zHypot = new double[4];
		for(int i = 0; i < 4; i++) {
			zHypot[i] = Math.sqrt(Math.pow(sideZCords[i] - playerZ, 2) + Math.pow(yDistance[i], 2)); //gets the distance between the player and the corners ignoring the horizontal distance
			proAngle[i] = setProAngle(sideZCords[i] - playerZ, yDistance[i]); //gets the angle between the player and the corner
		}
		
	
		for(int i = 0; i < 4; i++) {
			double setAngle = (playerAngleZ - (proAngle[i] - 90)) % 360; //accounts for the yAngle (how much the player is looking up or down)
			zDistance[i] = xHypot[i] * Math.sin(Math.toRadians(setAngle)); //gets the vertical distance and the height distance between the corners
			yDistance[i] = xHypot[i] * Math.cos(Math.toRadians(setAngle));
		}
		
		
		
		int[] newYCords = new int[4];
		int[] failCords = new int[4];
		for(int i = 0; i < 4; i++) {
			double setAngle = (playerAngleZ - (proAngle[i] - 90)) % 360;
			
			failCords[i] = -1;
			if((setAngle <= 90 && setAngle >= 0) || (setAngle < -270)) { //checks if the player is looking at the corner and it is below of the player
				newYCords[i] = (int) (Math.abs(zDistance[i] / yDistance[i] * 500) * -1 + (int) PANEL_HEIGHT / 2);
			} else if((setAngle <= 0 && setAngle >= -90) || (setAngle >= 270)) { //checks if the player is looking at the corner and it is above of the player
				newYCords[i] = (int) Math.abs(zDistance[i] / yDistance[i] * 500) + (int) PANEL_HEIGHT / 2;
			} else {
				fail = true; //fails if the corner is behind the player
			}
		}
		if (fail == false) {
			return newYCords;
		} else {
			return failCords;
		}
		
	}
	
	/**
	 * takes two lines that are in a right angle triangle and uses inverse tan to find the angle of the corner these lines meet at
	 * Pre: y cannot equal 0 because dividing by 0 is a math error 
	 * Post: returns the angle of the two lines
	 */
	private double setProAngle(double x, double y) { //gets the angle depending on what quadrant the angle is in
		if(x >= 0 && y >= 0) {
			return 90 - Math.toDegrees(Math.atan(x / y));
		} else if(x < 0 && y >= 0) {
			return 90 + Math.toDegrees(Math.atan((-x) / y));
		} else if(x < 0 && y < 0) {
			return 180 + (90 - Math.toDegrees(Math.atan((-x) / (-y))));
		} else {
			return 270 + Math.toDegrees(Math.atan(x / (-y)));
		}
	}
	
	/**
	 * takes in an open side and checks if the player is looking directly at it, if you try to summon a portal it will set that side as a portal and will replace the the old portal if necessary
	 * Pre: portal type must be between 1 and 2 because there are only 2 portals
	 * Post: if the player is looking at the given open side and trying to place a portal this open side will become a portal square
	 */
	public boolean findPortal(int[] xCords, int[] yCords, int[] openSide, int type) {
		//called when the player is trying the place a portal
		//looks at the open side drawn on the JPanel and checks if the circle in the center of the screen is inside the open side
		double xCenter = PANEL_WIDTH / 2;
		double yCenter = PANEL_HEIGHT / 2;
		if(Math.max(Math.max(yCords[0] , yCords[1]), Math.max(yCords[2], yCords[3])) > yCenter && Math.min(Math.min(yCords[0] , yCords[1]), Math.min(yCords[2], yCords[3])) < yCenter) { //checks if the center is between the largers Y cord of the corner and the smallest Y cord of the corners
			if(Math.max(Math.max(xCords[0] , xCords[1]), Math.max(xCords[2], xCords[3])) > xCenter && Math.min(Math.min(xCords[0] , xCords[1]), Math.min(xCords[2], xCords[3])) < xCenter) { //does the same thing with the X cords
				int portalSide = openSide[3]; //uses the openside to figure out the portal side
				int portalX = openSide[0]; //portals cords are at the same wallblock as the open side it is place on
				int portalY = openSide[1];
				int portalZ = openSide[2];
				if(portalZ > 0) {
					int numOpenSides = levelLayout[portalZ - 1][portalY][portalX].getNumOpenSides(); //since the portal is two block high checks if the block below has an open side to take the portal
					int[] sides = levelLayout[portalZ - 1][portalY][portalX].getOpenSides(); 
					for(int i = 0; i < numOpenSides; i++) {
						if (sides[i] == portalSide) { //checks if the wallblocks open sides equal the portal side
							if(type == 1 && portalOne == false) { //if no portal one has been placed down it is now set the true
								portalOne = true;
							} else if(type == 2 && portalTwo == false) { //if no portal otwo has been placed down it is now set the true
								portalTwo = true;
							} else if(type == 1 && portalOne == true) { //if there is already a portal 1 replace the old one
								levelLayout[portalOneLocation[0][2]][portalOneLocation[0][1]][portalOneLocation[0][0]].removePortal(1);
								levelLayout[portalOneLocation[1][2]][portalOneLocation[1][1]][portalOneLocation[1][0]].removePortal(1);
							} else if(type == 2 && portalTwo == true) { //if there is already a portal 2 replace the old one
								levelLayout[portalTwoLocation[0][2]][portalTwoLocation[0][1]][portalTwoLocation[0][0]].removePortal(2);
								levelLayout[portalTwoLocation[1][2]][portalTwoLocation[1][1]][portalTwoLocation[1][0]].removePortal(2);
							}
							if(type == 1) { //saves the portals location for when it is removed
								portalOneLocation[0][0] = portalX;
								portalOneLocation[0][1] = portalY;
								portalOneLocation[0][2] = portalZ;
								portalOneLocation[1][0] = portalX;
								portalOneLocation[1][1] = portalY;
								portalOneLocation[1][2] = portalZ - 1;
							} else if(type == 2) {
								portalTwoLocation[0][0] = portalX;
								portalTwoLocation[0][1] = portalY;
								portalTwoLocation[0][2] = portalZ;
								portalTwoLocation[1][0] = portalX;
								portalTwoLocation[1][1] = portalY;
								portalTwoLocation[1][2] = portalZ - 1;
							}
							levelLayout[portalZ][portalY][portalX].setPortal(portalSide, type); //sets the portal side to a portal in the wallblock class
							levelLayout[portalZ - 1][portalY][portalX].setPortal(portalSide, type);
							return true; //portal has been placed
						}
					}
				//portal was suppose to be able to be placed on roofs and floors but their was to many bugs to fix in the given time
//				} else if(portalZ < layoutZ - 1) { 
//					int numOpenSides = levelLayout[portalZ + 1][portalY][portalX].getNumOpenSides();
//					int[] sides = levelLayout[portalZ + 1][portalY][portalX].getOpenSides();
//					for(int i = 0; i < numOpenSides; i++) {
//						if (sides[i] == portalSide) {
//							if(type == 1 && portalOne == false) {
//								portalOne = true;
//							} else if(type == 2 && portalTwo == false) {
//								portalTwo = true;
//							} else if(type == 1 && portalOne == true) {
//								levelLayout[portalOneLocation[0][2]][portalOneLocation[0][1]][portalOneLocation[0][0]].removePortal(1);
//								levelLayout[portalOneLocation[1][2]][portalOneLocation[1][1]][portalOneLocation[1][0]].removePortal(1);
//							} else if(type == 2 && portalTwo == true) {
//								levelLayout[portalTwoLocation[0][2]][portalTwoLocation[0][1]][portalTwoLocation[0][0]].removePortal(2);
//								levelLayout[portalTwoLocation[1][2]][portalTwoLocation[1][1]][portalTwoLocation[1][0]].removePortal(2);
//							}
//							if(type == 1) {
//								portalOneLocation[0][0] = portalX;
//								portalOneLocation[0][1] = portalY;
//								portalOneLocation[0][2] = portalZ;
//								portalOneLocation[1][0] = portalX;
//								portalOneLocation[1][1] = portalY;
//								portalOneLocation[1][2] = portalZ + 1;
//							} else if(type == 2) {
//								portalTwoLocation[0][0] = portalX;
//								portalTwoLocation[0][1] = portalY;
//								portalTwoLocation[0][2] = portalZ;
//								portalTwoLocation[1][0] = portalX;
//								portalTwoLocation[1][1] = portalY;
//								portalTwoLocation[1][2] = portalZ + 1;
//							}
//							levelLayout[portalZ][portalY][portalX].setPortal(portalSide, type);
//							levelLayout[portalZ + 1][portalY][portalX].setPortal(portalSide, type);
//							return true;
//						}
//					}
//				} else if(portalY > 0) {
//					int numOpenSides = levelLayout[portalZ][portalY - 1][portalX].getNumOpenSides();
//					int[] sides = levelLayout[portalZ][portalY - 1][portalX].getOpenSides();
//					for(int i = 0; i < numOpenSides; i++) {
//						if (sides[i] == portalSide) {
//							if(type == 1 && portalOne == false) {
//								portalOne = true;
//							} else if(type == 2 && portalTwo == false) {
//								portalTwo = true;
//							} else if(type == 1 && portalOne == true) {
//								levelLayout[portalOneLocation[0][2]][portalOneLocation[0][1]][portalOneLocation[0][0]].removePortal(1);
//								levelLayout[portalOneLocation[1][2]][portalOneLocation[1][1]][portalOneLocation[1][0]].removePortal(1);
//							} else if(type == 2 && portalTwo == true) {
//								levelLayout[portalTwoLocation[0][2]][portalTwoLocation[0][1]][portalTwoLocation[0][0]].removePortal(2);
//								levelLayout[portalTwoLocation[1][2]][portalTwoLocation[1][1]][portalTwoLocation[1][0]].removePortal(2);
//							}
//							if(type == 1) {
//								portalOneLocation[0][0] = portalX;
//								portalOneLocation[0][1] = portalY;
//								portalOneLocation[0][2] = portalZ;
//								portalOneLocation[1][0] = portalX;
//								portalOneLocation[1][1] = portalY - 1;
//								portalOneLocation[1][2] = portalZ;
//							} else if(type == 2) {
//								portalTwoLocation[0][0] = portalX;
//								portalTwoLocation[0][1] = portalY;
//								portalTwoLocation[0][2] = portalZ;
//								portalTwoLocation[1][0] = portalX;
//								portalTwoLocation[1][1] = portalY - 1;
//								portalTwoLocation[1][2] = portalZ;
//							}
//							levelLayout[portalZ][portalY][portalX].setPortal(portalSide, type);
//							levelLayout[portalZ][portalY - 1][portalX].setPortal(portalSide, type);
//							return true;
//						}
//					}
//				} else if(portalY < layoutY - 1) {
//					int numOpenSides = levelLayout[portalZ][portalY + 1][portalX].getNumOpenSides();
//					int[] sides = levelLayout[portalZ][portalY + 1][portalX].getOpenSides();
//					for(int i = 0; i < numOpenSides; i++) {
//						if (sides[i] == portalSide) {
//							if(type == 1 && portalOne == false) {
//								portalOne = true;
//							} else if(type == 2 && portalTwo == false) {
//								portalTwo = true;
//							} else if(type == 1 && portalOne == true) {
//								levelLayout[portalOneLocation[0][2]][portalOneLocation[0][1]][portalOneLocation[0][0]].removePortal(1);
//								levelLayout[portalOneLocation[1][2]][portalOneLocation[1][1]][portalOneLocation[1][0]].removePortal(1);
//							} else if(type == 2 && portalTwo == true) {
//								levelLayout[portalTwoLocation[0][2]][portalTwoLocation[0][1]][portalTwoLocation[0][0]].removePortal(2);
//								levelLayout[portalTwoLocation[1][2]][portalTwoLocation[1][1]][portalTwoLocation[1][0]].removePortal(2);
//							}
//							if(type == 1) {
//								portalOneLocation[0][0] = portalX;
//								portalOneLocation[0][1] = portalY;
//								portalOneLocation[0][2] = portalZ;
//								portalOneLocation[1][0] = portalX;
//								portalOneLocation[1][1] = portalY + 1;
//								portalOneLocation[1][2] = portalZ;
//							} else if(type == 2) {
//								portalTwoLocation[0][0] = portalX;
//								portalTwoLocation[0][1] = portalY;
//								portalTwoLocation[0][2] = portalZ;
//								portalTwoLocation[1][0] = portalX;
//								portalTwoLocation[1][1] = portalY + 1;
//								portalTwoLocation[1][2] = portalZ;
//							}
//							levelLayout[portalZ][portalY][portalX].setPortal(portalSide, type);
//							levelLayout[portalZ][portalY + 1][portalX].setPortal(portalSide, type);
//							return true;
//						}
//					}
//				} else if(portalX > 0) {
//					int numOpenSides = levelLayout[portalZ][portalY][portalX - 1].getNumOpenSides();
//					int[] sides = levelLayout[portalZ][portalY][portalX - 1].getOpenSides();
//					for(int i = 0; i < numOpenSides; i++) {
//						if (sides[i] == portalSide) {
//							if(type == 1 && portalOne == false) {
//								portalOne = true;
//							} else if(type == 2 && portalTwo == false) {
//								portalTwo = true;
//							} else if(type == 1 && portalOne == true) {
//								levelLayout[portalOneLocation[0][2]][portalOneLocation[0][1]][portalOneLocation[0][0]].removePortal(1);
//								levelLayout[portalOneLocation[1][2]][portalOneLocation[1][1]][portalOneLocation[1][0]].removePortal(1);
//							} else if(type == 2 && portalTwo == true) {
//								levelLayout[portalTwoLocation[0][2]][portalTwoLocation[0][1]][portalTwoLocation[0][0]].removePortal(2);
//								levelLayout[portalTwoLocation[1][2]][portalTwoLocation[1][1]][portalTwoLocation[1][0]].removePortal(2);
//							}
//							if(type == 1) {
//								portalOneLocation[0][0] = portalX;
//								portalOneLocation[0][1] = portalY;
//								portalOneLocation[0][2] = portalZ;
//								portalOneLocation[1][0] = portalX - 1;
//								portalOneLocation[1][1] = portalY;
//								portalOneLocation[1][2] = portalZ;
//							} else if(type == 2) {
//								portalTwoLocation[0][0] = portalX;
//								portalTwoLocation[0][1] = portalY;
//								portalTwoLocation[0][2] = portalZ;
//								portalTwoLocation[1][0] = portalX - 1;
//								portalTwoLocation[1][1] = portalY;
//								portalTwoLocation[1][2] = portalZ;
//							}
//							levelLayout[portalZ][portalY][portalX].setPortal(portalSide, type);
//							levelLayout[portalZ][portalY][portalX - 1].setPortal(portalSide, type);
//							return true;
//						}
//					}
//				} else if(portalX < layoutX - 1) {
//					int numOpenSides = levelLayout[portalZ][portalY][portalX + 1].getNumOpenSides();
//					int[] sides = levelLayout[portalZ][portalY][portalX + 1].getOpenSides();
//					for(int i = 0; i < numOpenSides; i++) {
//						if (sides[i] == portalSide) {
//							if(type == 1 && portalOne == false) {
//								portalOne = true;
//							} else if(type == 2 && portalTwo == false) {
//								portalTwo = true;
//							} else if(type == 1 && portalOne == true) {
//								levelLayout[portalOneLocation[0][2]][portalOneLocation[0][1]][portalOneLocation[0][0]].removePortal(1);
//								levelLayout[portalOneLocation[1][2]][portalOneLocation[1][1]][portalOneLocation[1][0]].removePortal(1);
//							} else if(type == 2 && portalTwo == true) {
//								levelLayout[portalTwoLocation[0][2]][portalTwoLocation[0][1]][portalTwoLocation[0][0]].removePortal(2);
//								levelLayout[portalTwoLocation[1][2]][portalTwoLocation[1][1]][portalTwoLocation[1][0]].removePortal(2);
//							}
//							if(type == 1) {
//								portalOneLocation[0][0] = portalX;
//								portalOneLocation[0][1] = portalY;
//								portalOneLocation[0][2] = portalZ;
//								portalOneLocation[1][0] = portalX + 1;
//								portalOneLocation[1][1] = portalY;
//								portalOneLocation[1][2] = portalZ;
//							} else if(type == 2) {
//								portalTwoLocation[0][0] = portalX;
//								portalTwoLocation[0][1] = portalY;
//								portalTwoLocation[0][2] = portalZ;
//								portalTwoLocation[1][0] = portalX + 1;
//								portalTwoLocation[1][1] = portalY;
//								portalTwoLocation[1][2] = portalZ;
//							}
//							levelLayout[portalZ][portalY][portalX].setPortal(portalSide, type);
//							levelLayout[portalZ][portalY][portalX + 1].setPortal(portalSide, type);
//							return true;
//						}
//					}
				}
			}
		}
		return false; //if portal can't be placed return false
	}
	
	/**
	 * checks to see if both portals have been placed so that player can teleport
	 * Pre: nothing
	 * Post: returns true if both portals are placed
	 */
	public boolean portalExist() {
		if(portalOne == true && portalTwo == true) { //checks if both portals have been placed so the player can teleport
			return true;
		} else {
			return false;
		}
	}
	
	/**
	 * gets the location of the red portal (type 1)
	 * Pre: portalOne must be placed
	 * Post: returns the portals cords
	 */
	public int[][] getPortalOneLoc(){
		return portalOneLocation;
	}
	
	/**
	 * gets the location of the yellow portal (type 2)
	 * Pre: portalTwo must be placed
	 * Post: returns the portals cords
	 */
	public int[][] getPortalTwoLoc(){
		return portalTwoLocation;
	}
}
