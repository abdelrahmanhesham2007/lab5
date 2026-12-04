import java.time.LocalDate;
public class Reservation {
    private final Member member;
    private final Book book;
    private final LocalDate reservedDate;
    private boolean active = true;
    public Reservation(Member member, Book book, LocalDate date) { this.member = member; this.book = book; this.reservedDate = date; }
    public Member getMember() { return member; }
    public Book getBook() { return book; }
    public LocalDate getReservedDate() { return reservedDate; }
    public boolean isActive() { return active; }
    public void cancel() { active = false; }
    void fulfill() { active = false; }
}
