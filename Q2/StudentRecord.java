import java.util.Scanner;

public final class StudentRecord {
	private static final String STUDENT_PREFIX = "27710:";

	public static double calculateAverageMarks(double obtainedMarks, double maxMarks) {
		if (maxMarks <= 0) return -1; // invalid
		return (obtainedMarks / maxMarks) * 100.0;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		try {
			System.out.print(STUDENT_PREFIX + " Enter obtained marks: ");
			double obtained = Double.parseDouble(sc.nextLine());
			System.out.print(STUDENT_PREFIX + " Enter max marks: ");
			double max = Double.parseDouble(sc.nextLine());

			double avg = calculateAverageMarks(obtained, max);
			if (avg < 0) {
				System.out.println(STUDENT_PREFIX + " Error: maxMarks must be > 0");
			} else {
				System.out.println(STUDENT_PREFIX + " Obtained Marks: " + obtained);
				System.out.println(STUDENT_PREFIX + " Max Marks: " + max);
				System.out.println(STUDENT_PREFIX + " Average (%): " + avg);
			}
		} catch (Exception e) {
			System.out.println(STUDENT_PREFIX + " Error - " + e.getMessage());
		} finally {
			sc.close();
		}
	}
}

