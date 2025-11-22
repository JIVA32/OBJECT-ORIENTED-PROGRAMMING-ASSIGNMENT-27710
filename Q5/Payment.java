public class Payment {
	private String paymentMode;
	private String transactionId; // not empty

	public Payment(String paymentMode, String transactionId) {
		setPaymentMode(paymentMode);
		setTransactionId(transactionId);
	}

	public String getPaymentMode() {
		return paymentMode;
	}

	public void setPaymentMode(String paymentMode) {
		this.paymentMode = paymentMode;
	}

	public String getTransactionId() {
		return transactionId;
	}

	public void setTransactionId(String transactionId) {
		if (transactionId == null || transactionId.trim().isEmpty()) {
			throw new IllegalArgumentException("transactionId must not be empty");
		}
		this.transactionId = transactionId;
	}
}
