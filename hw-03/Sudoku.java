import java.util.*;



/*
 * Encapsulates a Sudoku grid to be solved.
 * CS108 Stanford.
 */
public class Sudoku {
	// Provided grid data for main/testing
	// The instance variable strategy is up to you.

	// Provided easy 1 6 grid
	// (can paste this text into the GUI too)
	public static final int[][] easyGrid = Sudoku.stringsToGrid(
	"1 6 4 0 0 0 0 0 2",
	"2 0 0 4 0 3 9 1 0",
	"0 0 5 0 8 0 4 0 7",
	"0 9 0 0 0 6 5 0 0",
	"5 0 0 1 0 2 0 0 8",
	"0 0 8 9 0 0 0 3 0",
	"8 0 9 0 4 0 2 0 0",
	"0 7 3 5 0 9 0 0 1",
	"4 0 0 0 0 0 6 7 9");


	// Provided medium 5 3 grid
	public static final int[][] mediumGrid = Sudoku.stringsToGrid(
	 "530070000",
	 "600195000",
	 "098000060",
	 "800060003",
	 "400803001",
	 "700020006",
	 "060000280",
	 "000419005",
	 "000080079");

	// Provided hard 3 7 grid
	// 1 solution this way, 6 solutions if the 7 is changed to 0
	public static final int[][] hardGrid = Sudoku.stringsToGrid(
	"3 0 0 0 0 0 0 8 0",
	"0 0 1 0 9 3 0 0 0",
	"0 4 0 7 8 0 0 0 3",
	"0 9 3 8 0 0 0 1 2",
	"0 0 0 0 4 0 0 0 0",
	"5 2 0 0 0 6 7 9 0",
	"6 0 0 0 2 1 0 4 0",
	"0 0 0 5 3 0 9 0 0",
	"0 3 0 0 0 0 0 5 1");


	public static final int SIZE = 9;  // size of the whole 9x9 puzzle
	public static final int PART = 3;  // size of each 3x3 part
	public static final int MAX_SOLUTIONS = 100;

	// Provided various static utility methods to
	// convert data formats to int[][] grid.

	/**
	 * Returns a 2-d grid parsed from strings, one string per row.
	 * The "..." is a Java 5 feature that essentially
	 * makes "rows" a String[] array.
	 * (provided utility)
	 * @param rows array of row strings
	 * @return grid
	 */
	public static int[][] stringsToGrid(String... rows) {
		int[][] result = new int[rows.length][];
		for (int row = 0; row<rows.length; row++) {
			result[row] = stringToInts(rows[row]);
		}
		return result;
	}


	/**
	 * Given a single string containing 81 numbers, returns a 9x9 grid.
	 * Skips all the non-numbers in the text.
	 * (provided utility)
	 * @param text string of 81 numbers
	 * @return grid
	 */
	public static int[][] textToGrid(String text) {
		int[] nums = stringToInts(text);
		if (nums.length != SIZE*SIZE) {
			throw new RuntimeException("Needed 81 numbers, but got:" + nums.length);
		}

		int[][] result = new int[SIZE][SIZE];
		int count = 0;
		for (int row = 0; row<SIZE; row++) {
			for (int col=0; col<SIZE; col++) {
				result[row][col] = nums[count];
				count++;
			}
		}
		return result;
	}


	/**
	 * Given a string containing digits, like "1 23 4",
	 * returns an int[] of those digits {1 2 3 4}.
	 * (provided utility)
	 * @param string string containing ints
	 * @return array of ints
	 */
	public static int[] stringToInts(String string) {
		int[] a = new int[string.length()];
		int found = 0;
		for (int i=0; i<string.length(); i++) {
			if (Character.isDigit(string.charAt(i))) {
				a[found] = Integer.parseInt(string.substring(i, i+1));
				found++;
			}
		}
		int[] result = new int[found];
		System.arraycopy(a, 0, result, 0, found);
		return result;
	}


