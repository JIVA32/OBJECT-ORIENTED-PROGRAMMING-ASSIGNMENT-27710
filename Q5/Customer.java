public class Customer extends Entity {
	private String customerName;
	private String licenseNumber; // not empty
	private String contactNumber;

	public Customer(int id, String customerName, String licenseNumber, String contactNumber) {
		super(id);
		setCustomerName(customerName);
		setLicenseNumber(licenseNumber);
		setContactNumber(contactNumber);
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getLicenseNumber() {
		return licenseNumber;
	}

	public void setLicenseNumber(String licenseNumber) {
		if (licenseNumber == null || licenseNumber.trim().isEmpty()) {
			throw new IllegalArgumentException("licenseNumber must not be empty");
		}
		this.licenseNumber = licenseNumber;
	}

	public String getContactNumber() {
		return contactNumber;
	}

	public void setContactNumber(String contactNumber) {
		this.contactNumber = contactNumber;
	}
}
