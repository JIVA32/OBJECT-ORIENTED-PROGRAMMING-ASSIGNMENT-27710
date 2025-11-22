public class Doctor extends Department {
	private String doctorName;
	private String specialization;
	private String doctorEmail;
	private String phone;

	public Doctor(int id, String createdDate, String updatedDate,
				  String hospitalName, String address, String phoneNumber, String email,
				  String departmentName, String departmentCode,
				  String doctorName, String specialization, String doctorEmail, String phone) throws HospitalDataException, SchoolDataException {
		super(id, createdDate, updatedDate, hospitalName, address, phoneNumber, email, departmentName, departmentCode);
		if (doctorName == null || doctorName.trim().isEmpty()) throw new HospitalDataException("doctorName cannot be empty");
		if (specialization == null || specialization.trim().isEmpty()) throw new HospitalDataException("specialization cannot be empty");
		if (doctorEmail == null || !doctorEmail.matches("^[\\w.-]+@[\\w.-]+\\.[A-Za-z]{2,}$")) throw new HospitalDataException("invalid doctor email");
		if (phone == null || !phone.matches("\\d{10}")) throw new HospitalDataException("doctor phone must be 10 digits");
		this.doctorName = doctorName;
		this.specialization = specialization;
		this.doctorEmail = doctorEmail;
		this.phone = phone;
	}

	public String getDoctorName() { return doctorName; }
	public void setDoctorName(String doctorName) throws HospitalDataException { if (doctorName == null || doctorName.trim().isEmpty()) throw new HospitalDataException("doctorName cannot be empty"); this.doctorName = doctorName; }

	public String getSpecialization() { return specialization; }
	public void setSpecialization(String specialization) throws HospitalDataException { if (specialization == null || specialization.trim().isEmpty()) throw new HospitalDataException("specialization cannot be empty"); this.specialization = specialization; }

	public String getDoctorEmail() { return doctorEmail; }
	public void setDoctorEmail(String doctorEmail) throws HospitalDataException { if (doctorEmail == null || !doctorEmail.matches("^[\\w.-]+@[\\w.-]+\\.[A-Za-z]{2,}$")) throw new HospitalDataException("invalid doctor email"); this.doctorEmail = doctorEmail; }

	public String getPhone() { return phone; }
	public void setPhone(String phone) throws HospitalDataException { if (phone == null || !phone.matches("\\d{10}")) throw new HospitalDataException("doctor phone must be 10 digits"); this.phone = phone; }
}
