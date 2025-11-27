import junit.framework.TestCase;

import java.util.*;

/*
  Unit test for Piece class -- starter shell.
 */
public class PieceTest extends TestCase {
	// You can create data to be used in the your
	// test cases like this. For each run of a test method,
	// a new PieceTest object is created and setUp() is called
	// automatically by JUnit.
	// For example, the code below sets up some
	// pyramid and s pieces in instance variables
	// that can be used in tests.
	private Piece pyr1, pyr2, pyr3, pyr4;
	private Piece s, sRotated, square;
	private Piece l1, l1Rotated, stick, stickRotated;

	protected void setUp() throws Exception {
		super.setUp();
		

		s = new Piece(Piece.S1_STR);
		sRotated = s.computeNextRotation();
		Piece[] pieces = Piece.getPieces();
		stick = pieces[Piece.STICK];
		stickRotated = stick.fastRotation();
		square = pieces[Piece.SQUARE];
		l1 = pieces[Piece.L1];
		l1Rotated = l1.fastRotation();

		pyr1 = pieces[Piece.PYRAMID];
		pyr2 = pyr1.fastRotation();
		pyr3 = pyr2.fastRotation();
		pyr4 = pyr3.fastRotation();
	}

	
	public void testSampleSize() {
		assertEquals(3, pyr1.getWidth());
		assertEquals(2, pyr1.getHeight());

		assertEquals(2, pyr2.getWidth());
		assertEquals(3, pyr2.getHeight());

		Piece l = new Piece(Piece.STICK_STR);
		assertEquals(1, l.getWidth());
		assertEquals(4, l.getHeight());
	}


	public void testSampleSkirt() {
		assertTrue(Arrays.equals(new int[] {0, 0, 0}, pyr1.getSkirt()));
		assertTrue(Arrays.equals(new int[] {1, 0, 1}, pyr3.getSkirt()));

		assertTrue(Arrays.equals(new int[] {0, 0, 1}, s.getSkirt()));
		assertTrue(Arrays.equals(new int[] {1, 0}, sRotated.getSkirt()));
	}

	public void testWidth() {
		assertEquals(3, pyr1.getWidth());
		assertEquals(2, pyr2.getWidth());
		assertEquals(1, stick.getWidth());
		assertEquals(4, stickRotated.getWidth());
		assertEquals(2, square.getWidth());
	}

	public void testSkirt() {
		assertTrue(Arrays.equals(new int[] {0, 0, 0}, pyr1.getSkirt()));
		assertTrue(Arrays.equals(new int[] {1, 0}, pyr2.getSkirt()));
		assertTrue(Arrays.equals(new int[] {0}, stick.getSkirt()));
		assertTrue(Arrays.equals(new int[] {0, 0, 0, 0}, stickRotated.getSkirt()));
		assertTrue(Arrays.equals(new int[] {0, 0}, square.getSkirt()));
	}

	public void testFastRotation() {
		Piece tmp = pyr1.fastRotation();
		assertTrue(pyr1.fastRotation().equals(pyr2));
		assertTrue(pyr2.fastRotation().equals(pyr3));
		assertTrue(pyr3.fastRotation().equals(pyr4));
		assertTrue(pyr4.fastRotation().equals(pyr1));
		assertTrue(stick.fastRotation().fastRotation().equals(stick));
		assertFalse(stick.fastRotation().equals(stick));
	}

	public void testEquals() {
		assertTrue(pyr1.equals(new Piece(Piece.PYRAMID_STR)));
		assertFalse(pyr1.equals(pyr2));
		assertTrue(square.equals(square.fastRotation()));
		assertFalse(stick.equals(stickRotated));
		assertFalse(pyr1.equals(s));
	}

	public void testRotationCounts() {
		Piece[] pieces = Piece.getPieces();
		assertEquals(2, countRotations(pieces[Piece.STICK]));
		assertEquals(4, countRotations(pieces[Piece.L1]));
		assertEquals(2, countRotations(pieces[Piece.S1]));
		assertEquals(1, countRotations(pieces[Piece.SQUARE]));
		assertEquals(4, countRotations(pieces[Piece.PYRAMID]));
	}

	private int countRotations(Piece p) {
		int count = 1;
		Piece current = p.fastRotation();
		while (!current.equals(p)) {
			count++;
			current = current.fastRotation();
		}
		return count;
	}
}
