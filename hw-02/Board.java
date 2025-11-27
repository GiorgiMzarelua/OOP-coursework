import java.util.ArrayList;

/**
 CS108 Tetris Board.
 Represents a Tetris board -- essentially a 2-d grid
 of booleans. Supports tetris pieces and row clearing.
 Has an "undo" feature that allows clients to add and remove pieces efficiently.
 Does not do any drawing or have any idea of pixels. Instead,
 just represents the abstract 2-d board.
 */
public class Board {
	private int width;
	private int height;
	private boolean[][] grid;
	private boolean DEBUG = true;
	boolean committed;

	private boolean[][] backupGrid;
	private int[] widths;
	private int[] backupWidths;
	private int[] heights;
	private int[] backupHeights;
	private int maxHeight;
	private int backupMaxHeight;

	/**
	 Creates an empty board of the given width and height
	 measured in blocks.
	 */
	public Board(int width, int height) {
		this.width = width;
		this.height = height;
		grid = new boolean[width][height];
		committed = true;

		backupGrid = new boolean[width][height];
		backupWidths = new int[height];
		backupHeights = new int[width];
		heights = new int[width];
		widths = new int[height];
		maxHeight = 0;
		backupMaxHeight = 0;
		for (int i = 0; i < width; i++) {
			for (int j = 0; j < height; j++) {
				grid[i][j] = false;
				backupGrid[i][j] = false;
			}
		}
	}

	/**
	 Returns the width of the board in blocks.
	 */
	public int getWidth() {
		return width;
	}

	/**
	 Returns the height of the board in blocks.
	 */
	public int getHeight() {
		return height;
	}

	/**
	 Returns the max column height present in the board.
	 For an empty board this is 0.
	 */
	public int getMaxHeight() {
		return maxHeight;
	}

	/**
	 Checks the board for internal consistency -- used
	 for debugging.
	 */
	public void sanityCheck() {
		if (DEBUG == false) return;
		for (int j = 0; j < height; j++) {
			int counter = 0;
			for (int i = 0; i < width; i++) {
				if (grid[i][j] == true) counter++;
			}
			if (counter != widths[j]) {
				throw new RuntimeException("Width mismatch at row " + j + ": expected " + counter + ", got " + widths[j]);
			}
		}
		for (int i = 0; i < width; i++) {
			int counter = 0;
			for (int j = height - 1; j >= 0; j--) {
				if (grid[i][j] == true) {
					counter = j + 1;
					break;
				}
			}
			if (heights[i] != counter) {
				throw new RuntimeException("Height mismatch at column " + i + ": expected " + counter + ", got " + heights[i]);
			}
		}
		int helper = 0;
		for (int i = 0; i < heights.length; i++) {
			helper = Math.max(helper, heights[i]);
		}
		if (helper != maxHeight) {
			throw new RuntimeException("Max height mismatch: expected " + helper + ", got " + maxHeight);
		}
	}

	/**
	 Given a piece and an x, returns the y
	 value where the piece would come to rest
	 if it were dropped straight down at that x.
	 */
	public int dropHeight(Piece piece, int x) {
		int[] skirt = piece.getSkirt();
		int curHeight = 0;
		for (int i = 0; i < piece.getWidth(); i++) {
			if (x + i >= width) continue;
			curHeight = Math.max(curHeight, heights[x + i] - skirt[i]);
		}
		return curHeight;
	}

	/**
	 Returns the height of the given column --
	 i.e. the y value of the highest block + 1.
	 The height is 0 if the column contains no blocks.
	 */
	public int getColumnHeight(int x) {
		return heights[x];
	}

	/**
	 Returns the number of filled blocks in
	 the given row.
	 */
	public int getRowWidth(int y) {
		return widths[y];
	}

	/**
	 Returns true if the given block is filled in the board.
	 Blocks outside of the valid width/height area
	 always return true.
	 */
	public boolean getGrid(int x, int y) {
		if (x < 0 || y < 0 || x >= width || y >= height) return true;
		return grid[x][y];
	}

	public static final int PLACE_OK = 0;
	public static final int PLACE_ROW_FILLED = 1;
	public static final int PLACE_OUT_BOUNDS = 2;
	public static final int PLACE_BAD = 3;

