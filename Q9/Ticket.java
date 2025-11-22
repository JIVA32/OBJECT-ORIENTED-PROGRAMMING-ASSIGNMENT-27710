public class Ticket {
	private String ticketNumber;
	private double price;

	public Ticket(String ticketNumber, double price) {
		setTicketNumber(ticketNumber);
		setPrice(price);
	}

	public String getTicketNumber() {
		return ticketNumber;
	}

	public void setTicketNumber(String ticketNumber) {
		if (ticketNumber == null || ticketNumber.trim().isEmpty()) {
			throw new IllegalArgumentException("ticketNumber cannot be empty");
		}
		this.ticketNumber = ticketNumber.trim();
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		if (price <= 0) {
			throw new IllegalArgumentException("price must be > 0");
		}
		this.price = price;
	}

	@Override
	public String toString() {
		return "Ticket{" +
				"ticketNumber='" + ticketNumber + '\'' +
				", price=" + price +
				'}';
	}
}
