import java.time.LocalDateTime;

public class Deposit extends Entity {
	private double depositAmount;
	private LocalDateTime depositDate;

	public Deposit(long id, LocalDateTime createdDate, LocalDateTime updatedDate, double depositAmount, LocalDateTime depositDate) {
		super(id, createdDate, updatedDate);
		setDepositAmount(depositAmount);
		setDepositDate(depositDate);
	}

	public double getDepositAmount() {
		return depositAmount;
	}

	public void setDepositAmount(double depositAmount) {
		if (depositAmount <= 0) {
			throw new IllegalArgumentException("depositAmount must be > 0");
		}
		this.depositAmount = depositAmount;
	}

	public LocalDateTime getDepositDate() {
		return depositDate;
	}

	public void setDepositDate(LocalDateTime depositDate) {
		this.depositDate = depositDate;
	}

	@Override
	public String toString() {
		return "Deposit{" + "id=" + getId() + ", amount=" + depositAmount + ", date=" + depositDate + '}';
	}
}
