import java.util.regex.Pattern;

public class Airline {
	private String airlineName;
	private String address;
	private String contactEmail;

	private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");

	public Airline(String airlineName, String address, String contactEmail) {
		setAirlineName(airlineName);
		setAddress(address);
		setContactEmail(contactEmail);
	}

	public String getAirlineName() {
		return airlineName;
	}

	public void setAirlineName(String airlineName) {
		if (airlineName == null || airlineName.trim().isEmpty()) {
			throw new IllegalArgumentException("airlineName cannot be empty");
		}
		this.airlineName = airlineName.trim();
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		if (address == null || address.trim().isEmpty()) {
			throw new IllegalArgumentException("address cannot be empty");
		}
		this.address = address.trim();
	}

	public String getContactEmail() {
		return contactEmail;
	}

	public void setContactEmail(String contactEmail) {
		if (contactEmail == null || contactEmail.trim().isEmpty()) {
			throw new IllegalArgumentException("contactEmail cannot be empty");
		}
		if (!EMAIL_PATTERN.matcher(contactEmail.trim()).matches()) {
			throw new IllegalArgumentException("contactEmail is not a valid email");
		}
		this.contactEmail = contactEmail.trim();
	}

	@Override
	public String toString() {
		return "Airline{" +
				"airlineName='" + airlineName + '\'' +
				", address='" + address + '\'' +
				", contactEmail='" + contactEmail + '\'' +
				'}';
	}
}
