package week9.librarymanagement;

public class Book {
    private String title;
    private String author;
    private String isbn;
    private boolean isIssued;

    // Constructor
    public Book(String title, String author, String isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.isIssued = false;
    }

    // Getter
    public String getIsbn() {
        return isbn;
    }

    // Issue book
    public void issueBook() {
        if (!isIssued) {
            isIssued = true;
            System.out.println(title + " has been issued.");
        } else {
            System.out.println(title + " is already issued.");
        }
    }

    // Return book
    public void returnBook() {
        if (isIssued) {
            isIssued = false;
            System.out.println(title + " has been returned.");
        } else {
            System.out.println(title + " was not issued.");
        }
    }

    // Display book info
    public void displayBookInfo() {
        System.out.println("Title: " + title +
                ", Author: " + author +
                ", ISBN: " + isbn +
                ", Issued: " + isIssued);
    }

    // Check availability
    public boolean isAvailable() {
        return !isIssued;
    }

    public static void main(String[] args) {
        Book book1 = new Book("Java Basics", "John Doe", "ISBN001");
        Book book2 = new Book("Data Structures", "Jane Smith", "ISBN002");

        book1.displayBookInfo();
        book1.issueBook();
        book1.displayBookInfo();
        book1.returnBook();

        System.out.println();

        book2.displayBookInfo();
        book2.issueBook();
    }
}