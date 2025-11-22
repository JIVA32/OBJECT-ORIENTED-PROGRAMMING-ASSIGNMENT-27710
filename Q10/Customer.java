public class Customer {
	private String customerName;
	private String contactNumber;
	private String address;

	public Customer(String customerName, String contactNumber, String address) {
		if (customerName == null || customerName.isEmpty()) {
			throw new IllegalArgumentException("Customer name cannot be empty");
		}
		if (contactNumber == null || contactNumber.isEmpty()) {
			throw new IllegalArgumentException("Contact number cannot be empty");
		}
		if (address == null || address.isEmpty()) {
			throw new IllegalArgumentException("Address cannot be empty");
		}
		this.customerName = customerName;
		this.contactNumber = contactNumber;
		this.address = address;
	}

	public String getCustomerName() { return customerName; }
	public String getContactNumber() { return contactNumber; }
	public String getAddress() { return address; }
}
