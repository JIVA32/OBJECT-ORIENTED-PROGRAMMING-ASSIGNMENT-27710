import java.time.LocalDate;

public class Entity {
	private int id;
	private LocalDate createdDate;
	private LocalDate updatedDate;

	public Entity(int id) {
		setId(id);
		this.createdDate = LocalDate.now();
		this.updatedDate = LocalDate.now();
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		if (id <= 0) {
			throw new IllegalArgumentException("id must be > 0");
		}
		this.id = id;
	}

	public LocalDate getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(LocalDate createdDate) {
		this.createdDate = createdDate;
	}

	public LocalDate getUpdatedDate() {
		return updatedDate;
	}

	public void setUpdatedDate(LocalDate updatedDate) {
		this.updatedDate = updatedDate;
	}
}
