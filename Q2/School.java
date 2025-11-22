public class School extends Entity {
    private String schoolName;
    private String address;
    private String phoneNumber;
    private String email;

    public School(int id, String createdDate, String updatedDate,
                  String schoolName, String address, String phoneNumber, String email) throws SchoolDataException {
        super(id, createdDate, updatedDate);
        if (schoolName == null || schoolName.trim().isEmpty()) throw new SchoolDataException("schoolName cannot be empty");
        if (address == null || address.trim().isEmpty()) throw new SchoolDataException("address cannot be empty");
        if (phoneNumber == null || !phoneNumber.matches("\\d{10}")) throw new SchoolDataException("phone must be 10 digits");
        if (email == null || !email.matches("^[\\w.-]+@[\\w.-]+\\.[A-Za-z]{2,}$")) throw new SchoolDataException("invalid email format");
        this.schoolName = schoolName;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }

    public String getSchoolName() { return schoolName; }
    public void setSchoolName(String schoolName) throws SchoolDataException { if (schoolName == null || schoolName.trim().isEmpty()) throw new SchoolDataException("schoolName cannot be empty"); this.schoolName = schoolName; }

    public String getAddress() { return address; }
    public void setAddress(String address) throws SchoolDataException { if (address == null || address.trim().isEmpty()) throw new SchoolDataException("address cannot be empty"); this.address = address; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) throws SchoolDataException { if (phoneNumber == null || !phoneNumber.matches("\\d{10}")) throw new SchoolDataException("phone must be 10 digits"); this.phoneNumber = phoneNumber; }

    public String getEmail() { return email; }
    public void setEmail(String email) throws SchoolDataException { if (email == null || !email.matches("^[\\w.-]+@[\\w.-]+\\.[A-Za-z]{2,}$")) throw new SchoolDataException("invalid email format"); this.email = email; }
}
