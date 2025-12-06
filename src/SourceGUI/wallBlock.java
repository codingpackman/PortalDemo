package SourceGUI;

public class wallBlock {
	
	private int xCord; //the blocks X position
	private int yCord; //the blocks Y position
	private int zCord; //the blocks Z position
	private int numOpenSides; //the number of open sides this wallblock has
	private boolean empty; //if this wallblock is a wall ro empty
	private boolean isPortal1; //if this wallblock is a red portal one
	private boolean isPortal2; //if this wallblock is a yellow portal two
	private int portalSide; //the side of the portal
	private boolean isExit; //if this wallblock is a level exit
	
	private int[] isSideOpen = new int[6]; //which sides are the open sides
	
	/**
	 * Initializes the wallblock that is a wall
	 * @param x the x value of the wallblock
	 * @param y the y value of the wallblock
	 * @param z the z value of the wallblock
	 */
	public wallBlock(int x, int y, int z) {
		xCord = x;
		yCord = y;
		zCord = z;
		numOpenSides = 0;
		for(int i = 0; i < isSideOpen.length; i++) {
			isSideOpen[i] = 0;
		}
		empty = false;
		isPortal1 = false;
		isPortal2 = false;
		portalSide = 0;
		
		isExit = false;
	}
	
	/**
	 * Initializes an empty wallblock
	 * @param emp override parameter for empty wallblocks
	 */
	public wallBlock(boolean emp) {
		empty = true;
	}
	
	/**
	 * gets is this wallblock is empty or is a wall
	 * Pre: none
	 * Post: returns true if the wallblock is empty and not a wall
	 */
	public boolean isEmpty() {
		return empty;
	}
	
	/**
	 * set this wallblock as a level exit
	 * Pre: none
	 * Post: sets isExit to true
	 */
	public void setExit() {
		isExit = true;
	}
	
	/**
	 * gets if this wallblock is an exit
	 * Pre: none
	 * Post: returns true if this wallblock is an exit
	 */
	public boolean isExit() {
		return isExit;
	}
	
	/**
	 * gets if this wallblock is the specified portal (type 1 == red portal, type 2 == yellow portal)
	 * Pre: none
	 * Post: returns true if this wallblock is the portal of the specified type
	 */
	public boolean isPortalGeneral(int type) {
		if(type == 1) {
			if(isPortal1) {
				return true;
			}
		}else if(type == 2) {
			if(isPortal2) {
				return true;
			}
		}
		return false;
	}
	
	/**
	 * get this side of the portal for the specified type
	 * Pre: this wallblock should have a portal
	 * Post: returns the side of the portal
	 */
	public int getPortalSide(int type) {
		return portalSide;
	}
	
	/**
	 * checks if the specified side has a portal of the specified type
	 * Pre: wallblock should have a portal
	 * Post: returns true if the specified side has a portal
	 */
	public boolean isPortal(int type, int side) {
		if(type == 1) {
			if(isPortal1) {
				if(portalSide == side) {
					return true;
				}
			}
			return false;
		} else {
			if(isPortal2) {
				if(portalSide == side) {
					return true;
				}
			}
			return false;
		}
	}
	
	/**
	 * sets portal at the specified side
	 * Pre: should not be a portal
	 * Post: sets isPortal to true
	 */
	public void setPortal(int portSide, int type) {
		if(type == 1) {
			isPortal1 = true;
		} else {
			isPortal2 = true;
		}
		portalSide = portSide;
	}
	
	/**
	 * removes the portal of the specified type from this wallblock
	 * Pre: should have a portal
	 * Post: sets isPortal to false
	 */
	public void removePortal(int type) {
		if(type == 1) {
			isPortal1 = false;
		} else if(type == 2) {
			isPortal2 = false;
		}
	}
	
	/**
	 * sets the specified side of the wallblock to an open side
	 * Pre: an open side should not be set to a side connecting to a wall, should not add the same side multiple times
	 * Post: adds the specified side to an array of open sides
	 */
	public void setOpenSide(int openSide) {
		isSideOpen[numOpenSides] = openSide;
		numOpenSides += 1;
	}
	
	/**
	 * gets the number of open sides in the wallblock
	 * Pre: numOpenSides should not be greater than 6 because a cube only has 6 sides
	 * Post: returns the number of open sides
	 */
	public int getNumOpenSides() {
		return numOpenSides;
	}
	
	/**
	 * gets the array of the open sides
	 * Pre: must be 6 or less unique open sides
	 * Post: returns the open sides
	 */
	public int[] getOpenSides() {
		int[] openSides = new int[6];
		for(int i = 0; i < isSideOpen.length; i++) {
			openSides[i] = isSideOpen[i];
		}
		return openSides;
	}
	
