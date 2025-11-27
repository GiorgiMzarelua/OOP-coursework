// Cracker.java
/*
 Generates SHA hashes of short strings in parallel.
*/

import java.security.*;
import java.util.Arrays;
import java.util.concurrent.CountDownLatch;

public class Cracker {
	// Array of chars used to produce strings
	public static final char[] CHARS = "abcdefghijklmnopqrstuvwxyz0123456789.,-!".toCharArray();
	
	
	/*
	 Given a byte[] array, produces a hex String,
	 such as "234a6f". with 2 chars for each byte in the array.
	 (provided code)
	*/
	public static String hexToString(byte[] bytes) {
		StringBuffer buff = new StringBuffer();
		for (int i=0; i<bytes.length; i++) {
			int val = bytes[i];
			val = val & 0xff;  // remove higher bits, sign
			if (val<16) buff.append('0'); // leading 0
			buff.append(Integer.toString(val, 16));
		}
		return buff.toString();
	}
	
	/*
	 Given a string of hex byte values such as "24a26f", creates
	 a byte[] array of those values, one byte value -128..127
	 for each 2 chars.
	 (provided code)
	*/
	public static byte[] hexToArray(String hex) {
		byte[] result = new byte[hex.length()/2];
		for (int i=0; i<hex.length(); i+=2) {
			result[i/2] = (byte) Integer.parseInt(hex.substring(i, i+2), 16);
		}
		return result;
	}

	public static String generateHash(String input) throws NoSuchAlgorithmException {
		MessageDigest md = MessageDigest.getInstance("SHA");
		byte[] digest = md.digest(input.getBytes());
		return hexToString(digest);
	}

	private static class Worker extends Thread {
		private final int startInd;
		private final int endInd;
		private final int maxLength;
		private final byte[] targetHash;
		private final CountDownLatch latch;

		private Worker(int startInd, int endInd, int maxLength, byte[] targetHash, CountDownLatch latch) {
			this.startInd = startInd;
			this.endInd = endInd;
			this.maxLength = maxLength;
			this.targetHash = targetHash;
			this.latch = latch;
		}
		@Override
		public void run() {
			try {
                try {
                    generateAndCheck("", startInd, endInd, 1);
                } catch (NoSuchAlgorithmException e) {
                    throw new RuntimeException(e);
                }
            } finally {
				latch.countDown();
			}
		}
		private void generateAndCheck(String prefix, int start, int end, int length) throws NoSuchAlgorithmException {
             if(start > end) return;
			 for(int i = start; i <= end; i++) {
				 String cur = "";
				 if(length > 1){
					 cur = prefix + CHARS[i];
				 } else{
					 cur = "" + CHARS[i];
				 }
				 MessageDigest md = MessageDigest.getInstance("SHA");
                 byte[] digest = md.digest(cur.getBytes());
                 if(Arrays.equals(digest, targetHash) == true){
					 System.out.println(cur);
				 }
				 if(length < maxLength){
					 generateAndCheck(cur, 0, CHARS.length - 1, length + 1);
				 }
			 }
		}
	}


	
	public static void main(String[] args) throws NoSuchAlgorithmException {
		if (args.length == 1) {
			String password = args[0];
			System.out.println(generateHash(password));
		} else if (args.length >= 2) {
            String targetHash = args[0];
			int maxLen = Integer.parseInt(args[1]);
			int numThrd = 0;
			if(args.length > 2){
				numThrd = Integer.parseInt(args[2]);
			}
			else{
				numThrd = 1;
			}
			if(numThrd < 1 || numThrd > 40){
				System.out.println("Quantity of threads should be between 1 and 40.");
				return;
			}
			byte[] targetBytes = hexToArray(targetHash);
			CountDownLatch latch = new CountDownLatch(numThrd);
			int extraChars = CHARS.length % numThrd;
			int perThrd = CHARS.length / numThrd;
			int start = 0;
			for(int i = 0; i < numThrd; i++){
				int charCount = perThrd;
				if(extraChars > i){
					charCount += 1;
				}
				int end = start + charCount - 1;
				Worker worker = new Worker(start, end, maxLen, targetBytes, latch);
				worker.start();
				start = end + 1;
			}
            try {
                latch.await();
				System.out.println("Done");
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        } else {
				System.out.println("Args: target length [workers]");
				System.exit(1);
		}
	}
}
