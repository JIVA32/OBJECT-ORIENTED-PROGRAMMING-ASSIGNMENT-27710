public class Library {
	private String libraryName;
	private String location;
	private String phoneNumber;

	public Library(String libraryName, String location, String phoneNumber) {
		setLibraryName(libraryName);
		setLocation(location);
		setPhoneNumber(phoneNumber);
	}

	public String getLibraryName() {
		return libraryName;
	}

	public void setLibraryName(String libraryName) {
		if (libraryName == null || libraryName.trim().isEmpty()) {
			throw new IllegalArgumentException("libraryName cannot be empty");
		}
		this.libraryName = libraryName.trim();
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		if (location == null || location.trim().isEmpty()) {
			throw new IllegalArgumentException("location cannot be empty");
		}
		this.location = location.trim();
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) {
		if (!ValidationUtils.isValidPhone(phoneNumber)) {
			throw new IllegalArgumentException("Invalid phone number");
		}
		this.phoneNumber = phoneNumber;
	}

	@Override
	public String toString() {
		return String.format("Library[name=%s, location=%s, phone=%s]", libraryName, location, phoneNumber);
	}
}