	/**
	 * gets the xCords of the four corners of the specified side
	 * Pre: side should be an open side
	 * Post: returns the xCord of the four corners
	 */
	public int[] getSideXVertexCords(int side) {
		int[] vertexX = new int[4];
		switch (side) {
			case 1: //bottom of Cube
				vertexX[0] = xCord; //top left corner
				vertexX[1] = xCord + 1; //top right corner
				vertexX[2] = xCord; //bottom left corner
				vertexX[3] = xCord + 1; //bottom right corner
				break;
			case 2: //front right
				vertexX[0] = xCord; //top left corner
				vertexX[1] = xCord + 1; //top right corner
				vertexX[2] = xCord; //bottom left corner
				vertexX[3] = xCord + 1; //bottom right corner
				break;
			case 3: //front left
				vertexX[0] = xCord; //top left corner
				vertexX[1] = xCord; //top right corner
				vertexX[2] = xCord; //bottom left corner
				vertexX[3] = xCord; //bottom right corner
				break;
			case 4: //back right
				vertexX[0] = xCord + 1; //top left corner
				vertexX[1] = xCord + 1; //top right corner
				vertexX[2] = xCord + 1; //bottom left corner
				vertexX[3] = xCord + 1; //bottom right corner
				break;
			case 5: //back left
				vertexX[0] = xCord; //top left corner
				vertexX[1] = xCord + 1; //top right corner
				vertexX[2] = xCord; //bottom left corner
				vertexX[3] = xCord + 1; //bottom right corner
				break;
			case 6: //top of cube
				vertexX[0] = xCord; //top left corner
				vertexX[1] = xCord + 1; //top right corner
				vertexX[2] = xCord; //bottom left corner
				vertexX[3] = xCord + 1; //bottom right corner
				break;
		}
		return vertexX;
	}
	
	/**
	 * gets the yCords of the four corners of the specified side
	 * Pre: side should be an open side
	 * Post: returns the yCord of the four corners
	 */
	public int[] getSideYVertexCords(int side) {
		int[] vertexY = new int[4];
		switch (side) {
			case 1: //bottom of Cube
				vertexY[0] = yCord + 1; //top left corner
				vertexY[1] = yCord + 1; //top right corner
				vertexY[2] = yCord; //bottom left corner
				vertexY[3] = yCord; //bottom right corner
				break;
			case 2: //front right
				vertexY[0] = yCord; //top left corner
				vertexY[1] = yCord; //top right corner
				vertexY[2] = yCord; //bottom left corner
				vertexY[3] = yCord; //bottom right corner
				break;
			case 3: //front left
				vertexY[0] = yCord + 1; //top left corner
				vertexY[1] = yCord; //top right corner
				vertexY[2] = yCord + 1; //bottom left corner
				vertexY[3] = yCord; //bottom right corner
				break;
			case 4: //back right
				vertexY[0] = yCord + 1; //top left corner
				vertexY[1] = yCord; //top right corner
				vertexY[2] = yCord + 1; //bottom left corner
				vertexY[3] = yCord; //bottom right corner
				break;
			case 5: //back left
				vertexY[0] = yCord + 1; //top left corner
				vertexY[1] = yCord + 1; //top right corner
				vertexY[2] = yCord + 1; //bottom left corner
				vertexY[3] = yCord + 1; //bottom right corner
				break;
			case 6: //top of cube
				vertexY[0] = yCord + 1; //top left corner
				vertexY[1] = yCord + 1; //top right corner
				vertexY[2] = yCord; //bottom left corner
				vertexY[3] = yCord; //bottom right corner
				break;
		}
		return vertexY;
	}
	
	/**
	 * gets the zCords of the four corners of the specified side
	 * Pre: side should be an open side
	 * Post: returns the zCord of the four corners
	 */
	public int[] getSideZVertexCords(int side) {
		int[] vertexZ = new int[4];
		switch (side) {
			case 1: //bottom of Cube
				vertexZ[0] = zCord; //top left corner
				vertexZ[1] = zCord; //top right corner
				vertexZ[2] = zCord; //bottom left corner
				vertexZ[3] = zCord; //bottom right corner
				break;
			case 2: //front right
				vertexZ[0] = zCord + 1; //top left corner
				vertexZ[1] = zCord + 1; //top right corner
				vertexZ[2] = zCord; //bottom left corner
				vertexZ[3] = zCord; //bottom right corner
				break;
			case 3: //front left
				vertexZ[0] = zCord + 1; //top left corner
				vertexZ[1] = zCord + 1; //top right corner
				vertexZ[2] = zCord; //bottom left corner
				vertexZ[3] = zCord; //bottom right corner
				break;
			case 4: //back right
				vertexZ[0] = zCord + 1; //top left corner
				vertexZ[1] = zCord + 1; //top right corner
				vertexZ[2] = zCord; //bottom left corner
				vertexZ[3] = zCord; //bottom right corner
				break;
			case 5: //back left
				vertexZ[0] = zCord + 1; //top left corner
				vertexZ[1] = zCord + 1; //top right corner
				vertexZ[2] = zCord; //bottom left corner
				vertexZ[3] = zCord; //bottom right corner
				break;
			case 6: //top of cube
				vertexZ[0] = zCord + 1; //top left corner
				vertexZ[1] = zCord + 1; //top right corner
				vertexZ[2] = zCord + 1; //bottom left corner
				vertexZ[3] = zCord + 1; //bottom right corner
				break;
		}
		return vertexZ;
	}
}
