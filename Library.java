
import java.util.ArrayList;
import java.io.*;

public class Library {

    private ArrayList<Book> books = new ArrayList<>();

    private final String FILE_NAME = "books.txt";

    // Constructor
    public Library() {
        loadBooks();
    }

    // Add Book
    public void addBook(Book book) {

        for (Book b : books) {
            if (b.getId() == book.getId()) {
                System.out.println("Book ID already exists!");
                return;
            }
        }

        books.add(book);
        saveBooks();

        System.out.println("Book added successfully!");
    }

    // Display Books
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

    // Search Book
    public void searchBook(int id) {

        for (Book b : books) {
            if (b.getId() == id) {
                b.display();
                return;
            }
        }

        System.out.println("Book not found!");
    }

    // Update Book
    public void updateBook(int id, String name, String author) {

        for (Book b : books) {
            if (b.getId() == id) {

                b.setName(name);
                b.setAuthor(author);

                saveBooks();

                System.out.println("Book updated successfully!");
                return;
            }
        }

        System.out.println("Book not found!");
    }

    // Borrow Book
    public void borrowBook(int id) {

        for (Book b : books) {
            if (b.getId() == id) {

                if (b.isAvailable()) {
                    b.setAvailable(false);
                    saveBooks();
                    System.out.println("Book borrowed successfully!");
                } else {
                    System.out.println("Book is already borrowed!");
                }

                return;
            }
        }

        System.out.println("Book not found!");
    }

    // Return Book
    public void returnBook(int id) {

        for (Book b : books) {
            if (b.getId() == id) {

                if (!b.isAvailable()) {
                    b.setAvailable(true);
                    saveBooks();
                    System.out.println("Book returned successfully!");
                } else {
                    System.out.println("Book was not borrowed!");
                }

                return;
            }
        }

        System.out.println("Book not found!");
    }

    // Delete Book
    public void deleteBook(int id) {

        for (Book b : books) {
            if (b.getId() == id) {

                if (!b.isAvailable()) {
                    System.out.println("Return the book before deleting!");
                    return;
                }

                books.remove(b);
                saveBooks();

                System.out.println("Book deleted successfully!");
                return;
            }
        }

        System.out.println("Book not found!");
    }

    // Save Books to File
    private void saveBooks() {

        try (BufferedWriter writer =
                new BufferedWriter(new FileWriter(FILE_NAME))) {

            for (Book b : books) {
                writer.write(
                    b.getId() + "|" +
                    b.getName() + "|" +
                    b.getAuthor() + "|" +
                    b.isAvailable()
                );

                writer.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error saving books: " + e.getMessage());
        }
    }

    // Load Books from File
    private void loadBooks() {

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader =
                new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split("\\|", -1);

                if (data.length == 4) {

                    int id = Integer.parseInt(data[0]);

                    Book book = new Book(
                        id,
                        data[1],
                        data[2]
                    );

                    book.setAvailable(Boolean.parseBoolean(data[3]));

                    books.add(book);
                }
            }

        } catch (IOException | NumberFormatException e) {
            System.out.println("Error loading books: " + e.getMessage());
        }
    }
}
