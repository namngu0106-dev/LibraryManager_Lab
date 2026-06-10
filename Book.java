package librarymanagement;

public class Book {
    private final String bookId;
    private String title;
    private String author;
    private String genre;
    private int publicationYear;
    private int quantity;
    private int borrowedCount;

    public Book(String bookId, String title, String author, String genre, int publicationYear, int quantity) {
        if (isBlank(bookId)) {
            throw new IllegalArgumentException("Book ID must not be empty.");
        }
        this.bookId = bookId.trim();
        setTitle(title);
        setAuthor(author);
        setGenre(genre);
        setPublicationYear(publicationYear);
        setQuantity(quantity);
        this.borrowedCount = 0;
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    public String getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getGenre() {
        return genre;
    }

    public int getPublicationYear() {
        return publicationYear;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getBorrowedCount() {
        return borrowedCount;
    }

    public void setTitle(String title) {
        if (isBlank(title)) {
            throw new IllegalArgumentException("Book title must not be empty.");
        }
        this.title = title.trim();
    }

    public void setAuthor(String author) {
        if (isBlank(author)) {
            throw new IllegalArgumentException("Author must not be empty.");
        }
        this.author = author.trim();
    }

    public void setGenre(String genre) {
        if (isBlank(genre)) {
            throw new IllegalArgumentException("Genre must not be empty.");
        }
        this.genre = genre.trim();
    }

    public void setPublicationYear(int publicationYear) {
        if (publicationYear < 1000 || publicationYear > 2100) {
            throw new IllegalArgumentException("Publication year must be between 1000 and 2100.");
        }
        this.publicationYear = publicationYear;
    }

    public void setQuantity(int quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity must not be negative.");
        }
        this.quantity = quantity;
    }

    public boolean isAvailable() {
        return quantity > 0;
    }

    public void decreaseQuantity() {
        if (quantity <= 0) {
            throw new IllegalStateException("Book is out of stock.");
        }
        quantity--;
    }

    public void increaseQuantity() {
        quantity++;
    }

    public void increaseBorrowedCount() {
        borrowedCount++;
    }

    @Override
    public String toString() {
        return String.format("%-8s %-25s %-20s %-15s %-6d %-5d %-8d",
                bookId, title, author, genre, publicationYear, quantity, borrowedCount);
    }
}
