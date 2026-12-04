import java.time.LocalDate;
import java.util.*;
public class Loan {
    private final Member member;
    private final BookCopy copy;
    private final Librarian checkoutBy;
    private Librarian checkinBy;
    private final LocalDate checkoutDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private final List<Fine> fines = new ArrayList<>();
    Loan(Member member, BookCopy copy, Librarian librarian, LocalDate date, LocalDate dueDate) {
        this.member = Objects.requireNonNull(member); this.copy = Objects.requireNonNull(copy);
        this.checkoutBy = Objects.requireNonNull(librarian); this.checkoutDate = date; this.dueDate = dueDate;
    }
    public Member getMember() { return member; }
    public BookCopy getCopy() { return copy; }
    public LocalDate getDueDate() { return dueDate; }
    public boolean isReturned() { return returnDate != null; }
    public boolean isOverdue(LocalDate today) { return !isReturned() && today.isAfter(dueDate); }
    public List<Fine> getFines() { return List.copyOf(fines); }
    void extend(LocalDate today, LocalDate newDueDate) {
        if (isReturned() || isOverdue(today)) throw new IllegalStateException("Cannot extend this loan");
        if (today.isBefore(checkoutDate) || !newDueDate.isAfter(dueDate)) throw new IllegalArgumentException("Invalid extension");
        dueDate = newDueDate;
    }
    void checkIn(Librarian librarian, LocalDate date, String condition, int lateFineCents, int damageFineCents) {
        if (isReturned()) throw new IllegalStateException("Already returned");
        if (date.isBefore(checkoutDate) || lateFineCents < 0 || damageFineCents < 0 || condition == null || condition.isBlank())
            throw new IllegalArgumentException("Invalid return details");
        Objects.requireNonNull(librarian);
        if (isOverdue(date) && lateFineCents > 0) fines.add(new Fine("Overdue", lateFineCents));
        if (!condition.equalsIgnoreCase("Good") && damageFineCents > 0) fines.add(new Fine("Damage", damageFineCents));
        returnDate = date; checkinBy = librarian; copy.setCondition(condition);
        copy.setAvailable(condition.equalsIgnoreCase("Good"));
    }
}
