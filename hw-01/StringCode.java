// CS108 HW1 -- String static methods

import java.util.HashSet;

public class StringCode {

	/**
	 * Given a string, returns the length of the largest run.
	 * A a run is a series of adajcent chars that are the same.
	 * @param str
	 * @return max run length
	 */
	public static int maxRun(String str) {
		if(str == null || str.isEmpty()) {
			return 0;
		}
		int result = 1;
		char ch = str.charAt(0);
		for (int i = 1; i < str.length(); i++) {
			if(ch == str.charAt(i)) {
				int counter = 1;
				while(i < str.length() && ch == str.charAt(i)) {
					counter++;
					i++;
					result = Math.max(result, counter);
				}
			}
			else {
				ch = str.charAt(i);
			}
		}
		return result;
	}


	/**
	 * Given a string, for each digit in the original string,
	 * replaces the digit with that many occurrences of the character
	 * following. So the string "a3tx2z" yields "attttxzzz".
	 * @param str
	 * @return blown up string
	 */
	public static String blowup(String str) {
		if(str == null || str.isEmpty()) {
			return str;
		}
		String result = "";
		for(int i = 0; i < str.length(); i++){
			char ch = str.charAt(i);
			if(Character.isDigit(ch)){
				if(i + 1 < str.length()){
					char ch2 = str.charAt(i + 1);
					for(int j = 0; j < ch - '0'; j++){
						result += ch2;
					}
				}
			}
			else{
				result += ch;
			}
		}
		return result;
	}

	/**
	 * Given 2 strings, consider all the substrings within them
	 * of length len. Returns true if there are any such substrings
	 * which appear in both strings.
	 * Compute this in linear time using a HashSet. Len will be 1 or more.
	 */
	public static boolean stringIntersect(String a, String b, int len) {
		if(a == null || b == null || a.length() < len || b.length() < len) {
			return false;
		}
		HashSet<String> substrs = new HashSet<String>();
		for(int i = 0; i <= a.length() - len; i++) {
			substrs.add(a.substring(i, i + len));
		}
		for(int i = 0; i <= b.length() - len; i++) {
			if(substrs.contains(b.substring(i, i + len))) {
				return true;
			}
		}
		return false;
	}
}