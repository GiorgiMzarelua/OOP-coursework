// StringCodeTest
// Some test code is provided for the early HW1 problems,
// and much is left for you to add.

import junit.framework.TestCase;

public class StringCodeTest extends TestCase {
	//
	// blowup
	//
	public void testBlowup1() {
		// basic cases
		assertEquals("xxaaaabb", StringCode.blowup("xx3abb"));
		assertEquals("xxxZZZZ", StringCode.blowup("2x3Z"));
	}

	public void testBlowup2() {
		// things with digits

		// digit at end
		assertEquals("axxx", StringCode.blowup("a2x3"));

		// digits next to each other
		assertEquals("a33111", StringCode.blowup("a231"));

		// try a 0
		assertEquals("aabb", StringCode.blowup("aa0bb"));
	}

	public void testBlowup3() {
		// weird chars, empty string
		assertEquals("AB&&,- ab", StringCode.blowup("AB&&,- ab"));
		assertEquals("", StringCode.blowup(""));

		// string with only digits
		assertEquals("", StringCode.blowup("2"));
		assertEquals("33", StringCode.blowup("23"));
	}

	public void testBlowup4() { // New: Edge cases
		assertNull(StringCode.blowup(null)); // Null input
		assertEquals("a", StringCode.blowup("a")); // Single char, no digit
		assertEquals("", StringCode.blowup("0")); // Single digit 0
	}

	//
	// maxRun
	//
	public void testRun1() {
		assertEquals(2, StringCode.maxRun("hoopla"));
		assertEquals(3, StringCode.maxRun("hoopllla"));
	}

	public void testRun2() {
		assertEquals(3, StringCode.maxRun("abbcccddbbbxx"));
		assertEquals(0, StringCode.maxRun(""));
		assertEquals(3, StringCode.maxRun("hhhooppoo"));
	}

	public void testRun3() {
		// "evolve" technique -- make a series of test cases
		// where each is change from the one above.
		assertEquals(1, StringCode.maxRun("123"));
		assertEquals(2, StringCode.maxRun("1223"));
		assertEquals(2, StringCode.maxRun("112233"));
		assertEquals(3, StringCode.maxRun("1112233"));
	}

	public void testRun4() { // New: Missed branches
		assertEquals(0, StringCode.maxRun(null)); // Null
		assertEquals(1, StringCode.maxRun("a")); // Single char
	}


	//
	// stringIntersect
	//
	public void testIntersect1() {
		assertEquals(false, StringCode.stringIntersect("hoopla", "hooplaa", 7));
		assertEquals(true, StringCode.stringIntersect("hoopla", "hooplaa", 6));
		assertEquals(false, StringCode.stringIntersect("hoopla", "hooplaa", 12));

	}

	public void testIntersect2() {
		assertEquals(false, StringCode.stringIntersect("123222", "345678", 2));
		assertEquals(true, StringCode.stringIntersect("123222", "345678", 1));
		assertEquals(true, StringCode.stringIntersect("123222", "34567822", 2));
	}

	public void testIntersect3() {
		assertEquals(true, StringCode.stringIntersect("bc23'mr", "kfgbc23'mrt", 7));
		assertEquals(true, StringCode.stringIntersect("banm23;;/*9)jk", "dsfsbvn;-^/*9)jk", 6));
		assertEquals(false, StringCode.stringIntersect("banm23;;/*9)jk", "dsfsbvn;-^/*9)jk", 7));
	}

	public void testIntersect4() { // New: Null cases
		assertEquals(false, StringCode.stringIntersect(null, "abc", 1));
		assertEquals(false, StringCode.stringIntersect("abc", null, 1));
		assertEquals(false, StringCode.stringIntersect("abc", "cdfkf", 4));
		assertEquals(false, StringCode.stringIntersect("abcrt", "cdf", 4));
	}

}
