import java.time.LocalDate;

public class Rental extends Entity {
	private LocalDate rentalDate;
	private LocalDate returnDate;
	private int rentalDays; // > 0

	public Rental(int id, LocalDate rentalDate, LocalDate returnDate, int rentalDays) {
		super(id);
		setRentalDate(rentalDate);
		setReturnDate(returnDate);
		setRentalDays(rentalDays);
	}

	public LocalDate getRentalDate() {
		return rentalDate;
	}

	public void setRentalDate(LocalDate rentalDate) {
		this.rentalDate = rentalDate;
	}

	public LocalDate getReturnDate() {
		return returnDate;
	}

	public void setReturnDate(LocalDate returnDate) {
		this.returnDate = returnDate;
	}

	public int getRentalDays() {
		return rentalDays;
	}

	public void setRentalDays(int rentalDays) {
		if (rentalDays <= 0) {
			throw new IllegalArgumentException("rentalDays must be > 0");
		}
		this.rentalDays = rentalDays;
	}
}
