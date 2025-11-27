import junit.framework.TestCase;

public class BoardTest extends TestCase {
	Board b;
	Piece pyr1, pyr2, pyr3, pyr4, s, sRotated, stick, square;

	protected void setUp() throws Exception {
		b = new Board(3, 6);
		pyr1 = new Piece(Piece.PYRAMID_STR);
		pyr2 = pyr1.computeNextRotation();
		pyr3 = pyr2.computeNextRotation();
		pyr4 = pyr3.computeNextRotation();
		s = new Piece(Piece.S1_STR);
		sRotated = s.computeNextRotation();
		stick = new Piece(Piece.STICK_STR);
		square = new Piece(Piece.SQUARE_STR);
		b.place(pyr1, 0, 0);
	}

	public void testSample1() {
		assertEquals(1, b.getColumnHeight(0));
		assertEquals(2, b.getColumnHeight(1));
		assertEquals(2, b.getMaxHeight());
		assertEquals(3, b.getRowWidth(0));
		assertEquals(1, b.getRowWidth(1));
		assertEquals(0, b.getRowWidth(2));
	}

	public void testSample2() {
		b.commit();
		int result = b.place(sRotated, 1, 1);
		assertEquals(Board.PLACE_OK, result);
		assertEquals(1, b.getColumnHeight(0));
		assertEquals(4, b.getColumnHeight(1));
		assertEquals(3, b.getColumnHeight(2));
		assertEquals(4, b.getMaxHeight());
	}

	public void testBoardInitialization() {
		Board emptyBoard = new Board(5, 10);
		assertEquals(5, emptyBoard.getWidth());
		assertEquals(10, emptyBoard.getHeight());
		assertEquals(0, emptyBoard.getMaxHeight());
		for (int x = 0; x < 5; x++) {
			assertEquals(0, emptyBoard.getColumnHeight(x));
		}
		for (int y = 0; y < 10; y++) {
			assertEquals(0, emptyBoard.getRowWidth(y));
		}
	}

	public void testPlaceRowFilled() {
		b = new Board(3, 6);
		b.place(stick, 0, 0); // ვერტიკალური ჯოხი ავსებს რიგებს
		b.commit();
		int result = b.place(stick, 1, 0);
		b.commit();
		result = b.place(stick, 2, 0);
		assertEquals(Board.PLACE_ROW_FILLED, result);
		b.clearRows();
		assertEquals(0, b.getMaxHeight());
	}

	public void testPlaceOutOfBounds() {
		b = new Board(3, 6);
		assertEquals(Board.PLACE_OUT_BOUNDS, b.place(pyr1, -1, 0));
		assertEquals(Board.PLACE_OUT_BOUNDS, b.place(pyr1, 1, 5));
		assertEquals(Board.PLACE_OUT_BOUNDS, b.place(pyr1, 2, 0));
	}

	public void testPlaceBad() {
		b = new Board(3, 6);
		b.place(pyr1, 0, 0);
		b.commit();
		assertEquals(Board.PLACE_BAD, b.place(pyr1, 0, 0));
	}

	public void testDropHeight() {
		b = new Board(3, 6);
		assertEquals(0, b.dropHeight(pyr1, 0));
		b.place(pyr1, 0, 0);
		b.commit();
		assertEquals(1, b.dropHeight(sRotated, 1));
		String s = b.toString();
		assertEquals(1, b.dropHeight(stick, 2));
	}

	public void testClearRows() {
		b = new Board(3, 6);
		b.place(pyr1, 0, 0);
		b.commit();
		int rowsCleared = b.clearRows();
		assertEquals(1, rowsCleared);
		assertEquals(1, b.getMaxHeight());
		assertEquals(0, b.getColumnHeight(0));
		assertEquals(1, b.getColumnHeight(1));
	}

	public void testUndoPlace() {
		b = new Board(3, 6);
		b.place(pyr1, 0, 0);
		assertEquals(2, b.getMaxHeight());
		b.undo();
		assertEquals(0, b.getMaxHeight());
		assertEquals(0, b.getColumnHeight(0));
		assertEquals(0, b.getRowWidth(0));
	}

	public void testUndoClearRows() {
		b = new Board(3, 6);
		b.place(pyr1, 0, 0);
		b.commit();
		b.clearRows();
		assertEquals(1, b.getMaxHeight());
		b.undo();
		assertEquals(2, b.getMaxHeight());
		assertEquals(3, b.getRowWidth(0));
	}

	public void testComplexSequence() {
		b = new Board(3, 6);
		b.place(pyr1, 0, 0);
		b.commit();
		b.place(sRotated, 1, 1);
		assertEquals(4, b.getMaxHeight());
		b.commit();
		b.clearRows();
		assertEquals(3, b.getMaxHeight());
		b.undo();
		assertEquals(4, b.getMaxHeight());
		assertEquals(3, b.getRowWidth(0));
	}

	public void testGetGrid() {
		b = new Board(3, 6);
		assertTrue(b.getGrid(-1, 0));
		assertTrue(b.getGrid(0, 6));
		b.place(pyr1, 0, 0);
		assertTrue(b.getGrid(0, 0));
		assertFalse(b.getGrid(0, 2));
	}

	public void testCommitAndDoubleUndo() {
		b = new Board(3, 6);
		b.place(pyr1, 0, 0);
		b.commit();
		b.undo();
		assertEquals(2, b.getMaxHeight());
		b.place(sRotated, 1, 1);
		String s = b.toString();
		b.undo();
		s = b.toString();
		assertEquals(2, b.getMaxHeight());
	}
}