package k_concurrent_modification_exception;

import java.util.HashSet;
import java.util.Set;

/*
 * ConcurrentModificationException using for-each loop
 *    - Modifying the collection i.e set (remove/add) inside a for-each loop throws CME.
 */
public class ConcurrentModificationExceptionUsingForEachLoop {
	public static void main(String[] args) {

		Set<String> weeks = new HashSet<>();
		weeks.add("Sunday");
		weeks.add("Monday");
		weeks.add("Tuesday");
		weeks.add("Wednesday");
		weeks.add("Thursday");

		for (String str : weeks) {
			weeks.remove(str); // ❌ Unsafe - throws CME(ConcurrentModificationException)
		}

	}
}
