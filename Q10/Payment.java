public class Payment {
	private String paymentMethod;
	private String paymentStatus;

	public Payment(String paymentMethod, String paymentStatus) {
		if (paymentMethod == null || paymentMethod.isEmpty()) {
			throw new IllegalArgumentException("Payment method cannot be empty");
		}
		if (paymentStatus == null || paymentStatus.isEmpty()) {
			throw new IllegalArgumentException("Payment status cannot be empty");
		}
		this.paymentMethod = paymentMethod;
		this.paymentStatus = paymentStatus;
	}

	public String getPaymentMethod() { return paymentMethod; }
	public String getPaymentStatus() { return paymentStatus; }
}
