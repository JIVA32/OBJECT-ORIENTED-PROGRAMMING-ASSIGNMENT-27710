public class Shipping {
	private String shippingAddress;
	private double shippingCost;

	public Shipping(String shippingAddress, double shippingCost) {
		if (shippingAddress == null || shippingAddress.isEmpty()) {
			throw new IllegalArgumentException("Shipping address cannot be empty");
		}
		if (shippingCost < 0) {
			throw new IllegalArgumentException("Shipping cost must be >= 0");
		}
		this.shippingAddress = shippingAddress;
		this.shippingCost = shippingCost;
	}

	public String getShippingAddress() { return shippingAddress; }
	public double getShippingCost() { return shippingCost; }
}
