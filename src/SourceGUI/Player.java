package SourceGUI;

public class Player {
	
	private double playerX; //players X position in the levelLayout
	private double playerY; //players Y position in the levelLayout
	private double playerZ; //players Z position in the levelLayout
	private int angleX; //the players X angle (left and right angle)
	private int angleY; //the players Y andle (up and down angle)
	private boolean movingLeft; //checks if the player is moving left
	private boolean movingRight; //checks if the player is moving right
	private boolean movingUp; //checks if the player is moving forward
	private boolean movingDown; //checks if the player is moving backwards
	private boolean lookingLeft; //checks if the player is looking left
	private boolean lookingRight; //checks if the player is looking right
	private boolean lookingUp; //checks if the player is looking up
	private boolean lookingDown; //checks if the player is looking down
	private boolean jumping; //checks if the player is jumping upwards
	private boolean up; //checks if the player is moving up
	private double increase; //the increase of the player when he is jumping
	private int levelNum; //the level number
	private wallBlock[][][] levelLayout; //the levelLayout with wallblocks
	private LevelMap map; //levelMap object used with the levelLayout
	private boolean completed; //checks if the level has been completed
	
	/**
	 * player constructor initializes fields related to the player attributes like moving and looking
	 * @param startX the players starting x position
	 * @param startY the players starting y position
	 * @param startAngleX the players starting xAngle (left right)
	 * @param startAngleY the players starting yAngle (up down)
	 * @param level the current level
	 */
	public Player(int startX, int startY, int startAngleX, int startAngleY, int level) {
		playerX = startX;
		playerY = startY;
		playerZ = 2;
		angleX = 0;
		angleY = 0;
		movingLeft = false;
		movingRight = false;
		movingUp = false;
		movingDown = false;
		lookingLeft = false;
		lookingRight = false;
		lookingUp = false;
		lookingDown = false;
		jumping = false;
		up = false;
		increase = 0;
		levelNum = level;
		map = new LevelMap(levelNum);
		completed = false;
		
	}
	
	/**
	 * gets the levels layout and returns it
	 * Pre: none
	 * Post: returns levelLayout
	 */
	public void setLevelLayout(wallBlock[][][] layout) {
		levelLayout = layout;
	}
	
	/**
	 * gets where the players new x coordinate is
	 * Pre: x cord must be within the layouts max X cord
	 * Post: returns the new X position
	 */
	public double newPlayerX() {
		return playerX;
	}
	
	/**
	 * gets where the players new y coordinate is
	 * Pre: y cord must be within the layouts max y cord
	 * Post: returns the new y position
	 */
	public double newPlayerY() {
		return playerY;
	}
	
	/**
	 * gets where the players new z coordinate is
	 * Pre: y cord must be within the layouts max z cord
	 * Post: returns the new z position
	 */
	public double newPlayerZ() {
		return playerZ;
	}
	
	/**
	 * gets the players xAngle (left and right) and returns it
	 * Pre: none
	 * Post: returns angleX
	 */
	public int angleX() {
		return angleX;
	}
	
	/**
	 * gets the players yAngle (up and down) and returns it
	 * Pre: none
	 * Post: returns angleY
	 */
	public int angleY() {
		return angleY;
	}
	
	/**
	 * gets if the level has been completed or not
	 * Pre: level must be less then 4 because their are 3 levels
	 * Post: returns compteled
	 */
	public boolean isCompleted() {
		if(completed == true) { //if the level has been completed (the player is looking into an exit
			completed = false;
			return true;
		} else {
			return false;
		}
	}
	
