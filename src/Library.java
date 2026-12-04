import java.time.LocalDate;
import java.util.*;

public class Library {
    private final List<Book> catalog = new ArrayList<>();
    private final List<Member> members = new ArrayList<>();
    private final List<Loan> loans = new ArrayList<>();
    private final List<Reservation> reservations = new ArrayList<>();

    public void addBook(Book book) { catalog.add(Objects.requireNonNull(book)); }
    public void registerMember(Member member) { members.add(Objects.requireNonNull(member)); }
    public List<BookCopy> availableBooks() {
        return catalog.stream().flatMap(b -> b.getCopies().stream()).filter(BookCopy::isAvailable).toList();
    }
    public Reservation reserve(Member member, Book book, LocalDate date) {
        requireMember(member);
        if (!catalog.contains(book)) throw new IllegalArgumentException("Unknown book");
        if (reservations.stream().anyMatch(r -> r.isActive() && r.getBook() == book && r.getMember() == member))
            throw new IllegalStateException("Already reserved");
        Reservation r = new Reservation(member, book, date);
        reservations.add(r);
        return r;
    }
    public Loan checkout(Member member, BookCopy copy, Librarian librarian, LocalDate date, LocalDate dueDate) {
        requireMember(member);
        if (!catalog.contains(copy.getBook()) || !copy.getBook().getCopies().contains(copy) || !copy.isAvailable())
            throw new IllegalStateException("Copy is unavailable");
        if (!dueDate.isAfter(date)) throw new IllegalArgumentException("Invalid due date");
        Optional<Reservation> first = reservations.stream().filter(r -> r.isActive() && r.getBook() == copy.getBook()).findFirst();
        if (first.isPresent() && first.get().getMember() != member) throw new IllegalStateException("Reserved for another member");
        Loan loan = new Loan(member, copy, librarian, date, dueDate);
        copy.setAvailable(false);
        loans.add(loan);
        first.ifPresent(Reservation::fulfill);
        return loan;
    }
    public List<Loan> checkedOutBooks(Member member) {
        return loans.stream().filter(l -> l.getMember() == member && !l.isReturned()).toList();
    }
    public void extendLoan(Loan loan, LocalDate today, LocalDate newDueDate) {
        requireLoan(loan);
        loan.extend(today, newDueDate);
    }
    public void checkIn(Loan loan, Librarian librarian, LocalDate date, String condition, int lateFineCents, int damageFineCents) {
        requireLoan(loan);
        loan.checkIn(librarian, date, condition, lateFineCents, damageFineCents);
    }
    public List<Loan> overdueReport(LocalDate today) {
        return loans.stream().filter(l -> l.isOverdue(today)).toList();
    }
    public List<BookCopy> inventoryReport() {
        return catalog.stream().flatMap(b -> b.getCopies().stream()).toList();
    }
    private void requireMember(Member member) {
        if (!members.contains(member) || !member.isActive()) throw new IllegalStateException("Active registered membership required");
    }
    private void requireLoan(Loan loan) {
        if (!loans.contains(loan)) throw new IllegalArgumentException("Unknown loan");
    }
}
