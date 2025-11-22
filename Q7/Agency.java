import java.time.LocalDate;

public class Agency extends Entity {
    private String agencyName;
    private String location;
    private String phoneNumber;

    public Agency(int id, LocalDate createdDate, LocalDate updatedDate,
                  String agencyName, String location, String phoneNumber) {
        super(id, createdDate, updatedDate);
        if (agencyName == null || agencyName.isEmpty()) throw new IllegalArgumentException("agencyName required");
        if (location == null || location.isEmpty()) throw new IllegalArgumentException("location required");
        if (!ValidationUtils.isValidPhone(phoneNumber)) throw new IllegalArgumentException("invalid phoneNumber");
        this.agencyName = agencyName;
        this.location = location;
        this.phoneNumber = phoneNumber;
    }

    public String getAgencyName() { return agencyName; }
    public String getLocation() { return location; }
    public String getPhoneNumber() { return phoneNumber; }

    @Override
    public String toString() {
        return "Agency{name='" + agencyName + "', location='" + location + "', phone='" + phoneNumber + "'}";
    }
}
