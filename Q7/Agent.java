import java.time.LocalDate;

public class Agent extends Entity {
    private String agentName;
    private String email;
    private String licenseNumber;

    public Agent(int id, LocalDate createdDate, LocalDate updatedDate,
                 String agentName, String email, String licenseNumber) {
        super(id, createdDate, updatedDate);
        if (agentName == null || agentName.isEmpty()) throw new IllegalArgumentException("agentName required");
        if (!ValidationUtils.isValidEmail(email)) throw new IllegalArgumentException("invalid email");
        if (licenseNumber == null || licenseNumber.isEmpty()) throw new IllegalArgumentException("licenseNumber required");
        this.agentName = agentName;
        this.email = email;
        this.licenseNumber = licenseNumber;
    }

    public String getAgentName() { return agentName; }
    public String getEmail() { return email; }
    public String getLicenseNumber() { return licenseNumber; }

    @Override
    public String toString() {
        return "Agent{name='" + agentName + "', email='" + email + "', license='" + licenseNumber + "'}";
    }
}
import java.time.LocalDate;

public class Agent extends Entity {
    private String agentName;
    private String email;
    private String licenseNumber;

    public Agent(int id, LocalDate createdDate, LocalDate updatedDate,
                 String agentName, String email, String licenseNumber) {
        super(id, createdDate, updatedDate);
        if (agentName == null || agentName.isEmpty()) throw new IllegalArgumentException("agentName required");
        if (!ValidationUtils.isValidEmail(email)) throw new IllegalArgumentException("invalid email");
        if (licenseNumber == null || licenseNumber.isEmpty()) throw new IllegalArgumentException("licenseNumber required");
        this.agentName = agentName;
        this.email = email;
        this.licenseNumber = licenseNumber;
    }

    public String getAgentName() { return agentName; }
    public String getEmail() { return email; }
    public String getLicenseNumber() { return licenseNumber; }

    @Override
    public String toString() {
        return "Agent{name='" + agentName + "', email='" + email + "', license='" + licenseNumber + "'}";
    }
}
import java.time.LocalDate;

public class Agent extends Entity {
    private String agentName;
    private String email;
    private String licenseNumber;

    public Agent(int id, LocalDate createdDate, LocalDate updatedDate,
                 String agentName, String email, String licenseNumber) {
        super(id, createdDate, updatedDate);
        if (agentName == null || agentName.isEmpty()) throw new IllegalArgumentException("agentName required");
        if (!ValidationUtils.isValidEmail(email)) throw new IllegalArgumentException("invalid email");
        if (licenseNumber == null || licenseNumber.isEmpty()) throw new IllegalArgumentException("licenseNumber required");
        this.agentName = agentName;
        this.email = email;
        this.licenseNumber = licenseNumber;
    }

    public String getAgentName() { return agentName; }
    public String getEmail() { return email; }
    public String getLicenseNumber() { return licenseNumber; }

    @Override
    public String toString() {
        return "Agent{name='" + agentName + "', email='" + email + "', license='" + licenseNumber + "'}";
    }
}
import java.time.LocalDate;

public class Agent extends Entity {
    private String agentName;
    private String email;
    private String licenseNumber;

    public Agent(int id, LocalDate createdDate, LocalDate updatedDate,
                 String agentName, String email, String licenseNumber) {
        super(id, createdDate, updatedDate);
        if (agentName == null || agentName.isEmpty()) throw new IllegalArgumentException("agentName required");
        if (!ValidationUtils.isValidEmail(email)) throw new IllegalArgumentException("invalid email");
        if (licenseNumber == null || licenseNumber.isEmpty()) throw new IllegalArgumentException("licenseNumber required");
        this.agentName = agentName;
        this.email = email;
        this.licenseNumber = licenseNumber;
    }

    public String getAgentName() { return agentName; }
    public String getEmail() { return email; }
    public String getLicenseNumber() { return licenseNumber; }

    @Override
    public String toString() {
        return "Agent{name='" + agentName + "', email='" + email + "', license='" + licenseNumber + "'}";
    }
}
public class Agent {
    
}
