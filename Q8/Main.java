import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {
    private static final String STUDENT_ID = "27710";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.println(STUDENT_ID + " - Enter library name:");
            String libName = sc.nextLine();

            System.out.println(STUDENT_ID + " - Enter library location:");
            String location = sc.nextLine();

            System.out.println(STUDENT_ID + " - Enter library phone (digits, optional leading +, 7-15 digits):");
            String phone = sc.nextLine();

            Library library = new Library(libName, location, phone);

            System.out.println(STUDENT_ID + " - Enter section name:");
            String sName = sc.nextLine();

            System.out.println(STUDENT_ID + " - Enter section code (>=3 chars):");
            String sCode = sc.nextLine();
            Section section = new Section(sName, sCode);

            System.out.println(STUDENT_ID + " - Enter book title:");
            String title = sc.nextLine();

            System.out.println(STUDENT_ID + " - Enter book author:");
            String author = sc.nextLine();

            System.out.println(STUDENT_ID + " - Enter book ISBN (>=10 chars):");
            String isbn = sc.nextLine();
            Book book = new Book(title, author, isbn);

            System.out.println(STUDENT_ID + " - Enter member id (integer >0):");
            int memberId = Integer.parseInt(sc.nextLine());

            System.out.println(STUDENT_ID + " - Enter member name:");
            String memberName = sc.nextLine();

            System.out.println(STUDENT_ID + " - Enter member contact number:");
            String contact = sc.nextLine();
            Member member = new Member(memberId, memberName, contact);

            System.out.println(STUDENT_ID + " - Enter borrow date (yyyy-MM-dd):");
            LocalDate borrowDate = parseDate(sc.nextLine());

            System.out.println(STUDENT_ID + " - Enter return date (yyyy-MM-dd):");
            LocalDate returnDate = parseDate(sc.nextLine());
            Borrow borrow = new Borrow(borrowDate, returnDate);

            System.out.println(STUDENT_ID + " - Enter fine amount (>=0, e.g., 1.5):");
            double fineAmount = Double.parseDouble(sc.nextLine());

            System.out.println(STUDENT_ID + " - Enter days late (integer >=0):");
            int daysLate = Integer.parseInt(sc.nextLine());
            Fine fine = new Fine(fineAmount, daysLate);

            LibraryRecord lr = new LibraryRecord(fine);
            double calculated = lr.calculateFine();

            System.out.println(STUDENT_ID + " - Enter payment date (yyyy-MM-dd):");
            LocalDate paymentDate = parseDate(sc.nextLine());

            System.out.println(STUDENT_ID + " - Enter payment mode:");
            String mode = sc.nextLine();
            Payment payment = new Payment(paymentDate, mode);

            // Prepare record (totalFine must be > 0). We'll use calculated fine for this.
            if (calculated <= 0) {
                System.out.println(STUDENT_ID + " - Calculated fine is zero; cannot create a Record with totalFine <= 0");
            } else {
                Record record = new Record(calculated);
                // Print outputs concatenated with student ID
                System.out.println(STUDENT_ID + " - Library: " + library);
                System.out.println(STUDENT_ID + " - Section: " + section);
                System.out.println(STUDENT_ID + " - Book: " + book);
                System.out.println(STUDENT_ID + " - Member: " + member);
                System.out.println(STUDENT_ID + " - Borrow: " + borrow);
                System.out.println(STUDENT_ID + " - Fine Details: " + fine);
                System.out.printf(STUDENT_ID + " - Calculated fine (fineAmount * daysLate) = %.2f\n", calculated);
                System.out.println(STUDENT_ID + " - Payment: " + payment);
                System.out.println(STUDENT_ID + " - Record: " + record);
            }

        } catch (IllegalArgumentException | DateTimeParseException e) {
            System.out.println(STUDENT_ID + " - Error: " + e.getMessage());
        } catch (Exception ex) {
            System.out.println(STUDENT_ID + " - Unexpected error: " + ex.getMessage());
        } finally {
            sc.close();
        }
    }

    private static LocalDate parseDate(String s) {
        if (s == null || s.trim().isEmpty()) {
            throw new IllegalArgumentException("Date string cannot be empty");
        }
        return LocalDate.parse(s.trim());
    }
}
