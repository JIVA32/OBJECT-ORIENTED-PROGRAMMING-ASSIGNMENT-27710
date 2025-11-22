import java.time.LocalDate;

public class Payment {
	private int paymentId;
	private LocalDate createdDate;
	private LocalDate updatedDate;
	private double paymentAmount;
	private LocalDate paymentDate;

	public Payment(int paymentId, LocalDate createdDate, LocalDate updatedDate, double paymentAmount, LocalDate paymentDate) {
		this.paymentId = paymentId;
		this.createdDate = createdDate;
		this.updatedDate = updatedDate;
		this.paymentAmount = paymentAmount;
		this.paymentDate = paymentDate;
	}

	@Override
	public String toString() {
		return "Payment{amount=" + paymentAmount + ", date=" + paymentDate + "}";
	}
}
