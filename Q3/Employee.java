public class Employee {
	private String employeeName;
	private long employeeId;
	private String designation;
	private String contactNumber;

	public Employee(String employeeName, long employeeId, String designation, String contactNumber) {
		if (employeeName == null || employeeName.isEmpty()) throw new IllegalArgumentException("employeeName required");
		if (employeeId <= 0) throw new IllegalArgumentException("employeeId must be > 0");
		if (designation == null || designation.isEmpty()) throw new IllegalArgumentException("designation required");
		if (!Validator.isValidPhone(contactNumber)) throw new IllegalArgumentException("contactNumber must be 10 digits");
		this.employeeName = employeeName;
		this.employeeId = employeeId;
		this.designation = designation;
		this.contactNumber = contactNumber;
	}

	public String getEmployeeName() { return employeeName; }
	public long getEmployeeId() { return employeeId; }
	public String getDesignation() { return designation; }
	public String getContactNumber() { return contactNumber; }

	@Override
	public String toString() {
		return "Employee{name='" + employeeName + "', id=" + employeeId + ", designation='" + designation + "', contact='" + contactNumber + "'} " + Validator.STUDENT_ID;
	}
}

