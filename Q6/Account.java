import java.time.LocalDateTime;

public class Account extends Entity {
	private String accountNumber;
	private String accountType;
	private double balance;

	public Account(long id, LocalDateTime createdDate, LocalDateTime updatedDate, String accountNumber, String accountType, double balance) {
		super(id, createdDate, updatedDate);
		setAccountNumber(accountNumber);
		setAccountType(accountType);
		setBalance(balance);
	}

	public String getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}

	public String getAccountType() {
		return accountType;
	}

	public void setAccountType(String accountType) {
		this.accountType = accountType;
	}

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		if (balance < 0) {
			throw new IllegalArgumentException("balance must be >= 0");
		}
		this.balance = balance;
	}

	@Override
	public String toString() {
		return "Account{" + "id=" + getId() + ", accountNumber='" + accountNumber + '\'' + ", accountType='" + accountType + '\'' + ", balance=" + balance + '}';
	}
}
