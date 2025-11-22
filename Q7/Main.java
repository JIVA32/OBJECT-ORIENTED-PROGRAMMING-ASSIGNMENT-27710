import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {
    public static final String STUDENT_ID = "27710";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            printWithId("Welcome to the Real Estate Input Program. Enter the requested values.");

            LocalDate today = LocalDate.now();

            // Read Agency
            printWithId("---- Agency ----");
            int agencyId = readInt(scanner, "Agency ID (integer > 0): ");
            String agencyName = readNonEmptyString(scanner, "Agency name: ");
            String agencyLocation = readNonEmptyString(scanner, "Agency location: ");
            String agencyPhone = readValidatedPhone(scanner, "Agency phone (e.g. +250788123456): ");

            Agency agency = new Agency(agencyId, today, today, agencyName, agencyLocation, agencyPhone);

            // Read Agent
            printWithId("---- Agent ----");
            int agentId = readInt(scanner, "Agent ID (integer > 0): ");
            String agentName = readNonEmptyString(scanner, "Agent name: ");
            String agentEmail = readValidatedEmail(scanner, "Agent email: ");
            String agentLicense = readNonEmptyString(scanner, "Agent license number: ");

            Agent agent = new Agent(agentId, today, today, agentName, agentEmail, agentLicense);

            // Read Property
            printWithId("---- Property ----");
            int propertyId = readInt(scanner, "Property ID (integer > 0): ");
            String propertyCode = readNonEmptyString(scanner, "Property code: ");
            String propertyType = readNonEmptyString(scanner, "Property type (e.g. House): ");
            double propertyPrice = readPositiveDouble(scanner, "Property price (number > 0): ");

            Property property = new Property(propertyId, today, today, propertyCode, propertyType, propertyPrice);

            // Read Seller
            printWithId("---- Seller ----");
            int sellerId = readInt(scanner, "Seller ID (integer > 0): ");
            String sellerName = readNonEmptyString(scanner, "Seller name: ");
            String sellerContact = readValidatedPhone(scanner, "Seller contact phone: ");

            Seller seller = new Seller(sellerId, sellerName, sellerContact);

            // Read Buyer
            printWithId("---- Buyer ----");
            int buyerId = readInt(scanner, "Buyer ID (integer > 0): ");
            String buyerName = readNonEmptyString(scanner, "Buyer name: ");
            String buyerEmail = readValidatedEmail(scanner, "Buyer email: ");

            Buyer buyer = new Buyer(buyerId, today, today, buyerName, buyerEmail);

            // Read Agreement
            printWithId("---- Agreement ----");
            int agreementId = readInt(scanner, "Agreement ID (integer > 0): ");
            LocalDate agreementDate = readDateOrDefault(scanner, "Agreement date (yyyy-MM-dd) or Enter for today: ", today);
            String agreementTerms = readNonEmptyString(scanner, "Agreement terms (short text): ");

            Agreement agreement = new Agreement(agreementId, today, today, agreementDate, agreementTerms);

            // Read Payment
            printWithId("---- Payment ----");
            int paymentId = readInt(scanner, "Payment ID (integer > 0): ");
            double paymentAmount = readPositiveDouble(scanner, "Payment amount (number > 0): ");
            LocalDate paymentDate = readDateOrDefault(scanner, "Payment date (yyyy-MM-dd) or Enter for today: ", today);

            Payment payment = new Payment(paymentId, today, today, paymentAmount, paymentDate);

            // Read Commission
            printWithId("---- Commission ----");
            int commissionId = readInt(scanner, "Commission ID (integer > 0): ");
            double commissionRate = readNonNegativeDouble(scanner, "Commission rate (percentage, e.g. 3.5): ");

            Commission commission = new Commission(commissionId, today, today, commissionRate);

            // Create record and compute
            RealEstateRecord record = new RealEstateRecord(allocateIdIfZero(9, propertyId), today, today, property, commission);
            double computed = record.calculateCommission();
            commission.setCommissionAmount(computed);

            // Print outputs
            printWithId("Agency: " + agency);
            printWithId("Agent: " + agent);
            printWithId("Property: " + property);
            printWithId("Seller: " + seller);
            printWithId("Buyer: " + buyer);
            printWithId("Agreement: " + agreement);
            printWithId("Payment: " + payment);
            printWithId("Commission Rate: " + commission.getCommissionRate() + "%");
            printWithId("Calculated Commission Amount: " + commission.getCommissionAmount());

            printWithId("Done. Thank you.");
        } finally {
            scanner.close();
        }
    }

    private static int allocateIdIfZero(int defaultId, int provided) {
        return (provided > 0) ? provided : defaultId;
    }

    private static void printWithId(String s) {
        System.out.println(s + " " + STUDENT_ID);
    }

    // ---- Input helpers ----
    private static String readNonEmptyString(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            if (!line.isEmpty()) return line;
            System.out.println("Value cannot be empty. Please try again.");
        }
    }

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                int v = Integer.parseInt(line);
                if (v <= 0) {
                    System.out.println("Must be an integer > 0.");
                    continue;
                }
                return v;
            } catch (NumberFormatException e) {
                System.out.println("Invalid integer. Please try again.");
            }
        }
    }

    private static double readPositiveDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                double v = Double.parseDouble(line);
                if (v <= 0) {
                    System.out.println("Value must be > 0.");
                    continue;
                }
                return v;
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please try again.");
            }
        }
    }

    private static double readNonNegativeDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                double v = Double.parseDouble(line);
                if (v < 0) {
                    System.out.println("Value must be >= 0.");
                    continue;
                }
                return v;
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please try again.");
            }
        }
    }

    private static LocalDate readDateOrDefault(Scanner scanner, String prompt, LocalDate defaultDate) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) return defaultDate;
            try {
                return LocalDate.parse(line);
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date format. Use yyyy-MM-dd. Try again.");
            }
        }
    }

    private static String readValidatedEmail(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String email = scanner.nextLine().trim();
            if (ValidationUtils.isValidEmail(email)) return email;
            System.out.println("Invalid email format. Try again.");
        }
    }

    private static String readValidatedPhone(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String phone = scanner.nextLine().trim();
            if (ValidationUtils.isValidPhone(phone)) return phone;
            System.out.println("Invalid phone format. Use digits and optional +, length 7-15. Try again.");
        }
    }

