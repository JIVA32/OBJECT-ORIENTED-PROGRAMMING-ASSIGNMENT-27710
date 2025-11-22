public class Department extends Hospital {
	private String departmentName;
	private String departmentCode;

	public Department(int id, String createdDate, String updatedDate,
					  String hospitalName, String address, String phoneNumber, String email,
					  String departmentName, String departmentCode) throws HospitalDataException {
		super(id, createdDate, updatedDate, hospitalName, address, phoneNumber, email);
		if (departmentName == null || departmentName.trim().isEmpty()) throw new HospitalDataException("departmentName cannot be empty");
		if (departmentCode == null || !departmentCode.matches("[A-Za-z0-9]+") || departmentCode.length() < 3) throw new HospitalDataException("departmentCode must be alphanumeric and >= 3 chars");
		this.departmentName = departmentName;
		this.departmentCode = departmentCode;
	}

	public String getDepartmentName() { return departmentName; }
	public void setDepartmentName(String departmentName) throws HospitalDataException { if (departmentName == null || departmentName.trim().isEmpty()) throw new HospitalDataException("departmentName cannot be empty"); this.departmentName = departmentName; }

	public String getDepartmentCode() { return departmentCode; }
	public void setDepartmentCode(String departmentCode) throws HospitalDataException { if (departmentCode == null || !departmentCode.matches("[A-Za-z0-9]+") || departmentCode.length() < 3) throw new HospitalDataException("departmentCode must be alphanumeric and >= 3 chars"); this.departmentCode = departmentCode; }
}
