public class Book {

    public enum BookType {
        STANDARD,
        REFERENCE
    }

    private String title;
    private String author;
    private String isbn;
    private BookType type;
    private boolean borrowed;

    public Book(String title, String author, String isbn, BookType type) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.borrowed = false;
        this.type = type;
    }

    public String getTitle() {
        return this.title;
    }

    public String getISBN() {
        return this.isbn;
    }

    public String getAuthor() {
        return this.author;
    }

    public boolean isAReferenceBook() {
        return this.type == BookType.REFERENCE;
    }

    public boolean isBorrowed() {
        return this.borrowed;
    }

    public void setBorrowed(boolean borrowed) {
        this.borrowed = borrowed;
    }
}