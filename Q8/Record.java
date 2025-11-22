public class Record {
	private double totalFine;

	public Record(double totalFine) {
		setTotalFine(totalFine);
	}

	public double getTotalFine() {
		return totalFine;
	}

	public void setTotalFine(double totalFine) {
		if (totalFine <= 0) {
			throw new IllegalArgumentException("totalFine must be > 0");
		}
		this.totalFine = totalFine;
	}

	@Override
	public String toString() {
		return String.format("Record[totalFine=%.2f]", totalFine);
	}
}
