public class Section {
	private String sectionName;
	private String sectionCode;

	public Section(String sectionName, String sectionCode) {
		setSectionName(sectionName);
		setSectionCode(sectionCode);
	}

	public String getSectionName() {
		return sectionName;
	}

	public void setSectionName(String sectionName) {
		if (sectionName == null || sectionName.trim().isEmpty()) {
			throw new IllegalArgumentException("sectionName cannot be empty");
		}
		this.sectionName = sectionName.trim();
	}

	public String getSectionCode() {
		return sectionCode;
	}

	public void setSectionCode(String sectionCode) {
		if (sectionCode == null || sectionCode.trim().length() < 3) {
			throw new IllegalArgumentException("sectionCode must be at least 3 characters");
		}
		this.sectionCode = sectionCode.trim();
	}

	@Override
	public String toString() {
		return String.format("Section[name=%s, code=%s]", sectionName, sectionCode);
	}
}
