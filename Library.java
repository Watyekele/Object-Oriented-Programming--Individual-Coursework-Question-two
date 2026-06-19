import java.util.ArrayList;
import java.util.List;


public class Library {

    private List<Book>   books;   // all books in the collection
    private List<Member> members; // all registered members

    //  Constructor 
    public Library() {
        this.books   = new ArrayList<>();
        this.members = new ArrayList<>();
    }

    //  Add a book to the collection 
    public void addBook(Book book) {
        books.add(book);
        System.out.println("  [+] Book added: " + book.getTitle());
    }

    //  Register a new member 
    public void registerMember(Member member) {
        members.add(member);
        System.out.println("  [+] Member registered: " + member.getName());
    }

    //  Lend a book to a member 
    // Business rule: a book may only have ONE active loan at any time.
    public void lendBook(String memberId, String isbn) {
        // 1. Find the book by ISBN
        Book book = findBookByIsbn(isbn);
        if (book == null) {
            System.out.println("  [!] REJECTED: Book with ISBN " + isbn + " not found.");
            return;
        }

        // 2. Check availability — ENFORCE the business rule
        if (!book.isAvailable()) {
            System.out.println("  [!] REJECTED: \"" + book.getTitle() + "\" is already on loan.");
            return;
        }

        // 3. Find the member
        Member member = findMemberById(memberId);
        if (member == null) {
            System.out.println("  [!] REJECTED: Member ID " + memberId + " not found.");
            return;
        }

        // 4. Create the loan, update book status, update member's loan list
        Loan loan = new Loan(book, member);
        book.setAvailable(false); // mark book as on loan
        member.addLoan(loan);     // add to member's active loans

        System.out.println("  [✓] Loan created: \"" + book.getTitle() +
                           "\" → " + member.getName() +
                           " (due: " + loan.getDueDate() + ")");
    }

    //  Return a book 
    public void returnBook(String isbn) {
        Book book = findBookByIsbn(isbn);
        if (book == null) {
            System.out.println("  [!] Book not found: " + isbn);
            return;
        }
        if (book.isAvailable()) {
            System.out.println("  [!] Book \"" + book.getTitle() + "\" was not on loan.");
            return;
        }

        // Find which member has this loan and remove it
        for (Member m : members) {
            for (Loan loan : m.getLoans()) {
                if (loan.getBook().getIsbn().equals(isbn)) {
                    m.removeLoan(loan);
                    book.setAvailable(true); // mark book as available again
                    System.out.println("  [✓] Returned: \"" + book.getTitle() +
                                       "\" from " + m.getName());
                    return;
                }
            }
        }
    }

    //  Search for a book by title (case-insensitive, partial match) 
    public Book searchByTitle(String title) {
        for (Book b : books) {
            if (b.getTitle().toLowerCase().contains(title.toLowerCase())) {
                return b;
            }
        }
        return null; // not found
    }

    //  Print the full state of the library 
    public void printState() {
        System.out.println("\n=== LIBRARY STATE ===");
        System.out.println("-- Books (" + books.size() + ") --");
        for (Book b : books) System.out.println("   " + b);
        System.out.println("-- Members (" + members.size() + ") --");
        for (Member m : members) {
            System.out.println("   " + m);
            for (Loan l : m.getLoans()) System.out.println("      " + l);
        }
        System.out.println("================\n");
    }

    //  Private helpers 
    private Book findBookByIsbn(String isbn) {
        for (Book b : books) {
            if (b.getIsbn().equals(isbn)) return b;
        }
        return null;
    }

    private Member findMemberById(String id) {
        for (Member m : members) {
            if (m.getMemberId().equals(id)) return m;
        }
        return null;
    }

    //  toString 
    @Override
    public String toString() {
        return "Library[Books=" + books.size() + ", Members=" + members.size() + "]";
    }
}
