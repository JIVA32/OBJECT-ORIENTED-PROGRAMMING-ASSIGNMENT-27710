public class Store {
	private String storeName;
	private String address;
	private String email;

	public Store(String storeName, String address, String email) {
		if (storeName == null || storeName.isEmpty()) {
			throw new IllegalArgumentException("Store name cannot be empty");
		}
		if (address == null || address.isEmpty()) {
			throw new IllegalArgumentException("Address cannot be empty");
		}
		if (!isValidEmail(email)) {
			throw new IllegalArgumentException("Invalid email format");
		}
		this.storeName = storeName;
		this.address = address;
		this.email = email;
	}

	private boolean isValidEmail(String email) {
		return email != null && email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");
	}

	public String getStoreName() { return storeName; }
	public String getAddress() { return address; }
	public String getEmail() { return email; }
}
