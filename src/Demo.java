import java.time.LocalDate;
public class Demo {
    public static void main(String[] args) {
        Library library = new Library();
        Book book = new Book("9780132350884", "Clean Code", "Robert C. Martin");
        BookCopy copy = book.addCopy("C1"); library.addBook(book);
        Member member = new Member("M1", "Sample Member", "member@example.com", true);
        library.registerMember(member); Librarian librarian = new Librarian("L1", "Sample Librarian");
        LocalDate day = LocalDate.of(2026, 1, 1);
        Reservation reservation = library.reserve(member, book, day);
        Loan loan = library.checkout(member, copy, librarian, day, day.plusDays(7));
        assert !reservation.isActive(); assert library.availableBooks().isEmpty();
        assert library.checkedOutBooks(member).get(0).getDueDate().equals(day.plusDays(7));
        library.extendLoan(loan, day.plusDays(2), day.plusDays(10));
        assert library.overdueReport(day.plusDays(11)).size() == 1;
        try { library.extendLoan(loan, day.plusDays(11), day.plusDays(14)); throw new AssertionError("Overdue extension accepted"); }
        catch (IllegalStateException expected) { }
        library.checkIn(loan, librarian, day.plusDays(11), "Damaged", 500, 1000);
        assert loan.getFines().size() == 2; assert loan.isReturned();
        assert library.inventoryReport().get(0).getCondition().equals("Damaged");
        assert library.availableBooks().isEmpty(); assert library.overdueReport(day.plusDays(11)).isEmpty();
        loan.getFines().forEach(librarian::collectFine);
        assert loan.getFines().stream().allMatch(Fine::isPaid);
        BookCopy goodCopy = book.addCopy("C2");
        Loan second = library.checkout(member, goodCopy, librarian, day, day.plusDays(7));
        library.checkIn(second, librarian, day.plusDays(3), "Good", 500, 0);
        assert library.availableBooks().contains(goodCopy); assert second.getFines().isEmpty();
        System.out.println("All library scenario checks passed.");
    }
}
