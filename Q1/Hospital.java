public class Hospital extends Entity {

	private String hospitalName;
	private String address;
	private String phoneNumber;
	private String email;

	public Hospital(int id, String createdDate, String updatedDate,
					String hospitalName, String address, String phoneNumber, String email) throws HospitalDataException, SchoolDataException {
		super(id, createdDate, updatedDate);
		if (hospitalName == null || hospitalName.trim().isEmpty()) throw new HospitalDataException("hospitalName cannot be empty");
		if (address == null || address.trim().isEmpty()) throw new HospitalDataException("address cannot be empty");
		if (!isValidPhone(phoneNumber)) throw new HospitalDataException("phone must be 10 digits");
		if (!isValidEmail(email)) throw new HospitalDataException("invalid email format");
		this.hospitalName = hospitalName;
		this.address = address;
		this.phoneNumber = phoneNumber;
		this.email = email;
	}

	private boolean isValidPhone(String p) {
		return p != null && p.matches("\\d{10}");
	}

	private boolean isValidEmail(String e) {
		return e != null && e.matches("^[\\w.-]+@[\\w.-]+\\.[A-Za-z]{2,}$");
	}

	public String getHospitalName() { return hospitalName; }
	public void setHospitalName(String hospitalName) throws HospitalDataException { if (hospitalName == null || hospitalName.trim().isEmpty()) throw new HospitalDataException("hospitalName cannot be empty"); this.hospitalName = hospitalName; }

	public String getAddress() { return address; }
	public void setAddress(String address) throws HospitalDataException { if (address == null || address.trim().isEmpty()) throw new HospitalDataException("address cannot be empty"); this.address = address; }

	public String getPhoneNumber() { return phoneNumber; }
	public void setPhoneNumber(String phoneNumber) throws HospitalDataException { if (!isValidPhone(phoneNumber)) throw new HospitalDataException("phone must be 10 digits"); this.phoneNumber = phoneNumber; }

	public String getEmail() { return email; }
	public void setEmail(String email) throws HospitalDataException { if (!isValidEmail(email)) throw new HospitalDataException("invalid email format"); this.email = email; }
}
