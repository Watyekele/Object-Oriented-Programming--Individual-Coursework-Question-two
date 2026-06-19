
public class Book {

    // All fields are PRIVATE — only accessible through getters/setters (encapsulation)
    private String isbn;
    private String title;
    private String author;
    private boolean available; // true = can be borrowed, false = currently on loan

    //  Constructor 1: minimal — author unknown/not provided 
    public Book(String isbn, String title) {
        this.isbn      = isbn;
        this.title     = title;
        this.author    = "Unknown";
        this.available = true; // every new book starts as available
    }

    //  Constructor 2 (overload): full details provided 
    public Book(String isbn, String title, String author) {
        this.isbn      = isbn;
        this.title     = title;
        this.author    = author;
        this.available = true;
    }

    // Getters (accessors) 
    public String  getIsbn()      { return isbn; }
    public String  getTitle()     { return title; }
    public String  getAuthor()    { return author; }
    public boolean isAvailable()  { return available; }

    //  Setters (mutators) 
    public void setAvailable(boolean available) { this.available = available; }
    public void setAuthor(String author)        { this.author = author; }

    //  toString: human-readable description of a Book object 
    @Override
    public String toString() {
        return "Book[ISBN=" + isbn +
               ", Title=\"" + title + "\"" +
               ", Author=" + author +
               ", Available=" + (available ? "Yes" : "On Loan") + "]";
    }
}
