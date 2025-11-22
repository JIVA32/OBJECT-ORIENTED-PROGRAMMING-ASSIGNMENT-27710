public class Baggage {
	private double baggageWeight;
	private double baggageFee;

	public Baggage(double baggageWeight, double baggageFee) {
		setBaggageWeight(baggageWeight);
		setBaggageFee(baggageFee);
	}

	public double getBaggageWeight() {
		return baggageWeight;
	}

	public void setBaggageWeight(double baggageWeight) {
		if (baggageWeight < 0) {
			throw new IllegalArgumentException("baggageWeight cannot be negative");
		}
		this.baggageWeight = baggageWeight;
	}

	public double getBaggageFee() {
		return baggageFee;
	}

	public void setBaggageFee(double baggageFee) {
		if (baggageFee < 0) {
			throw new IllegalArgumentException("baggageFee cannot be negative");
		}
		this.baggageFee = baggageFee;
	}

	@Override
	public String toString() {
		return "Baggage{" +
				"baggageWeight=" + baggageWeight +
				", baggageFee=" + baggageFee +
				'}';
	}
}
