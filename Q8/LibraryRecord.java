public class LibraryRecord {
	private Fine fine;

	public LibraryRecord(Fine fine) {
		if (fine == null) throw new IllegalArgumentException("fine cannot be null");
		this.fine = fine;
	}

	public Fine getFine() {
		return fine;
	}

	public void setFine(Fine fine) {
		if (fine == null) throw new IllegalArgumentException("fine cannot be null");
		this.fine = fine;
	}

	// final — calculateFine() = fineAmount × daysLate
	public double calculateFine() {
		return fine.getFineAmount() * fine.getDaysLate();
	}

	@Override
	public String toString() {
		return String.format("LibraryRecord[calculatedFine=%.2f]", calculateFine());
	}
}
