import java.util.Scanner;

public class Demo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Interactive Payroll — enter values when prompted. Type 'exit' to quit.");

        double basicSalary = readDouble(sc, "Basic salary (must be > 0): ", v -> v > 0);
        double housing = readDouble(sc, "Housing allowance (>= 0): ", v -> v >= 0);
        double transport = readDouble(sc, "Transport allowance (>= 0): ", v -> v >= 0);
        double tax = readDouble(sc, "Tax deduction (>= 0): ", v -> v >= 0);
        double loan = readDouble(sc, "Loan deduction (>= 0): ", v -> v >= 0);

        Allowance allowance = new Allowance(housing, transport);
        Deduction deduction = new Deduction(tax, loan);

        PayrollRecord record = new PayrollRecord(basicSalary, allowance, deduction);

        System.out.println("\nCalculated results:");
        System.out.println("Basic Salary: " + record.getBasicSalary() + " " + Validator.STUDENT_ID);
        System.out.println("Gross Salary: " + record.getGrossSalary() + " " + Validator.STUDENT_ID);
        System.out.println(record.resultWithStudentId());

        sc.close();
    }

    private static double readDouble(Scanner sc, String prompt, java.util.function.DoublePredicate validator) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine();
            if (line == null) continue;
            line = line.trim();
            if (line.equalsIgnoreCase("exit")) {
                System.out.println("Exiting.");
                System.exit(0);
            }
            try {
                double v = Double.parseDouble(line);
                if (!validator.test(v)) {
                    System.out.println("Value does not meet the required constraint, try again.");
                    continue;
                }
                return v;
            } catch (NumberFormatException ex) {
                System.out.println("Invalid number, please try again.");
            }
        }
    }
}

