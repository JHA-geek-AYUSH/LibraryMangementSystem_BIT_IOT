public class Library {
    String id;
    String title;
    String author;
    String publisher;
    int year;
    String isbn;
    int copies;

    public Library(String id, String title, String author, String publisher,
                   int year, String isbn, int copies) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.publisher = publisher;
        this.year = year;
        this.isbn = isbn;
        this.copies = copies;
    }
}
