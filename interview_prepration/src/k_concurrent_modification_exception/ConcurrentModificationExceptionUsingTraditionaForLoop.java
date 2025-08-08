package k_concurrent_modification_exception;

import java.util.ArrayList;
import java.util.List;

/*
 * Logical bug using traditional for loop (no CME, but skips elements)
 *    - When removing while iterating forward, index shifts cause skipping of elements.
 */
public class ConcurrentModificationExceptionUsingTraditionaForLoop {
	public static void main(String[] args) {

		List<String> nameList = new ArrayList<>();
		nameList.add("Balaji");
		nameList.add("Virat");
		nameList.add("Jasprit");
		nameList.add("Rohit");
		nameList.add("Hardik");

		System.out.println("Before removing: " + nameList);

		for (int i = 0; i < nameList.size(); i++) {
			nameList.remove(i);
		}
		
		System.out.println("After removing: " + nameList);

	}
}
