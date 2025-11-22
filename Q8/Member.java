public class Member {
	private String memberName;
	private int memberId;
	private String contactNumber;

	public Member(int memberId, String memberName, String contactNumber) {
		setMemberId(memberId);
		setMemberName(memberName);
		setContactNumber(contactNumber);
	}

	public String getMemberName() {
		return memberName;
	}

	public void setMemberName(String memberName) {
		if (memberName == null || memberName.trim().isEmpty()) {
			throw new IllegalArgumentException("memberName cannot be empty");
		}
		this.memberName = memberName.trim();
	}

	public int getMemberId() {
		return memberId;
	}

	public void setMemberId(int memberId) {
		if (memberId <= 0) {
			throw new IllegalArgumentException("memberId must be > 0");
		}
		this.memberId = memberId;
	}

	public String getContactNumber() {
		return contactNumber;
	}

	public void setContactNumber(String contactNumber) {
		if (!ValidationUtils.isValidPhone(contactNumber)) {
			throw new IllegalArgumentException("Invalid contact number");
		}
		this.contactNumber = contactNumber;
	}

	@Override
	public String toString() {
		return String.format("Member[id=%d, name=%s, contact=%s]", memberId, memberName, contactNumber);
	}
}
