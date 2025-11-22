public class TicketRecord {
	private Ticket ticket;
	private Baggage baggage;

	public TicketRecord(Ticket ticket, Baggage baggage) {
		if (ticket == null) throw new IllegalArgumentException("ticket cannot be null");
		if (baggage == null) throw new IllegalArgumentException("baggage cannot be null");
		this.ticket = ticket;
		this.baggage = baggage;
	}

	// final: generateInvoice() = price + baggageFee
	public Invoice generateInvoice() {
		double total = ticket.getPrice() + baggage.getBaggageFee();
		return new Invoice(total);
	}

	public Ticket getTicket() {
		return ticket;
	}

	public Baggage getBaggage() {
		return baggage;
	}
}
