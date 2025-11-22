import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    private static final String STUDENT_ID = "27710";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.println("--- Company ---");
            System.out.print("Company id (int): ");
            int compId = Integer.parseInt(sc.nextLine());
            System.out.print("Company name: ");
            String compName = sc.nextLine();
            System.out.print("Address: ");
            String address = sc.nextLine();
            System.out.print("Phone (10 digits): ");
            String phone = sc.nextLine();
            Company company = new Company(compId, compName, address, phone);
            System.out.println("Created Company: " + company.getCompanyName() + " " + STUDENT_ID);

            System.out.println("\n--- Branch ---");
            System.out.print("Branch id (int): ");
            int branchId = Integer.parseInt(sc.nextLine());
            System.out.print("Branch name: ");
            String branchName = sc.nextLine();
            System.out.print("Location code (>=3 chars): ");
            String location = sc.nextLine();
            Branch branch = new Branch(branchId, branchName, location);
            System.out.println("Created Branch: " + branch.getBranchName() + " " + STUDENT_ID);

            System.out.println("\n--- Vehicle ---");
            System.out.print("Vehicle id (int): ");
            int vehicleId = Integer.parseInt(sc.nextLine());
            System.out.print("Vehicle type: ");
            String vType = sc.nextLine();
            System.out.print("Registration number: ");
            String reg = sc.nextLine();
            System.out.print("Daily rate (>0): ");
            double rate = Double.parseDouble(sc.nextLine());
            Vehicle vehicle = new Vehicle(vehicleId, vType, reg, rate);
            System.out.println("Created Vehicle: " + vehicle.getRegistrationNumber() + " " + STUDENT_ID);

            System.out.println("\n--- Customer ---");
            System.out.print("Customer id (int): ");
            int custId = Integer.parseInt(sc.nextLine());
            System.out.print("Customer name: ");
            String custName = sc.nextLine();
            System.out.print("License number: ");
            String license = sc.nextLine();
            System.out.print("Contact number: ");
            String contact = sc.nextLine();
            Customer customer = new Customer(custId, custName, license, contact);
            System.out.println("Created Customer: " + customer.getCustomerName() + " " + STUDENT_ID);

            System.out.println("\n--- Rental ---");
            System.out.print("Rental id (int): ");
            int rentalId = Integer.parseInt(sc.nextLine());
            System.out.print("Rental date (YYYY-MM-DD): ");
            LocalDate rDate = LocalDate.parse(sc.nextLine());
            System.out.print("Return date (YYYY-MM-DD): ");
            LocalDate retDate = LocalDate.parse(sc.nextLine());
            System.out.print("Rental days (>0): ");
            int days = Integer.parseInt(sc.nextLine());
            Rental rental = new Rental(rentalId, rDate, retDate, days);
            System.out.println("Created Rental for days: " + rental.getRentalDays() + " " + STUDENT_ID);

            System.out.println("\n--- Charges ---");
            System.out.print("Rental charge (>=0): ");
            double rentalCharge = Double.parseDouble(sc.nextLine());
            System.out.print("Penalty charge (>=0): ");
            double penalty = Double.parseDouble(sc.nextLine());
            Charge charge = new Charge(rentalCharge, penalty);
            System.out.println("Created Charge: rental=" + charge.getRentalCharge() + ", penalty=" + charge.getPenaltyCharge() + " " + STUDENT_ID);

            System.out.println("\n--- Payment ---");
            System.out.print("Payment mode: ");
            String mode = sc.nextLine();
            System.out.print("Transaction id: ");
            String tx = sc.nextLine();
            Payment payment = new Payment(mode, tx);
            System.out.println("Created Payment: " + payment.getPaymentMode() + " tx=" + payment.getTransactionId() + " " + STUDENT_ID);

            RentalRecord record = new RentalRecord(rental, charge, payment);
            System.out.println("\n--- Invoice ---");
            Invoice invoice = record.getInvoice();
            System.out.println("Total charge: " + invoice.getTotalCharge() + " " + STUDENT_ID);

            System.out.println("\nCalculation from RentalRecord: " + record.calculateTotalCharge() + " " + STUDENT_ID);
        } catch (Exception ex) {
            System.out.println("Error: " + ex.getMessage() + " " + STUDENT_ID);
        } finally {
            sc.close();
        }
    }
}
