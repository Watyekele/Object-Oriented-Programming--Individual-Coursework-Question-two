
public class LibraryDemo {

    public static void main(String[] args) {

        //  Create the library 
        Library lib = new Library();

        //  Register two members 
        System.out.println("\n>>> Registering members:");
        Member alice = new Member("M001", "Alice Nakamura");
        Member bob   = new Member("M002", "Bob Ssemakula");
        lib.registerMember(alice);
        lib.registerMember(bob);

        //  Add three books 
        System.out.println("\n>>> Adding books:");
        // Constructor 1 used here (no author supplied)
        Book b1 = new Book("978-0-13-468599-1", "Clean Code");
        // Constructor 2 used here (full details)
        Book b2 = new Book("978-0-13-235088-4", "The Pragmatic Programmer", "Hunt & Thomas");
        Book b3 = new Book("978-0-06-112008-4", "To Kill a Mockingbird", "Harper Lee");
        lib.addBook(b1);
        lib.addBook(b2);
        lib.addBook(b3);

        //  Print state BEFORE any loans 
        System.out.println("\n>>> State BEFORE lending:");
        lib.printState();

        //  Lend some books 
        System.out.println(">>> Lending operations:");
        lib.lendBook("M001", "978-0-13-468599-1"); // Alice borrows Clean Code
        lib.lendBook("M002", "978-0-13-235088-4"); // Bob borrows Pragmatic Programmer
        lib.lendBook("M001", "978-0-06-112008-4"); // Alice borrows Mockingbird (ok — members can hold many)

        //  REJECTED loan: book already on loan 
        System.out.println("\n>>> Attempting to lend an already-loaned book:");
        lib.lendBook("M002", "978-0-13-468599-1"); // Bob tries to borrow Clean Code → REJECTED

        // Print state AFTER lending 
        System.out.println("\n>>> State AFTER lending (before return):");
        lib.printState();

        //  Return a book 
        System.out.println(">>> Returning Clean Code:");
        lib.returnBook("978-0-13-468599-1");

        //  Now it can be borrowed again 
        System.out.println("\n>>> Bob borrows Clean Code after Alice returns it:");
        lib.lendBook("M002", "978-0-13-468599-1");

        //  Final state 
        System.out.println("\n>>> Final state AFTER return and re-loan:");
        lib.printState();

        //  Search demo 
        System.out.println(">>> Search for 'mockingbird':");
        Book found = lib.searchByTitle("mockingbird");
        System.out.println("   Found: " + found);
    }
}
