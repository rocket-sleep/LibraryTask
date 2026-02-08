import java.util.List;
import java.util.ArrayList;

public class Library {
    private List<Book> books;

    public Library() {
        this.books = new ArrayList<>();   
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public List<Book> findBooksByAuthor(String authorName) {
        List<Book> results = new ArrayList<>();
        for (Book book : this.books) {
            if (book.getAuthor().equals(authorName)) {
                results.add(book);
            }
        }
        return results;
    }

    public List<Book> findBooksByTitle(String bookTitle) {
        List<Book> results = new ArrayList<>();
        for (Book book : this.books) {
            if (book.getTitle().equals(bookTitle)) {
                results.add(book);
            }
        }
        return results;
    }

    public Book findBookByISBN(String bookISBN) {
        for (Book book : this.books) {
            if (book.getISBN().equals(bookISBN)) {
                return book;
            }
        }
        return null;
    }

    public int getBorrowedCount() {
        int count = 0;
        for (Book book : this.books) {
            if (book.isBorrowed()) {
                count++;
            }
        }
        return count;
    }

    public boolean borrowBook(String isbn) {
        Book book = findBookByISBN(isbn);
        
        if (book == null) {
            return false;
        }
        if (book.isAReferenceBook()) {
            return false;
        }
        if (book.isBorrowed()) {
            return false;
        }
        book.setBorrowed(true);
        return true;
    }

}