	// Provided -- the deliverable main().
	// You can edit to do easier cases, but turn in
	// solving hardGrid.
	public static void main(String[] args) {
		Sudoku sudoku;
		sudoku = new Sudoku(hardGrid);

		System.out.println(sudoku); // print the raw problem
		int count = sudoku.solve();
		System.out.println("solutions:" + count);
		System.out.println("elapsed:" + sudoku.getElapsed() + "ms");
		System.out.println(sudoku.getSolutionText());
	}


	private int[][] grid;
	private String solutionText;
	private long elapsed;
	/**
	 * Sets up based on the given ints.
	 */
	public Sudoku(int[][] ints) {
        grid = new int[SIZE][SIZE];
		for (int row = 0; row < SIZE; row++) {
			for (int col = 0; col < SIZE; col++) {
				grid[row][col] = ints[row][col];
			}
		}
	}

	public Sudoku(String text) {
		grid = textToGrid(text);
	}

	@Override
	public String toString(){
		StringBuilder result = new StringBuilder();
		for (int i = 0; i < SIZE; i++) {
			for (int j = 0; j < SIZE; j++) {
				result.append(" ").append(grid[i][j]);
			}
			result.append("\n");
		}
		return result.toString();
	}


	/**
	 * Solves the puzzle, invoking the underlying recursive search.
	 */
	public int solve() {
		solutionText = null;
		long startTime = System.currentTimeMillis();
		List<Spot> emptySpots = new ArrayList<Spot>();
		for (int i = 0; i < SIZE; i++) {
			for (int j = 0; j < SIZE; j++) {
				if (grid[i][j] == 0) emptySpots.add(new Spot(i, j));
			}
		}
		Collections.sort(emptySpots, new Comparator<Spot>() {
			@Override
			public int compare(Spot s1, Spot s2) {
				int size1 = s1.getPossibleValues().size();
				int size2 = s2.getPossibleValues().size();
				return Integer.compare(size1, size2);
			}
		});
		int ans = getAns(emptySpots, 0);
		long endTime = System.currentTimeMillis();
		elapsed = endTime - startTime;
		return ans;
	}

	private int getAns(List<Spot> emptySpots, int index) {
		if(index == emptySpots.size()) {
			if(solutionText == null) {
				StringBuilder sb = new StringBuilder();
				for (int i = 0; i < SIZE; i++) {
					for (int j = 0; j < SIZE; j++) {
						sb.append(" ").append(grid[i][j]);
					}
					sb.append("\n");
				}
				solutionText = sb.toString();
			}
			return 1;
		}
		Spot spot = emptySpots.get(index);
		Set<Integer> possibilities = spot.getPossibleValues();
		if(possibilities.size() == 0) return 0;
		int ans = 0;
		for(int val : possibilities) {
			spot.setValue(val);
			ans += getAns(emptySpots, index + 1);
			if(ans >= MAX_SOLUTIONS) break;
			spot.setValue(0);
		}
		return ans;
	}


	public String getSolutionText() {
        if(solutionText == null) return "";
		return solutionText;
	}

	public long getElapsed() {
		return elapsed;
	}

	private class Spot {
		private int row;
		private int col;

		public Spot(int row, int col) {
			this.row = row;
			this.col = col;
		}

		public void setValue(int value) {
			grid[row][col] = value;
		}

        public Set<Integer> getPossibleValues() {
			Set<Integer> result = new HashSet<Integer>();
			for(int i = 1; i <= 9; i++){
				result.add(i);
			}
			for(int i = 0; i < SIZE; i++){
			    if(grid[row][i] != 0)  result.remove(grid[row][i]);
			}
			for(int i = 0; i < SIZE; i++){
				if(grid[i][col] != 0)  result.remove(grid[i][col]);
			}
			int boxCol = (col / 3) * 3;
			int boxRow = (row / 3) * 3;
			for(int i = boxRow; i < boxRow + 3; i++) {
				for(int j = boxCol; j < boxCol + 3; j++) {
					if(grid[i][j] != 0)  result.remove(grid[i][j]);
				}
			}
			return result;
		}
	}
}
