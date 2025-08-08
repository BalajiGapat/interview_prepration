package k_concurrent_modification_exception;

import java.util.Iterator;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;

public class ConcurrentHashMapEx {
	public static void main(String[] args) {

		ConcurrentHashMap<String, String> conHashMap = new ConcurrentHashMap<>();
		conHashMap.put("batsman-1", "Virat");
		conHashMap.put("batsman-2", "Rohit");
		conHashMap.put("batsman-3", "Rahul");
		conHashMap.put("batsman-4", "Surya");
		
		System.out.println("Before removing: "+conHashMap);
		
		System.out.println();
		System.out.println("keySet() => return set view of keys: "+conHashMap.keySet());
		System.out.println("values() => return collection views of values: "+conHashMap.values());
		System.out.println("EntrySet() => return set views of key-values: "+conHashMap.entrySet());
		System.out.println();
		
		Iterator<Entry<String, String>> itr= conHashMap.entrySet().iterator();
		while(itr.hasNext()) {
			Entry<String, String> ent=itr.next();
			itr.remove();
		}
		
		System.out.println("After removing: "+conHashMap);
	}
}
