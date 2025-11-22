public class Product {
	private String productName;
	private String productCode;
	private double price;

	public Product(String productName, String productCode, double price) {
		if (productName == null || productName.isEmpty()) {
			throw new IllegalArgumentException("Product name cannot be empty");
		}
		if (productCode == null || productCode.isEmpty()) {
			throw new IllegalArgumentException("Product code cannot be empty");
		}
		if (price <= 0) {
			throw new IllegalArgumentException("Price must be greater than 0");
		}
		this.productName = productName;
		this.productCode = productCode;
		this.price = price;
	}

	public String getProductName() { return productName; }
	public String getProductCode() { return productCode; }
	public double getPrice() { return price; }
}
