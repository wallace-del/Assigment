package week9.librarymanagement;
// Library.java
public class Library {
    private Book[] books;
    private int count;

    public Library() {
        books = new Book[10];
        count = 0;
    }

    public void addBook(Book b) {
        if(count < 10) {
            books[count++] = b;
            System.out.println(b.getIsbn() + " added to library.");
        } else {
            System.out.println("Library is full.");
        }
    }

    public void issueBook(String isbn) {
        for(int i = 0; i < count; i++) {
            if(books[i].getIsbn().equals(isbn)) {
                books[i].issueBook();
                return;
            }
        }
        System.out.println("Book not found.");
    }

    public void returnBook(String isbn) {
        for(int i = 0; i < count; i++) {
            if(books[i].getIsbn().equals(isbn)) {
                books[i].returnBook();
                return;
            }
        }
        System.out.println("Book not found.");
    }

    public void listAvailableBooks() {
        System.out.println("Available Books:");
        for(int i = 0; i < count; i++) {
            if(books[i].isAvailable()) {
                books[i].displayBookInfo();
            }
        }
    }
}