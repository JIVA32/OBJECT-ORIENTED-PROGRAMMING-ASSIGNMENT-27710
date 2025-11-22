public class Attendance {
	private int totalDays;
	private int presentDays;
	private int leaveDays;

	public Attendance(int totalDays, int presentDays, int leaveDays) {
		if (totalDays < 0 || presentDays < 0 || leaveDays < 0) throw new IllegalArgumentException("days must be >= 0");
		if (presentDays > totalDays) throw new IllegalArgumentException("presentDays cannot exceed totalDays");
		this.totalDays = totalDays;
		this.presentDays = presentDays;
		this.leaveDays = leaveDays;
	}

	public int getTotalDays() { return totalDays; }
	public int getPresentDays() { return presentDays; }
	public int getLeaveDays() { return leaveDays; }

	@Override
	public String toString() {
		return "Attendance{total=" + totalDays + ", present=" + presentDays + ", leave=" + leaveDays + "} " + Validator.STUDENT_ID;
	}
}

