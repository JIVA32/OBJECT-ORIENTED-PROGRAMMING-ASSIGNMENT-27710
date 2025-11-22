public class Vehicle extends Entity {
	private String vehicleType;
	private String registrationNumber;
	private double dailyRate; // > 0

	public Vehicle(int id, String vehicleType, String registrationNumber, double dailyRate) {
		super(id);
		setVehicleType(vehicleType);
		setRegistrationNumber(registrationNumber);
		setDailyRate(dailyRate);
	}

	public String getVehicleType() {
		return vehicleType;
	}

	public void setVehicleType(String vehicleType) {
		this.vehicleType = vehicleType;
	}

	public String getRegistrationNumber() {
		return registrationNumber;
	}

	public void setRegistrationNumber(String registrationNumber) {
		this.registrationNumber = registrationNumber;
	}

	public double getDailyRate() {
		return dailyRate;
	}

	public void setDailyRate(double dailyRate) {
		if (dailyRate <= 0) {
			throw new IllegalArgumentException("dailyRate must be > 0");
		}
		this.dailyRate = dailyRate;
	}
}
