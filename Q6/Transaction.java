import java.time.LocalDateTime;

public class Transaction extends Entity {
	private String transactionId;
	private String transactionType;
	private double amount;
	private LocalDateTime transactionDate;

	public Transaction(long id, LocalDateTime createdDate, LocalDateTime updatedDate, String transactionId, String transactionType, double amount, LocalDateTime transactionDate) {
		super(id, createdDate, updatedDate);
		setTransactionId(transactionId);
		setTransactionType(transactionType);
		setAmount(amount);
		setTransactionDate(transactionDate);
	}

	public String getTransactionId() {
		return transactionId;
	}

	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
	}

	public String getTransactionType() {
		return transactionType;
	}

	public void setTransactionType(String transactionType) {
		this.transactionType = transactionType;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		if (amount <= 0) {
			throw new IllegalArgumentException("amount must be > 0");
		}
		this.amount = amount;
	}

	public LocalDateTime getTransactionDate() {
		return transactionDate;
	}

	public void setTransactionDate(LocalDateTime transactionDate) {
		this.transactionDate = transactionDate;
	}

	@Override
	public String toString() {
		return "Transaction{" + "id=" + getId() + ", txId='" + transactionId + '\'' + ", type='" + transactionType + '\'' + ", amount=" + amount + '}';
	}
}
