import java.util.*;
public class Book {
    private final String isbn;
    private final String title;
    private final String author;
    private final List<BookCopy> copies = new ArrayList<>();
    public Book(String isbn, String title, String author) { this.isbn = isbn; this.title = title; this.author = author; }
    public BookCopy addCopy(String copyId) {
        if (copies.stream().anyMatch(c -> c.getCopyId().equals(copyId))) throw new IllegalArgumentException("Duplicate copy ID");
        BookCopy copy = new BookCopy(copyId, this); copies.add(copy); return copy;
    }
    public String getIsbn() { return isbn; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public List<BookCopy> getCopies() { return List.copyOf(copies); }
}
