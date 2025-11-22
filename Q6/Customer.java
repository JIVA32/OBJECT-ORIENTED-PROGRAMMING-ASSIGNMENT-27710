import java.time.LocalDateTime;
import java.util.regex.Pattern;

public class Customer extends Entity {
	private String customerName;
	private String email;
	private String phoneNumber;

	private static final Pattern EMAIL_PATTERN = Pattern.compile("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$");
	private static final Pattern PHONE_PATTERN = Pattern.compile("^\\+?[0-9]{7,15}$");

	public Customer(long id, LocalDateTime createdDate, LocalDateTime updatedDate, String customerName, String email, String phoneNumber) {
		super(id, createdDate, updatedDate);
		setCustomerName(customerName);
		setEmail(email);
		setPhoneNumber(phoneNumber);
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		if (email == null || !EMAIL_PATTERN.matcher(email).matches()) {
			throw new IllegalArgumentException("invalid email format");
		}
		this.email = email;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) {
		if (phoneNumber == null || !PHONE_PATTERN.matcher(phoneNumber).matches()) {
			throw new IllegalArgumentException("invalid phone number format");
		}
		this.phoneNumber = phoneNumber;
	}

	@Override
	public String toString() {
		return "Customer{" + "id=" + getId() + ", name='" + customerName + '\'' + ", email='" + email + '\'' + ", phone='" + phoneNumber + '\'' + '}';
	}
}
