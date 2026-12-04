public class BookCopy {
    private final String copyId;
    private final Book book;
    private String condition = "Good";
    private boolean available = true;
    BookCopy(String copyId, Book book) { this.copyId = copyId; this.book = book; }
    public String getCopyId() { return copyId; }
    public Book getBook() { return book; }
    public String getCondition() { return condition; }
    public boolean isAvailable() { return available; }
    void setAvailable(boolean available) { this.available = available; }
    void setCondition(String condition) { this.condition = condition; }
}
