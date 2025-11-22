public class Book {
	private String title;
	private String author;
	private String isbn;

	public Book(String title, String author, String isbn) {
		setTitle(title);
		setAuthor(author);
		setIsbn(isbn);
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		if (title == null || title.trim().isEmpty()) {
			throw new IllegalArgumentException("title cannot be empty");
		}
		this.title = title.trim();
	}

	public String getAuthor() {
		return author;
	}

	public void setAuthor(String author) {
		if (author == null || author.trim().isEmpty()) {
			throw new IllegalArgumentException("author cannot be empty");
		}
		this.author = author.trim();
	}

	public String getIsbn() {
		return isbn;
	}

	public void setIsbn(String isbn) {
		if (isbn == null || isbn.trim().length() < 10) {
			throw new IllegalArgumentException("ISBN must be at least 10 characters");
		}
		this.isbn = isbn.trim();
	}

	@Override
	public String toString() {
		return String.format("Book[title=%s, author=%s, isbn=%s]", title, author, isbn);
	}
}