// ...existing code...
}

// RealEstateRecord class with calculateCommission method
class RealEstateRecord {
    private int id;
    private java.time.LocalDate createdAt;
    private java.time.LocalDate updatedAt;
    private Property property;
    private Commission commission;

    public RealEstateRecord(int id, java.time.LocalDate createdAt, java.time.LocalDate updatedAt, Property property, Commission commission) {
        this.id = id;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.property = property;
        this.commission = commission;
    }

    public java.time.LocalDate getUpdatedAt() {
        return updatedAt;
    }

    // Calculates commission amount based on property price and commission rate
    public double calculateCommission() {
        if (property == null || commission == null) return 0.0;
        return property.getPrice() * (commission.getCommissionRate() / 100.0);
    }

    @Override
    public String toString() {
        return "RealEstateRecord{id=" + id + ", createdAt=" + createdAt + ", updatedAt=" + updatedAt +
                ", property=" + property + ", commission=" + commission + "}";
    }
}

// Property class matching the constructor used in Main
class Property {
    private int id;
    private java.time.LocalDate createdAt;
    private java.time.LocalDate updatedAt;
    private String code;
    private String type;
    private double price;

    public Property(int id, java.time.LocalDate createdAt, java.time.LocalDate updatedAt, String code, String type, double price) {
        this.id = id;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.code = code;
        this.type = type;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public java.time.LocalDate getCreatedAt() {
        return createdAt;
    }

    public java.time.LocalDate getUpdatedAt() {
        return updatedAt;
    }

    public String getCode() {
        return code;
    }

    public String getType() {
        return type;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return "Property{id=" + id + ", code='" + code + "', type='" + type + "', price=" + price + "}";
    }
}

// Agency class matching the constructor used in Main
class Agency {
    private int id;
    private java.time.LocalDate createdAt;
    private java.time.LocalDate updatedAt;
    private String name;
    private String location;
    private String phone;

    public Agency(int id, java.time.LocalDate createdAt, java.time.LocalDate updatedAt, String name, String location, String phone) {
        this.id = id;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.name = name;
        this.location = location;
        this.phone = phone;
    }

    public int getId() {
        return id;
    }

    public java.time.LocalDate getCreatedAt() {
        return createdAt;
    }

    public java.time.LocalDate getUpdatedAt() {
        return updatedAt;
    }

    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }

    public String getPhone() {
        return phone;
    }

    @Override
    public String toString() {
        return "Agency{id=" + id + ", name='" + name + "', location='" + location + "', phone='" + phone + "'}";
    }
}

// Agent class matching the constructor used in Main
class Agent {
    private int id;
    private java.time.LocalDate createdAt;
    private java.time.LocalDate updatedAt;
    private String name;
    private String email;
    private String licenseNumber;

    public Agent(int id, java.time.LocalDate createdAt, java.time.LocalDate updatedAt, String name, String email, String licenseNumber) {
        this.id = id;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.name = name;
        this.email = email;
        this.licenseNumber = licenseNumber;
    }

    public int getId() {
        return id;
    }

    public java.time.LocalDate getCreatedAt() {
        return createdAt;
    }

