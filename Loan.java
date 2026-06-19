import java.time.LocalDate;


public class Loan {

    private Book      book;       // the book being borrowed
    private Member    member;     // the member borrowing it
    private LocalDate borrowDate; // when the book was taken out
    private LocalDate dueDate;    // when it must be returned

    //  Constructor 
    public Loan(Book book, Member member) {
        this.book       = book;
        this.member     = member;
        this.borrowDate = LocalDate.now();            // today
        this.dueDate    = LocalDate.now().plusDays(14); // 2-week loan period
    }

    //  Getters 
    public Book      getBook()       { return book; }
    public Member    getMember()     { return member; }
    public LocalDate getBorrowDate() { return borrowDate; }
    public LocalDate getDueDate()    { return dueDate; }

    //  toString 
    @Override
    public String toString() {
        return "Loan[Book=\"" + book.getTitle() + "\"" +
               ", Member=" + member.getName() +
               ", Borrowed=" + borrowDate +
               ", Due=" + dueDate + "]";
    }
}
