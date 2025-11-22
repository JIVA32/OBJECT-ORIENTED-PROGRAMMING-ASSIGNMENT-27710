import java.time.LocalDateTime;

public abstract class Entity {
	private long id;
	private LocalDateTime createdDate;
	private LocalDateTime updatedDate;

	public Entity(long id, LocalDateTime createdDate, LocalDateTime updatedDate) {
		setId(id);
		setCreatedDate(createdDate);
		setUpdatedDate(updatedDate);
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		if (id <= 0) {
			throw new IllegalArgumentException("id must be > 0");
		}
		this.id = id;
	}

	public LocalDateTime getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(LocalDateTime createdDate) {
		if (createdDate == null) {
			throw new IllegalArgumentException("createdDate cannot be null");
		}
		this.createdDate = createdDate;
	}

	public LocalDateTime getUpdatedDate() {
		return updatedDate;
	}

	public void setUpdatedDate(LocalDateTime updatedDate) {
		if (updatedDate == null) {
			throw new IllegalArgumentException("updatedDate cannot be null");
		}
		this.updatedDate = updatedDate;
	}

	@Override
	public String toString() {
		return "Entity{id=" + id + ", createdDate=" + createdDate + ", updatedDate=" + updatedDate + '}';
	}
}
