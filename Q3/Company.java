public class Company {
	private String companyName;
	private String address;
	private String phoneNumber;
	private String email;

	public Company(String companyName, String address, String phoneNumber, String email) {
		if (companyName == null || companyName.isEmpty()) throw new IllegalArgumentException("companyName required");
		if (address == null || address.isEmpty()) throw new IllegalArgumentException("address required");
		if (!Validator.isValidPhone(phoneNumber)) throw new IllegalArgumentException("phone must be 10 digits");
		if (!Validator.isValidEmail(email)) throw new IllegalArgumentException("invalid email");
		this.companyName = companyName;
		this.address = address;
		this.phoneNumber = phoneNumber;
		this.email = email;
	}

	public String getCompanyName() { return companyName; }
	public String getAddress() { return address; }
	public String getPhoneNumber() { return phoneNumber; }
	public String getEmail() { return email; }

	@Override
	public String toString() {
		return "Company{" + "companyName='" + companyName + '\'' + ", address='" + address + '\'' + ", phone='" + phoneNumber + '\'' + ", email='" + email + '\'' + "} " + Validator.STUDENT_ID;
	}
}