	/**
	 * gets called every tick of the swing timer letting the player move, look and jump around, also used to teleport the player when looking at portals
	 * Pre: levelLayout must be built
	 * Post: changes the players X, Y, and Z also the xAngle and yAngle and teleports the player between portals
	 */
	public void check() {
		boolean portalSwap = false; //if the player can swap between portals
		int portalX = 0; 
		int portalY = 0; 
		int portalZ = 0; 
		int portalSide = 0; //the side of the portal
		int portalType = 0; //if the portal is the red or yellow portal
		if(movingUp) {
			if(levelLayout[(int) (playerZ - 0.9)][(int)(playerY + Math.cos(-Math.toRadians(angleX)) / 10)][(int)(playerX + Math.sin(-Math.toRadians(angleX)) / 10)].isEmpty() == true) { //when the player is moving forwards they only moving forwards if their new position is not inside a wall
				playerX += Math.sin(-Math.toRadians(angleX)) / 10; //the player moves forward
				playerY += Math.cos(-Math.toRadians(angleX)) / 10; //the extra math is to account for the angle the player is looking towards
			} else if(levelLayout[(int) (playerZ - 0.9)][(int)(playerY + Math.cos(-Math.toRadians(angleX)) / 10)][(int)(playerX + Math.sin(-Math.toRadians(angleX)) / 10)].isPortalGeneral(1) == true) { //checks if when the player moves forwards if they move into a wallblock that block contains a portal
				portalSwap = true; //the player is trying to swap portals (portalSwap is a if statement below)
				portalZ = (int) (playerZ - 0.9); //portals Z position
				portalY = (int)(playerY + Math.cos(-Math.toRadians(angleX)) / 10); //portals Y position
				portalX = (int)(playerX + Math.sin(-Math.toRadians(angleX)) / 10); //portals Z position
				portalSide = levelLayout[portalZ][portalY][portalX].getPortalSide(1); //gets the side of the portal
				portalType = 1; //the type of the portal this is known because when we checked the wallblock we checked for portal 1
			} else if(levelLayout[(int) (playerZ - 0.9)][(int)(playerY + Math.cos(-Math.toRadians(angleX)) / 10)][(int)(playerX + Math.sin(-Math.toRadians(angleX)) / 10)].isPortalGeneral(2) == true) {
				portalSwap = true; //same thing but checking for portal type 2
				portalZ = (int) (playerZ - 0.9);
				portalY = (int)(playerY + Math.cos(-Math.toRadians(angleX)) / 10);
				portalX = (int)(playerX + Math.sin(-Math.toRadians(angleX)) / 10);
				portalSide = levelLayout[portalZ][portalY][portalX].getPortalSide(2);
				portalType = 2;
			} else if(levelLayout[(int) (playerZ - 0.9)][(int)(playerY + Math.cos(-Math.toRadians(angleX)) / 10)][(int)(playerX + Math.sin(-Math.toRadians(angleX)) / 10)].isExit() == true) {
				completed = true;
			}
		}
		else if(movingDown) { //same as moving forwards but moving backwards
			if(levelLayout[(int) (playerZ - 0.9)][(int)(playerY - Math.cos(-Math.toRadians(angleX)) / 10)][(int)(playerX - Math.sin(-Math.toRadians(angleX)) / 10)].isEmpty() == true) {
				playerX -= Math.sin(-Math.toRadians(angleX)) / 10;
				playerY -= Math.cos(-Math.toRadians(angleX)) / 10;
			} else if(levelLayout[(int) (playerZ - 0.9)][(int)(playerY - Math.cos(-Math.toRadians(angleX)) / 10)][(int)(playerX - Math.sin(-Math.toRadians(angleX)) / 10)].isPortalGeneral(1) == true) {
				portalSwap = true;
				portalZ = (int) (playerZ - 0.9);
				portalY = (int)(playerY - Math.cos(-Math.toRadians(angleX)) / 10);
				portalX = (int)(playerX - Math.sin(-Math.toRadians(angleX)) / 10);
				portalSide = levelLayout[portalZ][portalY][portalX].getPortalSide(1);
				portalType = 1;
			} else if(levelLayout[(int) (playerZ - 0.9)][(int)(playerY - Math.cos(-Math.toRadians(angleX)) / 10)][(int)(playerX - Math.sin(-Math.toRadians(angleX)) / 10)].isPortalGeneral(2) == true) {
				portalSwap = true;
				portalZ = (int) (playerZ - 0.9);
				portalY = (int)(playerY - Math.cos(-Math.toRadians(angleX)) / 10);
				portalX = (int)(playerX - Math.sin(-Math.toRadians(angleX)) / 10);
				portalSide = levelLayout[portalZ][portalY][portalX].getPortalSide(2);
				portalType = 2;
			} else if(levelLayout[(int) (playerZ - 0.9)][(int)(playerY - Math.cos(-Math.toRadians(angleX)) / 10)][(int)(playerX - Math.sin(-Math.toRadians(angleX)) / 10)].isExit() == true) {
				completed = true;
			}
		}
		if(movingRight) {
			if(levelLayout[(int) (playerZ - 0.9)][(int)(playerY + Math.cos(-Math.toRadians(angleX + 90)) / 10)][(int)(playerX + Math.sin(-Math.toRadians(angleX + 90)) / 10)].isEmpty() == true) {
				playerX += Math.sin(-Math.toRadians(angleX + 90)) / 10;
				playerY += Math.cos(-Math.toRadians(angleX + 90)) / 10;
			} else if(levelLayout[(int) (playerZ - 0.9)][(int)(playerY + Math.cos(-Math.toRadians(angleX + 90)) / 10)][(int)(playerX + Math.sin(-Math.toRadians(angleX + 90)) / 10)].isPortalGeneral(1) == true) {
				portalSwap = true;
				portalZ = (int) (playerZ - 0.9);
				portalY = (int)(playerY + Math.cos(-Math.toRadians(angleX + 90)) / 10);
				portalX = (int)(playerX + Math.sin(-Math.toRadians(angleX + 90)) / 10);
				portalSide = levelLayout[portalZ][portalY][portalX].getPortalSide(1);
				portalType = 1;
			} else if(levelLayout[(int) (playerZ - 0.9)][(int)(playerY + Math.cos(-Math.toRadians(angleX + 90)) / 10)][(int)(playerX + Math.sin(-Math.toRadians(angleX + 90)) / 10)].isPortalGeneral(2) == true) {
				portalSwap = true;
				portalZ = (int) (playerZ - 0.9);
				portalY = (int)(playerY + Math.cos(-Math.toRadians(angleX + 90)) / 10);
				portalX = (int)(playerX + Math.sin(-Math.toRadians(angleX + 90)) / 10);
				portalSide = levelLayout[portalZ][portalY][portalX].getPortalSide(2);
				portalType = 2;
			} else if(levelLayout[(int) (playerZ - 0.9)][(int)(playerY + Math.cos(-Math.toRadians(angleX + 90)) / 10)][(int)(playerX + Math.sin(-Math.toRadians(angleX + 90)) / 10)].isExit() == true) {
				completed = true;
			}
		}
		else if(movingLeft) {
			if(levelLayout[(int) (playerZ - 0.9)][(int)(playerY - Math.cos(-Math.toRadians(angleX + 90)) / 10)][(int)(playerX - Math.sin(-Math.toRadians(angleX + 90)) / 10)].isEmpty() == true){
				playerX -= Math.sin(-Math.toRadians(angleX + 90)) / 10;
				playerY -= Math.cos(-Math.toRadians(angleX + 90)) / 10;
			} else if(levelLayout[(int) (playerZ - 0.9)][(int)(playerY - Math.cos(-Math.toRadians(angleX + 90)) / 10)][(int)(playerX - Math.sin(-Math.toRadians(angleX + 90)) / 10)].isPortalGeneral(1) == true) {
				portalSwap = true;
				portalZ = (int) (playerZ - 0.9);
				portalY = (int)(playerY - Math.cos(-Math.toRadians(angleX + 90)) / 10);
				portalX = (int)(playerX - Math.sin(-Math.toRadians(angleX + 90)) / 10);
				portalSide = levelLayout[portalZ][portalY][portalX].getPortalSide(1);
				portalType = 1;
			} else if(levelLayout[(int) (playerZ - 0.9)][(int)(playerY - Math.cos(-Math.toRadians(angleX + 90)) / 10)][(int)(playerX - Math.sin(-Math.toRadians(angleX + 90)) / 10)].isPortalGeneral(2) == true) {
				portalSwap = true;
				portalZ = (int) (playerZ - 0.9);
				portalY = (int)(playerY - Math.cos(-Math.toRadians(angleX + 90)) / 10);
				portalX = (int)(playerX - Math.sin(-Math.toRadians(angleX + 90)) / 10);
				portalSide = levelLayout[portalZ][portalY][portalX].getPortalSide(2);
				portalType = 2;
			} else if(levelLayout[(int) (playerZ - 0.9)][(int)(playerY - Math.cos(-Math.toRadians(angleX + 90)) / 10)][(int)(playerX - Math.sin(-Math.toRadians(angleX + 90)) / 10)].isExit() == true) {
				completed = true;
			}
		}
		boolean teleport = false; //checks if the player will teleport or not
		if(portalSwap == true) {
			//checks if the player looking towards the same side of the wallblock as the side the portal is on
			//if the player is looking at a wallblock with a portal but not the same side then the player should not teleport
			if(portalSide == 1) {
				if((int) playerX == portalX && (int) playerY == portalY) {
					teleport = true;
				}
			} if(portalSide == 2) {
				if(playerY < portalY && (int) playerZ == portalZ) {
					teleport = true;
				}
			} if(portalSide == 3) {
				if(playerX < portalX && (int) playerZ == portalZ) {
					teleport = true;
				}
			} if(portalSide == 4) {
				if(playerX > portalX && (int) playerZ == portalZ) {
					teleport = true;
				}
			} if(portalSide == 5) {
				if(playerY > portalY && (int) playerZ == portalZ) {
					teleport = true;
				}
			} else if(portalSide == 6) {
				if((int) playerY == portalY && (int) playerX == portalX) {
					teleport = true;
				}
			}
		}
		if(teleport) {
			if(map.portalExist() == true) {
				int exitPortalSide = 0;
				int[][] exitPortalCords;
				if(portalType == 1) {
					exitPortalCords = map.getPortalTwoLoc(); //gets the location of portal two
					exitPortalSide = levelLayout[exitPortalCords[0][2]][exitPortalCords[0][1]][exitPortalCords[0][0]].getPortalSide(2); //gets the cords of portal 2's wallblock
				} else {
					exitPortalCords = map.getPortalOneLoc(); //gets the location of portal one
					exitPortalSide = levelLayout[exitPortalCords[0][2]][exitPortalCords[0][1]][exitPortalCords[0][0]].getPortalSide(1); //gets the cords of portal 1's wallblock
				}
				//Teleport the player to the opposite portals cords slightly effected depending on the side the portal is on 
				if(exitPortalSide == 1) {
					playerX = exitPortalCords[0][0] + 0.5;
					playerY = exitPortalCords[0][1] + 0.5;
					playerZ = exitPortalCords[0][2] - 0.5;
					
				} else if (exitPortalSide == 2) {
					playerX = exitPortalCords[0][0] + 0.5;
					playerY = exitPortalCords[0][1] - 0.5;
					playerZ = exitPortalCords[0][2] + 1;
					angleX = 181;
				} else if (exitPortalSide == 3) {
					playerX = exitPortalCords[0][0] - 0.5;
					playerY = exitPortalCords[0][1] + 0.5;
					playerZ = exitPortalCords[0][2] + 1;
					angleX = 91;
				} else if (exitPortalSide == 4) {
					playerX = exitPortalCords[0][0] + 1.5;
					playerY = exitPortalCords[0][1] + 0.5;
					playerZ = exitPortalCords[0][2] + 1;
					angleX = 271;
				} else if (exitPortalSide == 5) {
					playerX = exitPortalCords[0][0] + 0.5;
					playerY = exitPortalCords[0][1] + 1.5;
					playerZ = exitPortalCords[0][2] + 1;
					angleX = 1;
				} else if (exitPortalSide == 6) {
					playerX = exitPortalCords[0][0] + 0.5;
					playerY = exitPortalCords[0][1] + 0.5;
					playerZ = exitPortalCords[0][2] + 2;
				}
			}
		}
		
		if(lookingLeft) {
			angleX -= 2;
		}
		else if(lookingRight) {
			angleX += 2;
		}
		if(lookingUp) {
			if(angleY != 40) {
				angleY += 1;
			}
		}
		else if(lookingDown) {
			if(angleY != -40) {
				angleY -= 1;
			}
		}
		if(jumping) {
			if (up == false && levelLayout[(int)(playerZ - increase - 1)][(int)playerY][(int)playerX].isEmpty() == false) { //checks to make sure when the player is jumping the block above the player is not a wall stopping the player from jumping
				up = true; //the player is now moving up
				increase = 0.2;
			}
		}
		if (up) {
			if(increase < 0.01 && increase > - 0.01) { //until increase is decreased to 0 the player will continue to increase in height
				up = false;
			} else if(levelLayout[(int) playerZ + 1][(int) playerY][(int) playerX].isEmpty() == false){ //the player will fall until it hits a wall under it
				up = false;
				increase = 0; //when the player hits the ground its increase speed is 0 and the players height is constant
			} else {
				increase -= 0.01; //decreases the players increase as their height increases
				playerZ += increase;
			}
		} else {
			if(levelLayout[(int)(playerZ - increase - 1)][(int)playerY][(int)playerX].isEmpty() == false) {
				increase = 0;
			} else {
				increase += 0.01; //increases the speed the player falls the longer they fall
				playerZ -= increase;
			}
		}
		if(angleX == -1) {
			angleX = 359;
		} else if(angleX == 361) {
			angleX = 1;
		}
		
	}
	
