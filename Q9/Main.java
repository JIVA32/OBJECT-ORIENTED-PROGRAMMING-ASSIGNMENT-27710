import java.util.Scanner;

public class Main {
    private static final String STUDENT_ID = "27710";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.println(STUDENT_ID + " Enter airline name:");
            String airlineName = sc.nextLine();

            System.out.println(STUDENT_ID + " Enter airline address:");
            String airlineAddress = sc.nextLine();

            System.out.println(STUDENT_ID + " Enter airline contact email:");
            String contactEmail = sc.nextLine();

            Airline airline = new Airline(airlineName, airlineAddress, contactEmail);

            System.out.println(STUDENT_ID + " Enter flight number:");
            String flightNumber = sc.nextLine();

            System.out.println(STUDENT_ID + " Enter destination:");
            String destination = sc.nextLine();

            System.out.println(STUDENT_ID + " Enter departure time:");
            String departureTime = sc.nextLine();

            Flight flight = new Flight(flightNumber, destination, departureTime);

            System.out.println(STUDENT_ID + " Enter passenger name:");
            String passengerName = sc.nextLine();

            System.out.println(STUDENT_ID + " Enter passport number:");
            String passportNumber = sc.nextLine();

            System.out.println(STUDENT_ID + " Enter nationality:");
            String nationality = sc.nextLine();

            Passenger passenger = new Passenger(passengerName, passportNumber, nationality);

            System.out.println(STUDENT_ID + " Enter seat number:");
            String seatNumber = sc.nextLine();

            System.out.println(STUDENT_ID + " Enter seat type (Economy/Business):");
            String seatType = sc.nextLine();

            Seat seat = new Seat(seatNumber, seatType);

            System.out.println(STUDENT_ID + " Enter ticket number:");
            String ticketNumber = sc.nextLine();

            System.out.println(STUDENT_ID + " Enter ticket price (>0):");
            double price = Double.parseDouble(sc.nextLine());

            Ticket ticket = new Ticket(ticketNumber, price);

            System.out.println(STUDENT_ID + " Enter baggage weight (kg):");
            double weight = Double.parseDouble(sc.nextLine());

            System.out.println(STUDENT_ID + " Enter baggage fee (>=0):");
            double fee = Double.parseDouble(sc.nextLine());

            Baggage baggage = new Baggage(weight, fee);

            System.out.println(STUDENT_ID + " Enter payment date:");
            String paymentDate = sc.nextLine();

            System.out.println(STUDENT_ID + " Enter payment mode:");
            String paymentMode = sc.nextLine();

            Payment payment = new Payment(paymentDate, paymentMode);

            TicketRecord record = new TicketRecord(ticket, baggage);
            Invoice invoice = record.generateInvoice();

            System.out.println(STUDENT_ID + " Created Airline: " + airline);
            System.out.println(STUDENT_ID + " Created Flight: " + flight);
            System.out.println(STUDENT_ID + " Created Passenger: " + passenger);
            System.out.println(STUDENT_ID + " Created Seat: " + seat);
            System.out.println(STUDENT_ID + " Created Ticket: " + ticket);
            System.out.println(STUDENT_ID + " Created Baggage: " + baggage);
            System.out.println(STUDENT_ID + " Created Payment: " + payment);
            System.out.println(STUDENT_ID + " Generated Invoice: " + invoice);

        } catch (Exception e) {
            System.out.println(STUDENT_ID + " Error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}
