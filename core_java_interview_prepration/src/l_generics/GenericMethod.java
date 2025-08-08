package l_generics;

public class GenericMethod {

	public static <T> T printNumber(T num) {
		return num;
	}

	public static <T> void printArray(T[] arr) {
		for (T num : arr)
			System.out.println(num);
	}

	public static void main(String[] args) {
		
		System.out.println(printNumber(123));

		String[] str = { "Balaji", "Sambhaji" };
		printArray(str);
	}
}
