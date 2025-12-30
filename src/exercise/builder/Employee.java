package exercise.builder;

public class Employee {

	// required param
	private String name;
	private long employeeId;
	
	// optional param
	private String address;
	private String email;
	public String getName() {
		return name;
	}
	public long getEmployeeId() {
		return employeeId;
	}
	public String getAddress() {
		return address;
	}
	public String getEmail() {
		return email;
	}
	
	private Employee(EmployeeBuilder obj) {
		this.name = obj.name;
		this.employeeId = obj.employeeId;
		this.address = obj.address;
		this.email = obj.email;
	}
	
	public static class EmployeeBuilder {
		// required param
		private String name;
		private long employeeId;
		
		// optional param
		private String address;
		private String email;
		
		public EmployeeBuilder(String name, long employeeId) {
			this.name = name;
			this.employeeId = employeeId;
		}
		
		public EmployeeBuilder setAddress(String address) {
			this.address = address;
			return this;
		}
		
		public EmployeeBuilder setEmail(String email) {
			this.email = email;
			return this;
		}
		
		public Employee build() {
			return new Employee(this);
		}
	}
}
