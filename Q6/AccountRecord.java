import java.time.LocalDateTime;

public class AccountRecord extends Entity {
	private double loanAmount;
	private double interestRate;
	private double duration;

	public AccountRecord(long id, LocalDateTime createdDate, LocalDateTime updatedDate, double loanAmount, double interestRate, double duration) {
		super(id, createdDate, updatedDate);
		setLoanAmount(loanAmount);
		setInterestRate(interestRate);
		setDuration(duration);
	}

	public double getLoanAmount() {
		return loanAmount;
	}

	public void setLoanAmount(double loanAmount) {
		if (loanAmount <= 0) {
			throw new IllegalArgumentException("loanAmount must be > 0");
		}
		this.loanAmount = loanAmount;
	}

	public double getInterestRate() {
		return interestRate;
	}

	public void setInterestRate(double interestRate) {
		if (interestRate <= 0) {
			throw new IllegalArgumentException("interestRate must be > 0");
		}
		this.interestRate = interestRate;
	}

	public double getDuration() {
		return duration;
	}

	public void setDuration(double duration) {
		if (duration <= 0) {
			throw new IllegalArgumentException("duration must be > 0");
		}
		this.duration = duration;
	}

	public double calculateInterest() {
		return (loanAmount * interestRate * duration) / 100.0;
	}

	@Override
	public String toString() {
		return "AccountRecord{" + "id=" + getId() + ", loanAmount=" + loanAmount + ", interestRate=" + interestRate + ", duration=" + duration + '}';
	}
}