	/**
	 * tells the player that their moving left
	 * Pre: none
	 * Post: sets movingLeft to true if the A key is pressed
	 */
	public boolean setMovingLeft(boolean bool){
		return movingLeft = bool;
	}
	
	/**
	 * tells the player that their moving right
	 * Pre: none
	 * Post: sets movingRight to true if the D key is pressed
	 */
	public boolean setMovingRight(boolean bool){
		return movingRight = bool;
	}
	
	/**
	 * tells the player that their moving up
	 * Pre: none
	 * Post: sets movingUp to true if the W key is pressed
	 */
	public boolean setMovingUp(boolean bool){
		return movingUp = bool;
	}
	
	/**
	 * tells the player that their moving down
	 * Pre: none
	 * Post: sets movingDown to true if the S key is pressed
	 */
	public boolean setMovingDown(boolean bool){
		return movingDown = bool;
	} 
	
	/**
	 * tells the player that their looking left
	 * Pre: none
	 * Post: sets lookingLeft to true if the J key is pressed
	 */
	public boolean setLookingLeft(boolean bool){
		return lookingLeft = bool;
	}
	
	/**
	 * tells the player that their looking right
	 * Pre: none
	 * Post: sets lookingRight to true if the L key is pressed
	 */
	public boolean setLookingRight(boolean bool){
		return lookingRight = bool;
	}
	
	/**
	 * tells the player that their looking up
	 * Pre: none
	 * Post: sets lookingUp to true if the I key is pressed
	 */
	public boolean setLookingUp(boolean bool){
		return lookingUp = bool;
	}
	
	/**
	 * tells the player that their looking down
	 * Pre: none
	 * Post: sets lookingDown to true if the K key is pressed
	 */
	public boolean setLookingDown(boolean bool){
		return lookingDown = bool;
	}
	
	/**
	 * tells the player that their jumping
	 * Pre: none
	 * Post: sets jumping to true if the C key is pressed
	 */
	public boolean setJumping(boolean bool) {
		return jumping = bool;
	}
}
