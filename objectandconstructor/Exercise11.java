import java.util.ArrayList;
import java.util.List;

class Book {
    private String title;
    private String author;

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
    }
    public String getTitle() { return title; }
    public String toString() { return title + " by " + author; }
}

class Library {
    private List<Book> books = new ArrayList<Book>();
    public void addBook(Book book) { books.add(book); }
    public boolean removeBook(String title) {
        return books.removeIf(book -> book.getTitle().equalsIgnoreCase(title));
    }
    public void displayBooks() {
        for (Book book : books) System.out.println(book);
    }
}

public class Exercise11 {
    public static void main(String[] args) {
        Library library = new Library();
        library.addBook(new Book("Java Basics", "James"));
        library.addBook(new Book("OOP in Java", "Mary"));
        library.displayBooks();
        library.removeBook("Java Basics");
        System.out.println("After removal:");
        library.displayBooks();
    }
}
