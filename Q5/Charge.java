public class Charge {
	private double rentalCharge; // >= 0
	private double penaltyCharge; // >= 0

	public Charge(double rentalCharge, double penaltyCharge) {
		setRentalCharge(rentalCharge);
		setPenaltyCharge(penaltyCharge);
	}

	public double getRentalCharge() {
		return rentalCharge;
	}

	public void setRentalCharge(double rentalCharge) {
		if (rentalCharge < 0) {
			throw new IllegalArgumentException("rentalCharge must be >= 0");
		}
		this.rentalCharge = rentalCharge;
	}

	public double getPenaltyCharge() {
		return penaltyCharge;
	}

	public void setPenaltyCharge(double penaltyCharge) {
		if (penaltyCharge < 0) {
			throw new IllegalArgumentException("penaltyCharge must be >= 0");
		}
		this.penaltyCharge = penaltyCharge;
	}
}
