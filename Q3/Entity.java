import java.time.LocalDateTime;

public class Entity {
	private long id;
	private LocalDateTime createdDate;
	private LocalDateTime updatedDate;

	public Entity(long id) {
		setId(id);
		this.createdDate = LocalDateTime.now();
		this.updatedDate = this.createdDate;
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

	public LocalDateTime getUpdatedDate() {
		return updatedDate;
	}

	public void touchUpdatedDate() {
		this.updatedDate = LocalDateTime.now();
	}

	@Override
	public String toString() {
		return "Entity{id=" + id + ", createdDate=" + createdDate + ", updatedDate=" + updatedDate + "} 27710";
	}
}