	/**
	 Attempts to add the body of a piece to the board.
	 Copies the piece blocks into the board grid.
	 Returns PLACE_OK for a regular placement, or PLACE_ROW_FILLED
	 for a regular placement that causes at least one row to be filled.
	 */
	public int place(Piece piece, int x, int y) {
		if (!committed) throw new RuntimeException("place commit problem");
		if (committed == true) {
			for (int i = 0; i < heights.length; i++) {
				backupHeights[i] = heights[i];
			}
			for (int i = 0; i < widths.length; i++) {
				backupWidths[i] = widths[i];
			}
			backupMaxHeight = maxHeight;
			for (int i = 0; i < grid.length; i++) {
				for (int j = 0; j < grid[i].length; j++) {
					backupGrid[i][j] = grid[i][j];
				}
			}
		}
		int result = PLACE_OK;
		TPoint[] body = piece.getBody();
		for (int i = 0; i < body.length; i++) {
			int newX = x + body[i].x;
			int newY = y + body[i].y;
			if (newX < 0 || newY < 0 || newX >= width || newY >= height) return PLACE_OUT_BOUNDS;
			if (grid[newX][newY] == true) return PLACE_BAD;
		}
		boolean filled = false;
		for (int i = 0; i < body.length; i++) {
			int newX = x + body[i].x;
			int newY = y + body[i].y;
			grid[newX][newY] = true;
			widths[newY]++;
			if (widths[newY] == width) {
				filled = true;
			}
			heights[newX] = Math.max(heights[newX], newY + 1);
		}
		maxHeight = 0;
		for (int h : heights) {
			maxHeight = Math.max(maxHeight, h);
		}

		committed = false;
		if (filled == true) {
			result = PLACE_ROW_FILLED;
		}
		if (result == PLACE_ROW_FILLED || result == PLACE_OK) {
			sanityCheck();
		}
		return result;
	}

	/**
	 Deletes rows that are filled all the way across, moving
	 things above down. Returns the number of rows cleared.
	 */
	public int clearRows() {
		if (committed == true) {
			for (int i = 0; i < heights.length; i++) {
				backupHeights[i] = heights[i];
			}
			for (int i = 0; i < widths.length; i++) {
				backupWidths[i] = widths[i];
			}
			backupMaxHeight = maxHeight;
			for (int i = 0; i < grid.length; i++) {
				for (int j = 0; j < grid[i].length; j++) {
					backupGrid[i][j] = grid[i][j];
				}
			}
		}
		ArrayList<Integer> tmp = new ArrayList<>();
		for (int i = 0; i < widths.length; i++) {
			if (widths[i] == width) {
				tmp.add(i);
			}
		}
		if (tmp.size() == 0) return 0;
		int shift = 0;
		for (int i = 0; i < height; i++) {
			if (tmp.contains(i)) {
				shift++;
			} else if (shift > 0 && i - shift >= 0) {
				for (int j = 0; j < width; j++) {
					grid[j][i - shift] = grid[j][i];
				}
				widths[i - shift] = widths[i];
			}
		}
		for (int i = height - tmp.size(); i < height; i++) {
			for (int j = 0; j < width; j++) {
				grid[j][i] = false;
			}
			widths[i] = 0;
		}
		for (int j = 0; j < width; j++) {
			heights[j] = 0;
			for (int i = height - 1; i >= 0; i--) {
				if (grid[j][i]) {
					heights[j] = i + 1;
					break;
				}
			}
		}
		maxHeight = 0;
		for (int j = 0; j < width; j++) {
			maxHeight = Math.max(maxHeight, heights[j]);
		}
		committed = false;
		sanityCheck();
		return tmp.size();
	}

	/**
	 Reverts the board to its state before up to one place
	 and one clearRows();
	 */
	public void undo() {
		if (committed == true) return;
		committed = true;
		int[] Widths = widths;
		int[] Heights = heights;
		boolean[][] Grid = grid;
		int MaxHeight = maxHeight;
		maxHeight = backupMaxHeight;
		backupMaxHeight = MaxHeight;
		widths = backupWidths;
		backupWidths = Widths;
		heights = backupHeights;
		backupHeights = Heights;
		grid = backupGrid;
		backupGrid = Grid;
		sanityCheck();
	}

	/**
	 Puts the board in the committed state.
	 */
	public void commit() {
		committed = true;
	}

	/**
	 Renders the board state as a big String, suitable for printing.
	 */
	public String toString() {
		StringBuilder buff = new StringBuilder();
		for (int y = height-1; y>=0; y--) {
			buff.append('|');
			for (int x=0; x<width; x++) {
				if (getGrid(x,y)) buff.append('+');
				else buff.append(' ');
			}
			buff.append("|\n");
		}
		for (int x=0; x<width+2; x++) buff.append('-');
		return(buff.toString());
	}
}