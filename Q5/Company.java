public class Company extends Entity {
	private String companyName;
	private String address;
	private String phoneNumber; // must be 10 digits

	public Company(int id, String companyName, String address, String phoneNumber) {
		super(id);
		setCompanyName(companyName);
		setAddress(address);
		setPhoneNumber(phoneNumber);
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) {
		if (phoneNumber == null || !phoneNumber.matches("\\d{10}")) {
			throw new IllegalArgumentException("phoneNumber must be exactly 10 digits");
		}
		this.phoneNumber = phoneNumber;
	}
}
