public class Invoice {
	private double totalFare;

	public Invoice(double totalFare) {
		setTotalFare(totalFare);
	}

	public double getTotalFare() {
		return totalFare;
	}

	public void setTotalFare(double totalFare) {
		if (totalFare <= 0) {
			throw new IllegalArgumentException("totalFare must be > 0");
		}
		this.totalFare = totalFare;
	}

	@Override
	public String toString() {
		return "Invoice{" +
				"totalFare=" + totalFare +
				'}';
	}
}
