import java.time.LocalDateTime;

public class Payment extends Entity {
	private double paymentAmount;
	private LocalDateTime paymentDate;

	public Payment(long id, LocalDateTime createdDate, LocalDateTime updatedDate, double paymentAmount, LocalDateTime paymentDate) {
		super(id, createdDate, updatedDate);
		setPaymentAmount(paymentAmount);
		setPaymentDate(paymentDate);
	}

	public double getPaymentAmount() {
		return paymentAmount;
	}

	public void setPaymentAmount(double paymentAmount) {
		if (paymentAmount <= 0) {
			throw new IllegalArgumentException("paymentAmount must be > 0");
		}
		this.paymentAmount = paymentAmount;
	}

	public LocalDateTime getPaymentDate() {
		return paymentDate;
	}

	public void setPaymentDate(LocalDateTime paymentDate) {
		this.paymentDate = paymentDate;
	}

	@Override
	public String toString() {
		return "Payment{" + "id=" + getId() + ", amount=" + paymentAmount + ", date=" + paymentDate + '}';
	}
}
