public final class OrderRecord {
	private double price;
	private double shippingCost;

	public OrderRecord(double price, double shippingCost) {
		if (price <= 0) {
			throw new IllegalArgumentException("Price must be greater than 0");
		}
		if (shippingCost < 0) {
			throw new IllegalArgumentException("Shipping cost must be >= 0");
		}
		this.price = price;
		this.shippingCost = shippingCost;
	}

	public double calculateTotalAmount() {
		return price + shippingCost;
	}
}
