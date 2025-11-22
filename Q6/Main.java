import java.time.LocalDateTime;
import java.util.Scanner;

public class Main {
    private static final String STUDENT_ID = "27710";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LocalDateTime now = LocalDateTime.now();

        try {
            System.out.println("--- Create Bank ---");
            System.out.print("Bank name: ");
            String bname = sc.nextLine();
            System.out.print("Branch code (>=3 chars): ");
            String bcode = sc.nextLine();
            System.out.print("Address: ");
            String baddr = sc.nextLine();
            Bank bank = new Bank(1, now, now, bname, bcode, baddr);
            System.out.println(bank.toString() + " " + STUDENT_ID);

            System.out.println("\n--- Create Customer ---");
            System.out.print("Customer name: ");
            String cname = sc.nextLine();
            System.out.print("Email: ");
            String email = sc.nextLine();
            System.out.print("Phone (digits, optional +, 7-15 chars): ");
            String phone = sc.nextLine();
            Customer customer = new Customer(2, now, now, cname, email, phone);
            System.out.println(customer.toString() + " " + STUDENT_ID);

            System.out.println("\n--- Create Account ---");
            System.out.print("Account number: ");
            String accNum = sc.nextLine();
            System.out.print("Account type: ");
            String accType = sc.nextLine();
            System.out.print("Initial balance (>=0): ");
            double balance = Double.parseDouble(sc.nextLine());
            Account account = new Account(3, now, now, accNum, accType, balance);
            System.out.println(account.toString() + " " + STUDENT_ID);

            System.out.println("\n--- Create Transaction ---");
            System.out.print("Transaction id: ");
            String txid = sc.nextLine();
            System.out.print("Transaction type: ");
            String txtype = sc.nextLine();
            System.out.print("Amount (>0): ");
            double txamount = Double.parseDouble(sc.nextLine());
            Transaction tx = new Transaction(4, now, now, txid, txtype, txamount, now);
            System.out.println(tx.toString() + " " + STUDENT_ID);

            System.out.println("\n--- Deposit ---");
            System.out.print("Deposit amount (>0): ");
            double dep = Double.parseDouble(sc.nextLine());
            Deposit deposit = new Deposit(5, now, now, dep, now);
            System.out.println(deposit.toString() + " " + STUDENT_ID);

            System.out.println("\n--- Withdrawal ---");
            System.out.print("Withdrawal amount (>0): ");
            double w = Double.parseDouble(sc.nextLine());
            Withdrawal withdrawal = new Withdrawal(6, now, now, w, now);
            System.out.println(withdrawal.toString() + " " + STUDENT_ID);

            System.out.println("\n--- Loan & AccountRecord ---");
            System.out.print("Loan amount (>0): ");
            double lam = Double.parseDouble(sc.nextLine());
            System.out.print("Interest rate (percent, >0): ");
            double ir = Double.parseDouble(sc.nextLine());
            System.out.print("Duration (units, >0): ");
            double dur = Double.parseDouble(sc.nextLine());
            Loan loan = new Loan(7, now, now, lam, ir, dur);
            AccountRecord ar = new AccountRecord(8, now, now, lam, ir, dur);
            System.out.println(loan.toString() + " " + STUDENT_ID);
            System.out.println(ar.toString() + " " + STUDENT_ID);
            System.out.println("Calculated interest: " + ar.calculateInterest() + " " + STUDENT_ID);

            System.out.println("\n--- Payment ---");
            System.out.print("Payment amount (>0): ");
            double pam = Double.parseDouble(sc.nextLine());
            Payment payment = new Payment(9, now, now, pam, now);
            System.out.println(payment.toString() + " " + STUDENT_ID);

        } catch (IllegalArgumentException ex) {
            System.out.println("Validation error: " + ex.getMessage() + " " + STUDENT_ID);
        } catch (Exception ex) {
            System.out.println("Error: " + ex.getMessage() + " " + STUDENT_ID);
        } finally {
            sc.close();
        }
    }
}
