package j_serialization;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class Student implements Serializable {
	private String name;
	private  transient String address;
	private long age;

	public Student() {
		super();
	}

	public Student(String name, String address, int age) {
		super();
		this.name = name;
		this.address = address;
		this.age = age;
	}

	@Override
	public String toString() {
		return "Student [name=" + name + ", address=" + address + ", age=" + age + "]";
	}

}

public class SerializationInJava {
	public static void main(String[] args) throws IOException, ClassNotFoundException {
		Student s1 = new Student("Balaji", "Kallam", 29);

		// Serialization
		ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("student.ser"));
		out.writeObject(s1);
		out.close();
		
		// Deserialization
		ObjectInputStream in=new ObjectInputStream(new FileInputStream("student.ser"));
		Student s2= (Student) in.readObject();
		in.close();
		
		System.out.println(s1.hashCode());
		System.out.println(s2.hashCode());
		
		System.out.println(s1);
		System.out.println(s2);
		
	}
}
