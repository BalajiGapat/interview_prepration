package i_prototype_design_pattern;

class Student implements Cloneable {
	private Long studentId;
	private String studentName;

	public Student() {
		super();
	}

	public Student(Long studentId, String studentName) {
		super();
		this.studentId = studentId;
		this.studentName = studentName;
	}

	@Override
	public String toString() {
		return "Student [studentId=" + studentId + ", studentName=" + studentName + "]";
	}

	@Override
	public Student clone() {
		return new Student(this.studentId, this.studentName);
	}

}

public class Prototype {
	public static void main(String[] args) {
		Student stud1 = new Student(123L, "Balaji");
		Student stud2 = stud1.clone();

		System.out.println(stud1.hashCode());
		System.out.println(stud2.hashCode());

		System.out.println(stud1);
		System.out.println(stud2);

	}
}
