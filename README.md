# Lab 5 — Class Diagram Modeling

## Library Management System

Solution to the Lab Task 5 case study on slide 18. The main deliverable is a UML class diagram with attributes, methods, visibility, relationships, and multiplicity. A small Java implementation illustrates the design (in memory, not a production application).

## UML class diagram

```mermaid
classDiagram
direction TB
class Library {
  -catalog: List~Book~
  -members: List~Member~
  -loans: List~Loan~
  -reservations: List~Reservation~
  +addBook(book)
  +registerMember(member)
  +availableBooks() List~BookCopy~
  +reserve(member, book, date) Reservation
  +checkout(member, copy, librarian, date, dueDate) Loan
  +checkedOutBooks(member) List~Loan~
  +extendLoan(loan, today, newDueDate)
  +checkIn(loan, librarian, date, condition, fines)
  +overdueReport(today) List~Loan~
  +inventoryReport() List~BookCopy~
}
class Member {
  -memberId: String
  -name: String
  -contactDetails: String
  -active: boolean
  +getName() String
  +getContactDetails() String
  +isActive() boolean
  +setActive(active)
}
class Librarian {
  -librarianId: String
  -name: String
  +getName() String
  +collectFine(fine)
}
class Book {
  -isbn: String
  -title: String
  -author: String
  -copies: List~BookCopy~
  +addCopy(copyId) BookCopy
  +getCopies() List~BookCopy~
}
class BookCopy {
  -copyId: String
  -book: Book
  -condition: String
  -available: boolean
  +getCondition() String
  +isAvailable() boolean
  ~setCondition(condition)
  ~setAvailable(available)
}
class Loan {
  -member: Member
  -copy: BookCopy
  -checkoutBy: Librarian
  -checkinBy: Librarian
  -checkoutDate: LocalDate
  -dueDate: LocalDate
  -returnDate: LocalDate
  -fines: List~Fine~
  +getDueDate() LocalDate
  +isOverdue(today) boolean
  +isReturned() boolean
  ~extend(today, newDueDate)
  ~checkIn(librarian, date, condition, fines)
  +getFines() List~Fine~
}
class Reservation {
  -member: Member
  -book: Book
  -reservedDate: LocalDate
  -active: boolean
  +isActive() boolean
  +cancel()
  ~fulfill()
}
class Fine {
  -reason: String
  -amountCents: int
  -paid: boolean
  +getAmountCents() int
  +getReason() String
  +isPaid() boolean
  ~markPaid()
}
Library "1" o-- "0..*" Book : catalog
Library "1" o-- "0..*" Member : registers
Library "1" -- "0..*" Loan : tracks
Library "1" -- "0..*" Reservation : tracks
Member "1" -- "0..*" Loan : borrows
Member "1" -- "0..*" Reservation : places
Book "1" -- "0..*" Reservation : requested for
Book "1" *-- "0..*" BookCopy : contains
BookCopy "1" -- "0..*" Loan : loan history
Librarian "1" -- "0..*" Loan : checks out
Librarian "0..1" -- "0..*" Loan : checks in
Loan "1" *-- "0..2" Fine : incurs
```

## Requirements covered

| Requirement | Model / operation |
| --- | --- |
| Record user name, contact details, membership status | Member, Library.registerMember |
| Manage catalog and inventory | Book, BookCopy, Library.addBook, inventoryReport |
| View available books | Library.availableBooks |
| Reserve books | Reservation, Library.reserve |
| Check out books and view due dates | Loan, Library.checkout, checkedOutBooks, Loan.getDueDate |
| Extend only non-overdue loans | Library.extendLoan, Loan.extend, Loan.isOverdue |
| Generate overdue and inventory reports | Library.overdueReport, inventoryReport |
| Check in and update stock | Library.checkIn, Loan.checkIn |
| Record condition, assess late or damage fines | BookCopy.condition, Fine, Loan.checkIn |
| Collect fines | Librarian.collectFine |

## Relationships

- Library aggregates catalog books and registered members; their records can exist independently.
- Each Book owns zero or more BookCopy records (composition).
- A Member can have multiple Loans and Reservations; each belongs to one Member.
- Each Reservation requests one Book. A Book may have many Reservations.
- A BookCopy can have multiple historical Loans but at most one active Loan at a time.
- Each Loan has one checkout Librarian and zero or one check-in Librarian.
- Each Loan owns zero to two Fine records (late return and damage); composition.
- Library tracks loan and reservation records through associations.

Visibility: `-` private, `+` public, `~` package-private. The diagram shows key fields and operations; routine getters and constructors are omitted for readability. No inheritance is necessary for this case study.

## Assumptions

- Book is a catalog title; BookCopy represents an individual physical copy.
- Only registered active members may borrow or reserve. Reservations are title-level and fulfilled in insertion order; the first active reservation has priority.
- An extension is allowed on the due date but not afterward. A returned loan cannot be extended.
- The librarian supplies optional fine amounts in integer cents; the task does not specify fee rates or loan periods.
- A damaged copy is recorded in inventory but unavailable for checkout. An undamaged returned copy is available again.
- Reports are lists of matching loan/copy records; persistence, authentication, UI and repair workflow are outside this exercise.

## Run the Java example

Requires Java 17 or later. No dependencies.

```bash
javac -d out src/*.java
java -ea -cp out Demo
```

The demo uses assertions to exercise reservations, checkout, due date, extension, overdue reporting, rejection of overdue extensions, damaged return, fines, payment and normal return.

## Files

- `diagrams/class-diagram.mmd` — editable Mermaid source (rendered above)
- `diagrams/class-diagram.dot` — editable Graphviz source
- `src/` — Java classes and scenario checks

To export SVG or PNG locally with Graphviz installed:

```bash
dot -Tsvg diagrams/class-diagram.dot -o diagrams/class-diagram.svg
dot -Tpng diagrams/class-diagram.dot -o diagrams/class-diagram.png
```

Source: Lab 5 — Class Diagram Modeling, slide 18; slide 16 used as the modeling example.
