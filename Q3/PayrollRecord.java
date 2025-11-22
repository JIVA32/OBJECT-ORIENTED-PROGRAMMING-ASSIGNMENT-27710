public class PayrollRecord {
	private double basicSalary;
	private double grossSalary;
	private double netSalary;
	private Allowance allowance;
	private Deduction deduction;

	public PayrollRecord(double basicSalary, Allowance allowance, Deduction deduction) {
		if (basicSalary <= 0) throw new IllegalArgumentException("basicSalary must be > 0");
		if (allowance == null) throw new IllegalArgumentException("allowance required");
		if (deduction == null) throw new IllegalArgumentException("deduction required");
		this.basicSalary = basicSalary;
		this.allowance = allowance;
		this.deduction = deduction;
		this.grossSalary = basicSalary + allowance.totalAllowances();
		this.netSalary = calculateNetSalary();
	}

	public double calculateNetSalary() {
		double result = basicSalary + allowance.totalAllowances() - deduction.totalDeductions();
		if (result <= 0) throw new IllegalArgumentException("net salary must be > 0");
		this.netSalary = result;
		return result;
	}

	public double getBasicSalary() { return basicSalary; }
	public double getGrossSalary() { return grossSalary; }
	public double getNetSalary() { return netSalary; }

	public String resultWithStudentId() {
		return "NetSalary=" + netSalary + " " + Validator.STUDENT_ID;
	}

	@Override
	public String toString() {
		return "PayrollRecord{basic=" + basicSalary + ", gross=" + grossSalary + ", net=" + netSalary + "} " + Validator.STUDENT_ID;
	}
}

