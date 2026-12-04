public class Librarian {
    private final String librarianId;
    private final String name;
    public Librarian(String librarianId, String name) { this.librarianId = librarianId; this.name = name; }
    public String getName() { return name; }
    public String getLibrarianId() { return librarianId; }
    public void collectFine(Fine fine) { fine.markPaid(); }
}
