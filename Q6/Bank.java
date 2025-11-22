import java.time.LocalDateTime;

public class Bank extends Entity {
	private String bankName;
	private String branchCode;
	private String address;

	public Bank(long id, LocalDateTime createdDate, LocalDateTime updatedDate, String bankName, String branchCode, String address) {
		super(id, createdDate, updatedDate);
		setBankName(bankName);
		setBranchCode(branchCode);
		setAddress(address);
	}

	public String getBankName() {
		return bankName;
	}

	public void setBankName(String bankName) {
		this.bankName = bankName;
	}

	public String getBranchCode() {
		return branchCode;
	}

	public void setBranchCode(String branchCode) {
		if (branchCode == null || branchCode.length() < 3) {
			throw new IllegalArgumentException("branchCode must be at least 3 characters");
		}
		this.branchCode = branchCode;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	@Override
	public String toString() {
		return "Bank{" + "id=" + getId() + ", bankName='" + bankName + '\'' + ", branchCode='" + branchCode + '\'' + ", address='" + address + '\'' + '}';
	}
}
