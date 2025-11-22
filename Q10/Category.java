public class Category {
	private String categoryName;
	private String categoryCode;

	public Category(String categoryName, String categoryCode) {
		if (categoryName == null || categoryName.length() < 3) {
			throw new IllegalArgumentException("Category name must be at least 3 characters");
		}
		if (categoryCode == null || categoryCode.length() < 3) {
			throw new IllegalArgumentException("Category code must be at least 3 characters");
		}
		this.categoryName = categoryName;
		this.categoryCode = categoryCode;
	}

	public String getCategoryName() { return categoryName; }
	public String getCategoryCode() { return categoryCode; }
}
