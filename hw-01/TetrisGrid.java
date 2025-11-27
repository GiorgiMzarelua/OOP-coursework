//
// TetrisGrid encapsulates a tetris board and has
// a clearRows() capability.

public class TetrisGrid {

	/**
	 * Constructs a new instance with the given grid.
	 * Does not make a copy.
	 * @param grid
	 */
	private boolean[][] tetrisGrid;

	public TetrisGrid(boolean[][] grid) {
		this.tetrisGrid = grid;
	}


	/**
	 * Does row-clearing on the grid (see handout).
	 */
	public void clearRows() {
		boolean[][] tmp = new boolean[tetrisGrid.length][tetrisGrid[0].length];
		int row = 0;
		for (int j = 0; j < tetrisGrid[0].length; j++) {
			int helper = 0;
			for (int i = 0; i < tetrisGrid.length; i++) {
				if(tetrisGrid[i][j]){
					helper++;
				}
			}
			if(helper == tetrisGrid.length){
				row--;
			}
			else{
				for (int i = 0; i < tetrisGrid.length; i++) {
					tmp[i][row] = tetrisGrid[i][j];
				}
			}
			row++;
		}
		for(int i = 0; i < tetrisGrid.length; i++){
			for(int j = row; j < tetrisGrid[0].length; j++){
				tmp[i][j] = false;
			}
		}
		this.tetrisGrid = tmp;
	}

	/**
	 * Returns the internal 2d grid array.
	 * @return 2d grid array
	 */
	boolean[][] getGrid() {
		return tetrisGrid;
	}
}
