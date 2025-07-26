package e_singleton_design_pattern;

class Employee {

	private String empName;
	private String email;

	// 1. Create a private static instance
	private static volatile Employee instance;

	// 2. Private constructor
	private Employee(String empName, String email) {
		this.empName = empName;
		this.email = email;
	}

	// 3. Public static method to provide access
	public static Employee getInstance(String empName, String email) {
		if (instance == null) {
			synchronized (Employee.class) {
				instance = new Employee(empName, email);
			}
		}
		return instance;
	}

	// Optional: Getter for the fields
	public String getEmpName() {
		return this.empName;
	}

	public String getEmail() {
		return this.email;
	}

	@Override
	public String toString() {
		return "Employee [empName=" + empName + ", email=" + email + "]";
	}

}

public class EmpDriverClass {
	public static void main(String[] args) {
		Employee emp1 = Employee.getInstance("Balaji", "balaji@gmail.com");
		Employee emp2 = Employee.getInstance("Sachin", "sachin@gmail.com");

		System.out.println(emp1.hashCode());
		System.out.println(emp2.hashCode());

		System.out.println(emp1);
		System.out.println(emp2);
	}
}
