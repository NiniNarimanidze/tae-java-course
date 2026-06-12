/** @author Nino Narimanidze */
package homework7;

public class Book {

    private String title;
    private String author;
    private int year;

    public Book(String title) {
        this(title, "Unknown", 0);
    }

    public Book(String title, String author) {
        this(title, author, 0);
    }

    public Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
    }

    @Override
    public String toString() {
        return title + " by " + author + " (" + year + ")";
    }

    public static void main(String[] args) {
        Book book1 = new Book("Java");
        Book book2 = new Book("Java", "Bloch");
        Book book3 = new Book("Java", "Bloch", 2020);

        System.out.println(book1);
        System.out.println(book2);
        System.out.println(book3);
    }
}
