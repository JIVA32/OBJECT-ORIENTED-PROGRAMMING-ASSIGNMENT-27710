public class Branch extends Entity {
	private String branchName;
	private String locationCode; // code >= 3 chars

	public Branch(int id, String branchName, String locationCode) {
		super(id);
		setBranchName(branchName);
		setLocationCode(locationCode);
	}

	public String getBranchName() {
		return branchName;
	}

	public void setBranchName(String branchName) {
		this.branchName = branchName;
	}

	public String getLocationCode() {
		return locationCode;
	}

	public void setLocationCode(String locationCode) {
		if (locationCode == null || locationCode.length() < 3) {
			throw new IllegalArgumentException("locationCode must be at least 3 characters");
		}
		this.locationCode = locationCode;
	}
}
