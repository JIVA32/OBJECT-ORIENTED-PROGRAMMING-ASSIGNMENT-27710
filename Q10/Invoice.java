public class Invoice {
	private double totalAmount;

	public Invoice(double totalAmount) {
		if (totalAmount <= 0) {
			throw new IllegalArgumentException("Total amount must be greater than 0");
		}
		this.totalAmount = totalAmount;
	}

	public double getTotalAmount() { return totalAmount; }
}
