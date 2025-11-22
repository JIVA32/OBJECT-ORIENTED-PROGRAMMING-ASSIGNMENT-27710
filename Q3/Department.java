public class Department {
	private String departmentName;
	private String departmentCode;

	public Department(String departmentName, String departmentCode) {
		if (departmentName == null || departmentName.length() < 1) throw new IllegalArgumentException("departmentName required");
		if (departmentCode == null || departmentCode.length() < 3) throw new IllegalArgumentException("departmentCode must be >= 3 chars");
		if (!Validator.isAlphanumeric(departmentCode)) throw new IllegalArgumentException("departmentCode must be alphanumeric");
		this.departmentName = departmentName;
		this.departmentCode = departmentCode;
	}

	public String getDepartmentName() { return departmentName; }
	public String getDepartmentCode() { return departmentCode; }

	@Override
	public String toString() {
		return "Department{name='" + departmentName + "', code='" + departmentCode + "'} " + Validator.STUDENT_ID;
	}
}

