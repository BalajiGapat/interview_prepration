package k_concurrent_modification_exception;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/*
 Why is This Allowed?
	- CopyOnWriteArrayList works by creating a new copy of the array for every modification.
	- The iterator works on the original snapshot, so removing elements doesn't affect the iterator.
	- No ConcurrentModificationException is thrown, but:
	- The iterator won't see new changes.
	- Removing inside loop doesn't stop the loop from running over the old snapshot.
*/


public class CopyOnWriteArrayListEx {
	public static void main(String[] args) {

		CopyOnWriteArrayList<String> list = new CopyOnWriteArrayList<>();
		list.add("Virat");
		list.add("Rohit");
		list.add("Hardik");
		list.add("Rahul");
		list.add("Pant");
		list.add("Surya");

		System.out.println("Before list: " + list);
		
		Iterator<String> itr = list.iterator();

		while (itr.hasNext()) {
			String str = itr.next();
			list.remove(str); // ✅ Allowed (no CME), but doesn't affect iterator
		}

		System.out.println("After list: " + list);
	}
}
