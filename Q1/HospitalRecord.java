import java.util.Scanner;

public final class HospitalRecord extends Bill {
	private final String hospitalName;

	public HospitalRecord(int id, String createdDate, String updatedDate,
						  String hospitalName, String address, String phoneNumber, String email,
						  String departmentName, String departmentCode,
						  String doctorName, String specialization, String doctorEmail, String phone,
						  String nurseName, String shift, int yearsOfExperience,
						  String patientName, int age, String gender, String contactNumber,
						  String admissionDate, int roomNumber, double roomCharges,
						  String diagnosis, String treatmentGiven, double treatmentCost,
						  double doctorFee, double medicineCost) throws HospitalDataException, SchoolDataException {
		super(id, createdDate, updatedDate, hospitalName, address, phoneNumber, email, departmentName, departmentCode, doctorName, specialization, doctorEmail, phone, nurseName, shift, yearsOfExperience, patientName, age, gender, contactNumber, admissionDate, roomNumber, roomCharges, diagnosis, treatmentGiven, treatmentCost, doctorFee, medicineCost);
		this.hospitalName = hospitalName;
	}

	public String getHospitalName() {
		return this.hospitalName;
	}

	public double generateBill() {
		double total = getRoomCharges() + getTreatmentCost() + getDoctorFee() + getMedicineCost();
		setTotalBill(total);
		return total;
	}

	private static final String STUDENT_PREFIX = "27710:";

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		try {
			System.out.print(STUDENT_PREFIX + " Enter entity id: ");
			int id = Integer.parseInt(sc.nextLine());
			System.out.print(STUDENT_PREFIX + " Enter created date: ");
			String createdDate = sc.nextLine();
			System.out.print(STUDENT_PREFIX + " Enter updated date: ");
			String updatedDate = sc.nextLine();

			System.out.print(STUDENT_PREFIX + " Hospital name: ");
			String hospitalName = sc.nextLine();
			System.out.print(STUDENT_PREFIX + " Hospital address: ");
			String address = sc.nextLine();
			System.out.print(STUDENT_PREFIX + " Hospital phone (10 digits): ");
			String phoneNumber = sc.nextLine();
			System.out.print(STUDENT_PREFIX + " Hospital email: ");
			String email = sc.nextLine();

			System.out.print(STUDENT_PREFIX + " Department name: ");
			String departmentName = sc.nextLine();
			System.out.print(STUDENT_PREFIX + " Department code: ");
			String departmentCode = sc.nextLine();

			System.out.print(STUDENT_PREFIX + " Doctor name: ");
			String doctorName = sc.nextLine();
			System.out.print(STUDENT_PREFIX + " Doctor specialization: ");
			String specialization = sc.nextLine();
			System.out.print(STUDENT_PREFIX + " Doctor email: ");
			String doctorEmail = sc.nextLine();
			System.out.print(STUDENT_PREFIX + " Doctor phone (10 digits): ");
			String doctorPhone = sc.nextLine();

			System.out.print(STUDENT_PREFIX + " Nurse name: ");
			String nurseName = sc.nextLine();
			System.out.print(STUDENT_PREFIX + " Nurse shift (Day/Night): ");
			String shift = sc.nextLine();
			System.out.print(STUDENT_PREFIX + " Nurse years of experience: ");
			int years = Integer.parseInt(sc.nextLine());

			System.out.print(STUDENT_PREFIX + " Patient name: ");
			String patientName = sc.nextLine();
			System.out.print(STUDENT_PREFIX + " Patient age: ");
			int age = Integer.parseInt(sc.nextLine());
			System.out.print(STUDENT_PREFIX + " Patient gender (Male/Female/Other): ");
			String gender = sc.nextLine();
			System.out.print(STUDENT_PREFIX + " Patient contact (10 digits): ");
			String patientContact = sc.nextLine();

			System.out.print(STUDENT_PREFIX + " Admission date: ");
			String admissionDate = sc.nextLine();
			System.out.print(STUDENT_PREFIX + " Room number: ");
			int roomNumber = Integer.parseInt(sc.nextLine());
			System.out.print(STUDENT_PREFIX + " Room charges: ");
			double roomCharges = Double.parseDouble(sc.nextLine());

			System.out.print(STUDENT_PREFIX + " Diagnosis: ");
			String diagnosis = sc.nextLine();
			System.out.print(STUDENT_PREFIX + " Treatment given: ");
			String treatmentGiven = sc.nextLine();
			System.out.print(STUDENT_PREFIX + " Treatment cost: ");
			double treatmentCost = Double.parseDouble(sc.nextLine());

			System.out.print(STUDENT_PREFIX + " Doctor fee: ");
			double doctorFee = Double.parseDouble(sc.nextLine());
			System.out.print(STUDENT_PREFIX + " Medicine cost: ");
			double medicineCost = Double.parseDouble(sc.nextLine());

			HospitalRecord record = new HospitalRecord(id, createdDate, updatedDate,
					hospitalName, address, phoneNumber, email,
					departmentName, departmentCode,
					doctorName, specialization, doctorEmail, doctorPhone,
					nurseName, shift, years,
					patientName, age, gender, patientContact,
					admissionDate, roomNumber, roomCharges,
					diagnosis, treatmentGiven, treatmentCost,
					doctorFee, medicineCost);

			double total = record.generateBill();

			System.out.println(STUDENT_PREFIX + " --- Patient & Hospital Details ---");
			System.out.println(STUDENT_PREFIX + " Hospital: " + record.getHospitalName() + ", Address: " + record.getAddress() + ", Phone: " + record.getPhoneNumber() + ", Email: " + record.getEmail());
			System.out.println(STUDENT_PREFIX + " Department: " + record.getDepartmentName() + " (" + record.getDepartmentCode() + ")");
			System.out.println(STUDENT_PREFIX + " Doctor: " + record.getDoctorName() + " (" + record.getSpecialization() + "), Phone: " + record.getPhone() + ", Email: " + record.getDoctorEmail());
			System.out.println(STUDENT_PREFIX + " Nurse: " + record.getNurseName() + ", Shift: " + record.getShift() + ", Experience: " + record.getYearsOfExperience());
			System.out.println(STUDENT_PREFIX + " Patient: " + record.getPatientName() + ", Age: " + record.getAge() + ", Gender: " + record.getGender() + ", Contact: " + record.getContactNumber());
			System.out.println(STUDENT_PREFIX + " Admission Date: " + record.getAdmissionDate() + ", Room#: " + record.getRoomNumber() + ", Room Charges: " + record.getRoomCharges());
			System.out.println(STUDENT_PREFIX + " Diagnosis: " + record.getDiagnosis() + ", Treatment: " + record.getTreatmentGiven() + ", Treatment Cost: " + record.getTreatmentCost());
			System.out.println(STUDENT_PREFIX + " Doctor Fee: " + record.getDoctorFee() + ", Medicine Cost: " + record.getMedicineCost());
			System.out.println(STUDENT_PREFIX + " Total Bill: " + total);

		} catch (HospitalDataException hde) {
			System.out.println("27710: Validation error - " + hde.getMessage());
		} catch (Exception ex) {
			System.out.println("27710: Error - " + ex.getMessage());
		} finally {
			sc.close();
		}
	}
}

