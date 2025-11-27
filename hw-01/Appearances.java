import java.util.Collection;
import java.util.HashSet;

public class Appearances {

	/**
	 * Returns the number of elements that appear the same number
	 * of times in both collections. Static method. (see handout).
	 * @return number of same-appearance elements
	 */
	public static <T> int sameCount(Collection<T> a, Collection<T> b) {
		int result = 0;
		HashSet<T> set = new HashSet<T>();
		for (T t : a) {
			int counter = 0;
			if(!set.contains(t)) {
				for (T t2 : a) {
					if(t2.equals(t)) {
						counter++;
					}
				}
				for(T t2 : b) {
					if(t2.equals(t)) {
						counter--;
					}
				}
				set.add(t);
			}
			else{
				counter++;
			}
			if(counter == 0) {
				result++;
			}
		}
		return result;
	}
}
