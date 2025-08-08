package h_proxy_design_pattern;

interface EmployeeData {
	public void accessData();
}

class RealEmployeeData implements EmployeeData {
	@Override
	public void accessData() {
		System.out.println("Accessing real Data.");
	}
}

class ProxyEmployeeData implements EmployeeData {

	private RealEmployeeData realEmployeeData;
	private String role;

	public ProxyEmployeeData(String role) {
		this.role=role;
	}
	
	@Override
	public void accessData() {
		if ("ADMIN".equalsIgnoreCase(this.role)) {
			if (this.realEmployeeData == null) {
				this.realEmployeeData = new RealEmployeeData(); // Lazy initialization
			}
			this.realEmployeeData.accessData();
		} else {
			System.out.println("Access denied: Only ADMIN can view employee data.");
		}
	}

}

public class DriverClass {
	public static void main(String[] args) {
		EmployeeData adminAccess=new ProxyEmployeeData("ADMIN");
		adminAccess.accessData(); // Allowed
		
		EmployeeData empAccess=new ProxyEmployeeData("USER");
		empAccess.accessData(); // Denied
		
	}
}