    public java.time.LocalDate getUpdatedAt() {
        return updatedAt;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    @Override
    public String toString() {
        return "Agent{id=" + id + ", name='" + name + "', email='" + email + "', licenseNumber='" + licenseNumber + "'}";
    }
}

// Agreement class matching the constructor used in Main
class Agreement {
    private int id;
    private java.time.LocalDate createdAt;
    private java.time.LocalDate updatedAt;
    private java.time.LocalDate agreementDate;
    private String terms;

    public Agreement(int id, java.time.LocalDate createdAt, java.time.LocalDate updatedAt, java.time.LocalDate agreementDate, String terms) {
        this.id = id;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.agreementDate = agreementDate;
        this.terms = terms;
    }

    public int getId() {
        return id;
    }

    public java.time.LocalDate getCreatedAt() {
        return createdAt;
    }

    public java.time.LocalDate getUpdatedAt() {
        return updatedAt;
    }

    public java.time.LocalDate getAgreementDate() {
        return agreementDate;
    }

    public String getTerms() {
        return terms;
    }

    @Override
    public String toString() {
        return "Agreement{id=" + id + ", agreementDate=" + agreementDate + ", terms='" + terms + "'}";
    }
}

// Payment class matching the constructor used in Main
class Payment {
    private int id;
    private java.time.LocalDate createdAt;
    private java.time.LocalDate updatedAt;
    private double amount;
    private java.time.LocalDate paymentDate;

    public Payment(int id, java.time.LocalDate createdAt, java.time.LocalDate updatedAt, double amount, java.time.LocalDate paymentDate) {
        this.id = id;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.amount = amount;
        this.paymentDate = paymentDate;
    }

    public int getId() {
        return id;
    }

    public java.time.LocalDate getCreatedAt() {
        return createdAt;
    }

    public java.time.LocalDate getUpdatedAt() {
        return updatedAt;
    }

    public double getAmount() {
        return amount;
    }

    public java.time.LocalDate getPaymentDate() {
        return paymentDate;
    }

    @Override
    public String toString() {
        return "Payment{id=" + id + ", amount=" + amount + ", paymentDate=" + paymentDate + "}";
    }
}
    
// Simple Seller class to match the constructor used in Main
class Seller {
    private int id;
    private String name;
    private String contact;

    public Seller(int id, String name, String contact) {
        this.id = id;
        this.name = name;
        this.contact = contact;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getContact() {
        return contact;
    }

    @Override
    public String toString() {
        return "Seller{id=" + id + ", name='" + name + "', contact='" + contact + "'}";
    }
}

// Buyer class matching the constructor used in Main
class Buyer {
    private int id;
    private java.time.LocalDate createdAt;
    private java.time.LocalDate updatedAt;
    private String name;
    private String email;

    public Buyer(int id, java.time.LocalDate createdAt, java.time.LocalDate updatedAt, String name, String email) {
        this.id = id;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.name = name;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public java.time.LocalDate getCreatedAt() {
        return createdAt;
    }

    public java.time.LocalDate getUpdatedAt() {
        return updatedAt;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public String toString() {
        return "Buyer{id=" + id + ", name='" + name + "', email='" + email + "'}";
    }
}

// Utility class for simple validation used by Main
class ValidationUtils {
    // Very simple email validation pattern: local@domain
    public static boolean isValidEmail(String email) {
        if (email == null) return false;
        return email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");
    }

    // Phone: optional leading +, then 7 to 15 digits
    public static boolean isValidPhone(String phone) {
        if (phone == null) return false;
        return phone.matches("^\\+?\\d{7,15}$");
    }
}

// Commission class to store rate and calculated amount used by Main
class Commission {
    private int id;
    private java.time.LocalDate createdAt;
    private java.time.LocalDate updatedAt;
    private double commissionRate;
    private double commissionAmount;

    public Commission(int id, java.time.LocalDate createdAt, java.time.LocalDate updatedAt, double commissionRate) {
        this.id = id;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.commissionRate = commissionRate;
        this.commissionAmount = 0.0;
    }

    public int getId() {
        return id;
    }

    public java.time.LocalDate getCreatedAt() {
        return createdAt;
    }

    public java.time.LocalDate getUpdatedAt() {
        return updatedAt;
    }

    public double getCommissionRate() {
        return commissionRate;
    }

    public void setCommissionRate(double commissionRate) {
        this.commissionRate = commissionRate;
    }

    public double getCommissionAmount() {
        return commissionAmount;
    }

    public void setCommissionAmount(double commissionAmount) {
        this.commissionAmount = commissionAmount;
    }

    @Override
    public String toString() {
        return "Commission{id=" + id + ", rate=" + commissionRate + ", amount=" + commissionAmount + "}";
    }
}