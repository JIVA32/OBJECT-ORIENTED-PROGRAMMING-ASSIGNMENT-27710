import java.time.LocalDate;

public class Property extends Entity {
    private String propertyCode;
    private String propertyType;
    private double price;

    public Property(int id, LocalDate createdDate, LocalDate updatedDate,
                    String propertyCode, String propertyType, double price) {
        super(id, createdDate, updatedDate);
        if (propertyCode == null || propertyCode.isEmpty()) throw new IllegalArgumentException("propertyCode required");
        if (propertyType == null || propertyType.isEmpty()) throw new IllegalArgumentException("propertyType required");
        if (price <= 0) throw new IllegalArgumentException("price must be > 0");
        this.propertyCode = propertyCode;
        this.propertyType = propertyType;
        this.price = price;
    }

    public String getPropertyCode() { return propertyCode; }
    public String getPropertyType() { return propertyType; }
    public double getPrice() { return price; }

    @Override
    public String toString() {
        return "Property{code='" + propertyCode + "', type='" + propertyType + "', price=" + price + "}";
    }
}
public class Property {
    
}
