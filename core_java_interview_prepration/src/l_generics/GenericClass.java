package l_generics;

class Pair<K, V>{
	private K key;
	private V value;
	
	public Pair(){
		
	}
	
	public Pair(K key, V value){
		this.key=key;
		this.value=value;
	}
	
	// Display both types
    public void printTypes() {
        System.out.println("Key type: " + key.getClass().getName());
        System.out.println("Value type: " + value.getClass().getName());
    }
	
	public K getKey() {
		return this.key;
	}
	
	public V getValue() {
		return this.value;
	}
	
	public void setKey(K key) {
		this.key=key;
	}
	
	public void setValue(V value) {
		this.value=value;
	}
	
}

public class GenericClass {
	
	
	public static void main(String[] args) {
		
		
		Pair<String, Integer> pair=new Pair<>("Age", 20);
		
		System.out.println(pair.getKey()+"="+pair.getValue());
		
		pair.printTypes();
	}

}
