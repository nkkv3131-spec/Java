import java.util.ArrayList;
import java.util.List;

class Book {
    private String title;
    private String author;
    private String isbn;

    public Book(String title, String author, String isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
    }

    public String getIsbn() { return isbn; }
    public String toString() { return title + " by " + author + " (ISBN: " + isbn + ")"; }
}

class BookCollection {
    private List<Book> books = new ArrayList<Book>();

    public void addBook(Book book) { books.add(book); }
    public boolean removeBook(String isbn) {
        return books.removeIf(book -> book.getIsbn().equals(isbn));
    }
    public void displayBooks() {
        for (Book book : books) System.out.println(book);
    }
}

public class Exercise05 {
    public static void main(String[] args) {
        BookCollection collection = new BookCollection();
        collection.addBook(new Book("Wings of Fire", "A. P. J. Abdul Kalam", "101"));
        collection.addBook(new Book("The Alchemist", "Paulo Coelho", "102"));
        collection.displayBooks();

        collection.removeBook("101");
        System.out.println("After removal:");
        collection.displayBooks();
    }
}
