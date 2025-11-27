// HW1 2-d array Problems
// CharGrid encapsulates a 2-d grid of chars and supports
// a few operations on the grid.

public class CharGrid {
	private char[][] grid;

	/**
	 * Constructs a new CharGrid with the given grid.
	 * Does not make a copy.
	 * @param grid
	 */
	public CharGrid(char[][] grid) {
		this.grid = grid;
	}

	/**
	 * Returns the area for the given char in the grid. (see handout).
	 * @param ch char to look for
	 * @return area for given char
	 */
	public int charArea(char ch) {
		int minX = Integer.MAX_VALUE, minY = Integer.MAX_VALUE;
		int maxX = Integer.MIN_VALUE, maxY = Integer.MIN_VALUE;
		for (int i = 0; i < grid.length; i++) {
			for (int j = 0; j < grid[i].length; j++) {
				if (grid[i][j] == ch) {
					minX = Math.min(minX, i);
					minY = Math.min(minY, j);
					maxX = Math.max(maxX, i);
					maxY = Math.max(maxY, j);
				}
			}
		}
		if(minX == Integer.MAX_VALUE) {
			return 0;
		}
		return (maxX - minX + 1) * (maxY - minY + 1);
	}

	/**
	 * Returns the count of '+' figures in the grid (see handout).
	 * @return number of + in grid
	 */
	public int countPlus() {
		if(grid == null || grid.length < 5 || grid[0].length < 5) {
			return 0;
		}
		int rows = grid.length, cols = grid[0].length;
		int count = 0;
		for (int i = 2; i < rows - 2; i++) {
			for (int j = 2; j < cols - 2; j++) {
				char center = grid[i][j];
				int left = helper(i, j, center, 0, -1);
				int right = helper(i, j, center, 0, 1);
				int up = helper(i, j, center, -1, 0);
				int down = helper(i, j, center, 1, 0);
				if (left >= 3 && right >= 3 && up >= 3 && down >= 3) {
					count++;
				}
			}
		}
		return count;
	}

	private int helper(int row, int col, char ch, int difRow, int difCol) {
		int result = 0;
		while(row >= 0 && col >= 0 && row < grid.length && col < grid[0].length && grid[row][col] == ch) {
			result++;
			row += difRow;
			col += difCol;
		}
		return result;
	}

}
