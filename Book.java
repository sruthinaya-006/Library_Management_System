
public class Book {

    private int id;
    private String name;
    private String author;
    private boolean available;

    // Constructor
    public Book(int id, String name, String author) {
        this.id = id;
        this.name = name;
        this.author = author;
        this.available = true;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isAvailable() {
        return available;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    // Display book details
    public void display() {
        System.out.println("Book ID: " + id);
        System.out.println("Book Name: " + name);
        System.out.println("Author: " + author);
        System.out.println("Available: " + available);
    }
}
