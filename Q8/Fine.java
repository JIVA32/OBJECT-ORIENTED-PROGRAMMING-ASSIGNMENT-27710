public class Fine {
	private double fineAmount;
	private int daysLate;

	public Fine(double fineAmount, int daysLate) {
		setFineAmount(fineAmount);
		setDaysLate(daysLate);
	}

	public double getFineAmount() {
		return fineAmount;
	}

	public void setFineAmount(double fineAmount) {
		if (fineAmount < 0) {
			throw new IllegalArgumentException("fineAmount must be >= 0");
		}
		this.fineAmount = fineAmount;
	}

	public int getDaysLate() {
		return daysLate;
	}

	public void setDaysLate(int daysLate) {
		if (daysLate < 0) {
			throw new IllegalArgumentException("daysLate must be >= 0");
		}
		this.daysLate = daysLate;
	}

	@Override
	public String toString() {
		return String.format("Fine[amount=%.2f, daysLate=%d]", fineAmount, daysLate);
	}
}
