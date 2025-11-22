public class Invoice {
	private double totalCharge; // > 0

	public Invoice(double totalCharge) {
		setTotalCharge(totalCharge);
	}

	public double getTotalCharge() {
		return totalCharge;
	}

	public void setTotalCharge(double totalCharge) {
		if (totalCharge <= 0) {
			throw new IllegalArgumentException("totalCharge must be > 0");
		}
		this.totalCharge = totalCharge;
	}
}
