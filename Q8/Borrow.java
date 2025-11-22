import java.time.LocalDate;

public class Borrow {
	private LocalDate borrowDate;
	private LocalDate returnDate;

	public Borrow(LocalDate borrowDate, LocalDate returnDate) {
		setBorrowDate(borrowDate);
		setReturnDate(returnDate);
	}

	public LocalDate getBorrowDate() {
		return borrowDate;
	}

	public void setBorrowDate(LocalDate borrowDate) {
		if (borrowDate == null) {
			throw new IllegalArgumentException("borrowDate cannot be empty");
		}
		this.borrowDate = borrowDate;
	}

	public LocalDate getReturnDate() {
		return returnDate;
	}

	public void setReturnDate(LocalDate returnDate) {
		if (returnDate == null) {
			throw new IllegalArgumentException("returnDate cannot be empty");
		}
		this.returnDate = returnDate;
	}

	@Override
	public String toString() {
		return String.format("Borrow[borrowDate=%s, returnDate=%s]", borrowDate, returnDate);
	}
}
