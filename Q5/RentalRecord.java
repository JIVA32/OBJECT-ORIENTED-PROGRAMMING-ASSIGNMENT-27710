public class RentalRecord {
	private Rental rental;
	private Charge charge;
	private Payment payment;
	private Invoice invoice;

	public RentalRecord(Rental rental, Charge charge, Payment payment) {
		this.rental = rental;
		this.charge = charge;
		this.payment = payment;
		this.invoice = new Invoice(calculateTotalCharge());
	}

	public double calculateTotalCharge() {
		return charge.getRentalCharge() + charge.getPenaltyCharge();
	}

	public Rental getRental() {
		return rental;
	}

	public Charge getCharge() {
		return charge;
	}

	public Payment getPayment() {
		return payment;
	}

	public Invoice getInvoice() {
		return invoice;
	}
}
