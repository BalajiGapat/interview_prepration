package k_concurrent_modification_exception;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;


/*
 * ConcurrentModificationException using iterator without using remove()
 *    - You must use iterator.remove() instead of list.remove() inside a loop using iterator.
 */
public class ConcurrentModificationExceptionWhileIteratingButModifyingThroughCollectionMethods {
	public static void main(String[] args) {
		
		List<String> list=new ArrayList<>();
		list.add("Virat");
		list.add("Rohit");
		list.add("Hardik");
		list.add("Rahul");
		list.add("Pant");
		list.add("Surya");
		
		Iterator<String> itr= list.iterator();
		
		while(itr.hasNext()){
			String str=itr.next();
			list.remove(str); // ❌ Unsafe - throws CME(ConcurrentModificationException)
		}
		
	}
}
