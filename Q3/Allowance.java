public class Allowance {
	private double housingAllowance;
	private double transportAllowance;

	public Allowance(double housingAllowance, double transportAllowance) {
		if (housingAllowance < 0 || transportAllowance < 0) throw new IllegalArgumentException("allowances must be >= 0");
		this.housingAllowance = housingAllowance;
		this.transportAllowance = transportAllowance;
	}

	public double getHousingAllowance() { return housingAllowance; }
	public double getTransportAllowance() { return transportAllowance; }

	public double totalAllowances() { return housingAllowance + transportAllowance; }

	@Override
	public String toString() {
		return "Allowance{housing=" + housingAllowance + ", transport=" + transportAllowance + "} " + Validator.STUDENT_ID;
	}
}

