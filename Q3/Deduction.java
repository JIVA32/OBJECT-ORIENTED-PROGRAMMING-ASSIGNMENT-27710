public class Deduction {
	private double taxDeduction;
	private double loanDeduction;

	public Deduction(double taxDeduction, double loanDeduction) {
		if (taxDeduction < 0 || loanDeduction < 0) throw new IllegalArgumentException("deductions must be >= 0");
		this.taxDeduction = taxDeduction;
		this.loanDeduction = loanDeduction;
	}

	public double getTaxDeduction() { return taxDeduction; }
	public double getLoanDeduction() { return loanDeduction; }

	public double totalDeductions() { return taxDeduction + loanDeduction; }

	@Override
	public String toString() {
		return "Deduction{tax=" + taxDeduction + ", loan=" + loanDeduction + "} " + Validator.STUDENT_ID;
	}
}

