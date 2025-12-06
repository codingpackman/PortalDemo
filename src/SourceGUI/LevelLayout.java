package SourceGUI;

public class LevelLayout {
	
	private int level;
	private wallBlock[][][] levelLayout;
	private int layoutX;
	private int layoutY;
	private int layoutZ;
	
	/**
	 * initializes the level number
	 * @param levelNum the current level
	 */
	public LevelLayout(int levelNum) {
		level = levelNum;
	}
	
	/**
	 * Fills the 3D layout array setting all blocks in the array to a wall or empty
	 * Pre: level must be 0, 1, 2 or 3
	 * Post: levelLayout gets filled depending on the level
	 */
	public void buildLayout() { 
		if(level == 0) { //creates the layout for level 0
			layoutX = 10; //sets the x size of the level to 10 cubes long
			layoutY = 10; //sets the y size of the level to 10 cubes long
			layoutZ = 10; //sets the z size of the level to 10 cubes long
			levelLayout = new wallBlock[layoutZ][layoutY][layoutX]; //creates a new 3D array of wallblocks to the size of the layout
			for(int i = 0; i < layoutZ; i++) { //checks every index in the 3D array
				for(int g = 0; g < layoutY; g++) {
					for(int h = 0; h < layoutX; h++) {
						if(h > 5 && i == 3) { //creates a ledge of wallblocks at a Z level of 3 and an X level anywhere greater than 5 (If you look at the first level you will see this ledge)
							levelLayout[i][g][h] = new wallBlock(h, g, i); //creates the new wallblock at the specified cords	
						}
						
						else if(i == 0 || g == 0|| h == 0) { //if the x, y or z is 0 then it's the side of the layout and a wallblock will be created so the player can't go out of bounds
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						} else if(i == layoutZ - 1 || g == layoutY - 1 || h == layoutX - 1) { //edge of layout creates wallblock to stop player from going out of bounds
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						} else { 
							levelLayout[i][g][h] = new wallBlock(false); //if a wallblock is not placed a new wallblock is creates with the parameter false making it an empty wallblock or air
						}
						
						if(i == 4 && g == 2 && h == 9) { //sets the specified wall block as an exit block
							levelLayout[i][g][h].setExit();
						} else if (i == 5 && g == 2 && h == 9) { //sets the block above as an exit so the exit is two blocks tall
							levelLayout[i][g][h].setExit();
						}
					}
				}
			}
		}
		else if(level == 1) { //some concept as level 0 just will more blocks generated
			layoutX = 12;
			layoutY = 12;
			layoutZ = 12;
			levelLayout = new wallBlock[layoutZ][layoutY][layoutX];
			for(int i = 0; i < layoutZ; i++) {
				for(int g = 0; g < layoutY; g++) {
					for(int h = 0; h < layoutX; h++) {
						if(i == 1 && g == 4 && h == 4) { //creates a single wallblock at these cord
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						} else if(i == 4 && g == 5 && h == 4) {
								levelLayout[i][g][h] = new wallBlock(h, g, i);
						} else if(i == 4 && g == 5 && h == 6) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						} else if(i == 4 && g == 5 && h == 7) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						} else if(i == 3 && g == 5 && h == 4) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						} else if(i == 2 && g == 5 && h == 4) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						} else if(i == 1 && g == 6 && h == 4) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						} else if(i == 1 && g == 5 && h == 4) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						} else if(i == 1 && g == 10 && h == 6) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						} else if(i == 1 && g == 9 && h == 8) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						} else if(i == 2 && g == 9 && h == 8) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						} else if(i == 1 && g == 6 && h == 5) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						} else if(i == 1 && g == 8 && h == 8) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						} else if(i == 2 && g == 8 && h == 8) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						} else if(i == 3 && g == 8 && h == 8) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						}
						else if(i == 4 && h > 8) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						}
						else if(i == 4 && h < 3 && g == 5) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						}
						else if(h == 9 && g == 2) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						}
						
						
						else if(i == 0 || g == 0|| h == 0) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						} else if(i == layoutZ - 1 || g == layoutY - 1 || h == layoutX - 1) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						} else {
							levelLayout[i][g][h] = new wallBlock(false);
						}
						if(i == 5 && g == 5 && h == 0) {
							levelLayout[i][g][h].setExit();
						} else if (i == 6 && g == 5 && h == 0) {
							levelLayout[i][g][h].setExit();
						}
					}
				}
			}
		}else if(level == 2) {
			layoutX = 10;
			layoutY = 10;
			layoutZ = 20;
			levelLayout = new wallBlock[layoutZ][layoutY][layoutX];
			for(int i = 0; i < layoutZ; i++) {
				for(int g = 0; g < layoutY; g++) {
					for(int h = 0; h < layoutX; h++) {
						if(i == 4 && g > 1 && g < 5) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						} else if(i == 1 && g > 6) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						} else if(i == 1 && h > 6) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						} else if(i == 8 && h < 7 && h > 4) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						} else if(i == 12 && g < 3) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						} else if(i == 12 && g > 6) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						} else if(i == 16 && g > 2 && g < 6 && h > 3) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						} else if(i == 16 && h > 2 && h < 6) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						}
						else if(i == 0 || g == 0|| h == 0) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						} else if(i == layoutZ - 1 || g == layoutY - 1 || h == layoutX - 1) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						} else {
							levelLayout[i][g][h] = new wallBlock(false);
						}
						
						if(i == 17 && g == 4 && h == 9) {
							levelLayout[i][g][h].setExit();
						} else if (i == 18 && g == 4 && h == 9) {
							levelLayout[i][g][h].setExit();
						}
					}
				}
			}
			
			} else if(level == 3) {
			layoutX = 12;
			layoutY = 12;
			layoutZ = 25;
			levelLayout = new wallBlock[layoutZ][layoutY][layoutX];
			for(int i = 0; i < layoutZ; i++) {
				for(int g = 0; g < layoutY; g++) {
					for(int h = 0; h < layoutX; h++) {
						if(g == 7 && h == 5) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						} else if(i == 5 && h > 8) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						} else if(i == 1 && h == 4 && g > 5) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						} else if(i == 1 && g == 6) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						} else if(i == 5 && g == 8) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						} else if(i == 5 && g > 8 && h == 6) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						} else if(i == 10 && h < 4) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						} else if(i == 8 && g == 7 && h > 4) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						} else if(i == 11 && h == 9) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						} else if(i == 10 && g == 3) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						} else if(h == 8 && g == 3) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						} else if(i == 3 && g == 3 && h > 4 && h < 8) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						} else if(i == 3 && g < 3 && h == 5) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						} else if(i == 20 && h > 8) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						} else if(i == 19 && h == 3) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						} else if(i == 19 && h == 4 && g == 7) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						} else if(i == 7 && h == 5 && g < 7) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						} else if(i == 12 && h == 5 && g > 7) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						} else if(i == 13 && h < 9 && h > 4 && g == 4) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						} else if(i == 13 && h == 5 && g > 3 && g < 7) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						} else if(i == 16 && h == 9) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						} else if(i == 16 && g == 9) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						} else if(i == 20 && h == 6) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						}
						
						else if(i == 0 || g == 0|| h == 0) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						} else if(i == layoutZ - 1 || g == layoutY - 1 || h == layoutX - 1) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						} else {
							levelLayout[i][g][h] = new wallBlock(false);
						}
						if(i == 21 && g == 6 && h == 11) {
							levelLayout[i][g][h].setExit();
						} else if (i == 22 && g == 6 && h == 11) {
							levelLayout[i][g][h].setExit();
						}
					}
				}
			}
		} else if(level == 4) {
			layoutX = 20;
			layoutY = 20;
			layoutZ = 20;
			levelLayout = new wallBlock[layoutZ][layoutY][layoutX];
			for(int i = 0; i < layoutZ; i++) {
				for(int g = 0; g < layoutY; g++) {
					for(int h = 0; h < layoutX; h++) {
						if(i == 4 && h > 15) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						} else if(i == 8 && h < 5) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						} else if(i == 9 && g > 17) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						} else if(i == 13 && h > 15) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						}  else if(h == 11 && g == 11) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						} else if(i == 15 && g == 5) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						} else if(i == 14 && h == 12) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						} else if(i == 7 && h == 11) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						} else if(i == 1 && g == 5 && h == 7) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						}
						
						
						
						else if(i == 0 || g == 0|| h == 0) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						} else if(i == layoutZ - 1 || g == layoutY - 1 || h == layoutX - 1) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						} else {
							levelLayout[i][g][h] = new wallBlock(false);
						}
						if(i == 16 && g == 5 && h == 19) {
							levelLayout[i][g][h].setExit();
						} else if (i == 17 && g == 5 && h == 19) {
							levelLayout[i][g][h].setExit();
						}
					}
				}
			}
		} else if(level == 5) {
			layoutX = 25;
			layoutY = 25;
			layoutZ = 15;
			levelLayout = new wallBlock[layoutZ][layoutY][layoutX];
			for(int i = 0; i < layoutZ; i++) {
				for(int g = 0; g < layoutY; g++) {
					for(int h = 0; h < layoutX; h++) {
						if(g > 7 && g < 15 && h == 8 && i < 10) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						} else if(i == 10 && h > 6 && h < 10) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						} else if (g == 11 && h < 7) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						} else if (g == 11 && h == 7 && i < 10) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						} else if (g < 11 && g > 8 && h < 8 && i == 3) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						} else if (h == 7 && i > 10 && i < 14) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						} else if (h == 3 && g < 11 && i == 5) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						} else if (g == 3 && h < 8 && i == 8) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						} else if(g < 8 && h == 8 && i < 9) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						}else if(g == 10 && h > 7 && i < 12) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						} else if(g == 10 && h > 7 && i > 12) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						} else if(g < 10 && g > 7 && h > 7 && i == 10) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						} else if(g < 11 && h == 20 && i == 5) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						}  else if(g == 6 && h == 20) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						}  else if(g == 7 && h == 15) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						}  else if(g == 6 && h > 8 && i == 6) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						}  else if(g == 3 && h == 12) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						}  else if(g < 11 && h == 12 && i == 3) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						}  else if(g == 3 && h > 12 && i == 8) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						}  else if(g > 21 && h > 9 && i == 10) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						}  else if(g > 14 && h == 8 && i < 3) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						}  else if(g > 14 && h == 8 && i < 10 && i > 3) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						}  else if(g > 13 && h > 8 && i == 5) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						}  else if(g > 10 && h > 8 && h < 15 && i == 5) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						}  else if(g > 10 && h > 18 && i == 5) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						}  else if(g == 12 && h == 14) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						}  else if(g == 14 && h == 14) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						}  else if(g == 12 && h == 19) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						}  else if(g == 14 && h == 19) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						}  else if(g == 10 && h > 11 && i == 12) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						}  else if(g == 15 && h == 16) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						}   else if(g == 15 && h == 17) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						}   else if(g == 15 && h > 8 && i == 7) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						}   else if(g > 10 && h == 19 && i == 6) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						}   else if(g > 10 && h == 14 && i == 8) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						}   else if(g == 19 && h == 20) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						}   else if(g == 21 && h == 12) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						}   else if(g == 17 && h == 22) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						}   else if(g > 10 && h == 12 && i == 6) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						}   else if(g == 21 && h > 8 && i == 6) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						}   else if(g == 19 && h > 8 && i == 9) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						}   else if(g == 19 && h == 4) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						}   else if(g < 19 && g > 10 && h == 4 && i == 3) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						}   else if(g == 15 && h < 4 && i == 3) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						}   else if(g == 19 && h < 4 && i == 4) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						}   else if(g == 19 && h > 4 && h < 7 && i == 1) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						}   else if(g > 19  && g < 22 && h == 4 && i == 6) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						}   else if(g == 21 && h > 4 && h < 8 && i == 6) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						}   else if(g > 11 && h == 4 && i == 10) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						}   else if(g == 20 && h < 7 && i == 10) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						}
						
						
						else if(i == 0 || g == 0|| h == 0) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						} else if(i == layoutZ - 1 || g == layoutY - 1 || h == layoutX - 1) {
							levelLayout[i][g][h] = new wallBlock(h, g, i);
						} else {
							levelLayout[i][g][h] = new wallBlock(false);
						}
						if(i == 11 && g == 24 && h == 4) {
							levelLayout[i][g][h].setExit();
						} else if (i == 12 && g == 24 && h == 4) {
							levelLayout[i][g][h].setExit();
						}
					}
				}
			}
		}
	}
	
	/**
	 * gets the levelLayout array and returns it
	 * Pre: buildLayout must already have been called
	 * Post: returns levelLayout
	 */
	public wallBlock[][][] getLevelLayout(){
		return levelLayout;
	}
	
	/**
	 * gets the X axis length of the layout
	 * Pre: buildLayout must already have been called
	 * Post: returns layoutX
	 */
	public int getLayoutX() {
		return layoutX;
	}
	
	/**
	 * gets the Y axis length of the layout
	 * Pre: buildLayout must already have been called
	 * Post: returns layoutY
	 */
	public int getLayoutY() {
		return layoutY;
	}
	
	/**
	 * gets the Z axis length of the layout
	 * Pre: buildLayout must already have been called
	 * Post: returns layoutZ
	 */
	public int getLayoutZ() {
		return layoutZ;
	}
}
