public class Seat {
	private String seatNumber;
	private String seatType; // Economy or Business

	public Seat(String seatNumber, String seatType) {
		setSeatNumber(seatNumber);
		setSeatType(seatType);
	}

	public String getSeatNumber() {
		return seatNumber;
	}

	public void setSeatNumber(String seatNumber) {
		if (seatNumber == null || seatNumber.trim().isEmpty()) {
			throw new IllegalArgumentException("seatNumber cannot be empty");
		}
		this.seatNumber = seatNumber.trim();
	}

	public String getSeatType() {
		return seatType;
	}

	public void setSeatType(String seatType) {
		if (seatType == null || seatType.trim().isEmpty()) {
			throw new IllegalArgumentException("seatType cannot be empty");
		}
		String normalized = seatType.trim();
		if (!normalized.equalsIgnoreCase("Economy") && !normalized.equalsIgnoreCase("Business")) {
			throw new IllegalArgumentException("seatType must be 'Economy' or 'Business'");
		}
		this.seatType = normalized.substring(0, 1).toUpperCase() + normalized.substring(1).toLowerCase();
	}

	@Override
	public String toString() {
		return "Seat{" +
				"seatNumber='" + seatNumber + '\'' +
				", seatType='" + seatType + '\'' +
				'}';
	}
}
