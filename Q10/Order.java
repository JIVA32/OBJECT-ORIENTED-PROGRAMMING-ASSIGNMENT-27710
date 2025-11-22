public class Order {
	private String orderDate;
	private String orderId;

	public Order(String orderDate, String orderId) {
		if (orderDate == null || orderDate.isEmpty()) {
			throw new IllegalArgumentException("Order date cannot be empty");
		}
		if (orderId == null || orderId.isEmpty()) {
			throw new IllegalArgumentException("Order ID cannot be empty");
		}
		this.orderDate = orderDate;
		this.orderId = orderId;
	}

	public String getOrderDate() { return orderDate; }
	public String getOrderId() { return orderId; }
}
