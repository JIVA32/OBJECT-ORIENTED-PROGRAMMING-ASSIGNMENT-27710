public class Payment {
	private String paymentDate;
	private String paymentMode;

	public Payment(String paymentDate, String paymentMode) {
		setPaymentDate(paymentDate);
		setPaymentMode(paymentMode);
	}

	public String getPaymentDate() {
		return paymentDate;
	}

	public void setPaymentDate(String paymentDate) {
		if (paymentDate == null || paymentDate.trim().isEmpty()) {
			throw new IllegalArgumentException("paymentDate cannot be empty");
		}
		this.paymentDate = paymentDate.trim();
	}

	public String getPaymentMode() {
		return paymentMode;
	}

	public void setPaymentMode(String paymentMode) {
		if (paymentMode == null || paymentMode.trim().isEmpty()) {
			throw new IllegalArgumentException("paymentMode cannot be empty");
		}
		this.paymentMode = paymentMode.trim();
	}

	@Override
	public String toString() {
		return "Payment{" +
				"paymentDate='" + paymentDate + '\'' +
				", paymentMode='" + paymentMode + '\'' +
				'}';
	}
}
