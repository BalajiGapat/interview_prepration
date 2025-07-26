package g_builder_design_pattern;

class User {

	private String userName;
	private String email;
	private String role;

	public static class Builder {
		private String userName;
		private String email;
		private String role;

		public Builder setUserName(String userName) {
			this.userName = userName;
			return this;
		}

		public Builder setEmail(String email) {
			this.email = email;
			return this;
		}

		public Builder setRole(String role) {
			this.role = role;
			return this;
		}

		public User build() {
			User user = new User();
			user.userName = this.userName;
			user.email = this.email;
			user.role = this.role;
			return user;
		}
	}

	@Override
	public String toString() {
		return "User [userName=" + userName + ", email=" + email + ", role=" + role + "]";
	}

}

public class DriverClass {
	public static void main(String[] args) {
		User user = new User.Builder().setUserName("Balaji").setEmail("balaji@gmail.com").setRole("ADMIN").build();
		System.out.println("User: " + user);
		
	}
}
