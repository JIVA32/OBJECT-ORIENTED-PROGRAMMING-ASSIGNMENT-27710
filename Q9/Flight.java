public class Flight {
	private String flightNumber;
	private String destination;
	private String departureTime; // kept simple as String per requirements (must not be empty)

	public Flight(String flightNumber, String destination, String departureTime) {
		setFlightNumber(flightNumber);
		setDestination(destination);
		setDepartureTime(departureTime);
	}

	public String getFlightNumber() {
		return flightNumber;
	}

	public void setFlightNumber(String flightNumber) {
		if (flightNumber == null || flightNumber.trim().isEmpty()) {
			throw new IllegalArgumentException("flightNumber cannot be empty");
		}
		this.flightNumber = flightNumber.trim();
	}

	public String getDestination() {
		return destination;
	}

	public void setDestination(String destination) {
		if (destination == null || destination.trim().isEmpty()) {
			throw new IllegalArgumentException("destination cannot be empty");
		}
		this.destination = destination.trim();
	}

	public String getDepartureTime() {
		return departureTime;
	}

	public void setDepartureTime(String departureTime) {
		if (departureTime == null || departureTime.trim().isEmpty()) {
			throw new IllegalArgumentException("departureTime cannot be empty");
		}
		this.departureTime = departureTime.trim();
	}

	@Override
	public String toString() {
		return "Flight{" +
				"flightNumber='" + flightNumber + '\'' +
				", destination='" + destination + '\'' +
				", departureTime='" + departureTime + '\'' +
				'}';
	}
}
