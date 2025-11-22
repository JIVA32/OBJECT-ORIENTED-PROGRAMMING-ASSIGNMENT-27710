public class Passenger {
	private String passengerName;
	private String passportNumber;
	private String nationality;

	public Passenger(String passengerName, String passportNumber, String nationality) {
		setPassengerName(passengerName);
		setPassportNumber(passportNumber);
		setNationality(nationality);
	}

	public String getPassengerName() {
		return passengerName;
	}

	public void setPassengerName(String passengerName) {
		if (passengerName == null || passengerName.trim().isEmpty()) {
			throw new IllegalArgumentException("passengerName cannot be empty");
		}
		this.passengerName = passengerName.trim();
	}

	public String getPassportNumber() {
		return passportNumber;
	}

	public void setPassportNumber(String passportNumber) {
		if (passportNumber == null || passportNumber.trim().isEmpty()) {
			throw new IllegalArgumentException("passportNumber cannot be empty");
		}
		this.passportNumber = passportNumber.trim();
	}

	public String getNationality() {
		return nationality;
	}

	public void setNationality(String nationality) {
		if (nationality == null || nationality.trim().isEmpty()) {
			throw new IllegalArgumentException("nationality cannot be empty");
		}
		this.nationality = nationality.trim();
	}

	@Override
	public String toString() {
		return "Passenger{" +
				"passengerName='" + passengerName + '\'' +
				", passportNumber='" + passportNumber + '\'' +
				", nationality='" + nationality + '\'' +
				'}';
	}
}
