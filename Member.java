import java.util.ArrayList;
import java.util.List;


public class Member {

    private String     memberId;
    private String     name;
    private List<Loan> loans; // the loans currently held by this member

    //  Constructor 
    public Member(String memberId, String name) {
        this.memberId = memberId;
        this.name     = name;
        this.loans    = new ArrayList<>(); // start with an empty list
    }

    //  Getters 
    public String     getMemberId() { return memberId; }
    public String     getName()     { return name; }
    public List<Loan> getLoans()    { return loans; }

    //  Add a new loan to this member's list 
    public void addLoan(Loan loan) {
        loans.add(loan);
    }

    //  Remove a loan when a book is returned 
    public void removeLoan(Loan loan) {
        loans.remove(loan);
    }

    //  toString 
    @Override
    public String toString() {
        return "Member[ID=" + memberId +
               ", Name=" + name +
               ", ActiveLoans=" + loans.size() + "]";
    }
}
