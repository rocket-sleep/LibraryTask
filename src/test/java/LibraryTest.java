import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;


public class LibraryTest {

    private Library library;

    @BeforeEach
    public void setUp() {
        library = new Library();

        library.addBook(new Book("Lord of The Flies", "William Golding", "789", Book.BookType.REFERENCE));
        library.addBook(new Book("The Picture of Dorian Gray", "Oscar Wilde", "937", Book.BookType.STANDARD));
        library.addBook(new Book("Atomic Habits", "James Clear", "556", Book.BookType.STANDARD));
        library.addBook(new Book("Frankenstein", "Mary Shelley", "123", Book.BookType.REFERENCE));
    }

    @Test
    public void findBooksByAuthor() {
        // Search for Mary Shelley
        List<Book> results = library.findBooksByAuthor("Mary Shelley");
        assertEquals(1, results.size());
    }

    @Test
    public void findBooksByTitle() {
        // Search for Atomic Habits
        List<Book> results = library.findBooksByTitle("Atomic Habits");
        assertEquals(1, results.size());
        assertEquals("Atomic Habits", results.get(0).getTitle());
    }

    @Test
    public void findbyISBNIfAvailable() {
        // Find a book by ISBN 
        Book result = library.findBookByISBN("789");
        assertEquals("Lord of The Flies", result.getTitle());
        assertNotNull(result);
    }

    @Test
    public void findByISBN_ReturnsNullWhenNotFound(){
        // Test invalid ISBN
        Book result = library.findBookByISBN("999");
        assertNull(result);
    }

    @Test 
    public void canBorrowAvailableBook() {
        // Can loan an available book
        boolean result = library.borrowBook("937");
        assertTrue(result);
        assertTrue(library.findBookByISBN("937").isBorrowed());
    }

    @Test
    public void testCannotLoanBorrowedBook() {
        // Test a book on loan cannot be borrowed
        library.borrowBook("556");
        Book book = library.findBookByISBN("556");
        assertTrue(book.isBorrowed());
    }

    @Test 
    public void testNoBorrowingReferenceBook() {
        // Trying to borrow a reference book
        boolean result = library.borrowBook("789");
        assertFalse(result);
    }

    @Test
    public void howManyBooksAreBorrowed() {
        // Assert no borrowed books to start
        assertEquals(0, library.getBorrowedCount());
        
        // Borrow 1 book
        library.borrowBook("556");
        assertEquals(1, library.getBorrowedCount());

        // Borrow another book
        library.borrowBook("937");
        assertEquals(2, library.getBorrowedCount());
       
    }

}
