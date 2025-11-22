public class Manager {
	private String managerName;
	private String managerEmail;
	private String phone;

	public Manager(String managerName, String managerEmail, String phone) {
		if (managerName == null || managerName.isEmpty()) throw new IllegalArgumentException("managerName required");
		if (!Validator.isValidEmail(managerEmail)) throw new IllegalArgumentException("invalid manager email");
		if (!Validator.isValidPhone(phone)) throw new IllegalArgumentException("manager phone must be 10 digits");
		this.managerName = managerName;
		this.managerEmail = managerEmail;
		this.phone = phone;
	}

	public String getManagerName() { return managerName; }
	public String getManagerEmail() { return managerEmail; }
	public String getPhone() { return phone; }

	@Override
	public String toString() {
		return "Manager{name='" + managerName + "', email='" + managerEmail + "', phone='" + phone + "'} " + Validator.STUDENT_ID;
	}
}

