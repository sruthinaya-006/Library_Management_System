
import java.util.ArrayList;

public class Library {

    private ArrayList<Book> books = new ArrayList<>();

    // Add book
    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added successfully!");
    }

    // Display all books
    public void displayBooks() {

        if (books.isEmpty()) {
            System.out.println("No books available!");
            return;
        }

        for (Book b : books) {
            b.display();
            System.out.println("----------------");
        }
    }

    // Search book
    public void searchBook(int id) {

        for (Book b : books) {
            if (b.getId() == id) {
                b.display();
                return;
            }
        }

        System.out.println("Book not found!");
    }

    // Borrow book
    public void borrowBook(int id) {

        for (Book b : books) {
            if (b.getId() == id) {

                if (b.isAvailable()) {
                    b.setAvailable(false);
                    System.out.println("Book borrowed successfully!");
                } else {
                    System.out.println("Book is already borrowed!");
                }

                return;
            }
        }

        System.out.println("Book not found!");
    }

    // Return book
    public void returnBook(int id) {

        for (Book b : books) {
            if (b.getId() == id) {

                if (!b.isAvailable()) {
                    b.setAvailable(true);
                    System.out.println("Book returned successfully!");
                } else {
                    System.out.println("Book was not borrowed!");
                }

                return;
            }
        }

        System.out.println("Book not found!");
    }

    // Delete book
    public void deleteBook(int id) {

        for (Book b : books) {
            if (b.getId() == id) {
                books.remove(b);
                System.out.println("Book deleted successfully!");
                return;
            }
        }

        System.out.println("Book not found!");
    }
}
