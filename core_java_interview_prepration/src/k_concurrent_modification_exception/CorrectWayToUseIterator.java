package k_concurrent_modification_exception;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/*
 * Correct approach: Use Iterator.remove()
 */
public class CorrectWayToUseIterator {
	public static void main(String[] args) {
		
		List<String> list=new ArrayList<>();
		list.add("Virat");
		list.add("Rohit");
		list.add("Hardik");
		list.add("Rahul");
		list.add("Pant");
		list.add("Surya");
		
		System.out.println("Before removing: "+list);
		
		Iterator<String> itr= list.iterator();
		
		while (itr.hasNext()) {
			String str=itr.next();
			itr.remove(); // ✅ Safe
		}
		
		System.out.println("After removing: "+list);
		
	}
}
