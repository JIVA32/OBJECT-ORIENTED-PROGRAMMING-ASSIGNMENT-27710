import java.time.LocalDate;

public class Payment {
	private LocalDate paymentDate;
	private String paymentMode;

	public Payment(LocalDate paymentDate, String paymentMode) {
		setPaymentDate(paymentDate);
		setPaymentMode(paymentMode);
	}

	public LocalDate getPaymentDate() {
		return paymentDate;
	}

	public void setPaymentDate(LocalDate paymentDate) {
		if (paymentDate == null) {
			throw new IllegalArgumentException("paymentDate cannot be empty");
		}
		this.paymentDate = paymentDate;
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
		return String.format("Payment[date=%s, mode=%s]", paymentDate, paymentMode);
	}
}

