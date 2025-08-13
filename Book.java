import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Book {
    private String id;
    private String title;
    private String author;
    private boolean isAvailable;
    private LocalDate dueDate;

    public Book(String id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isAvailable = true;
        this.dueDate = null;
    }

   
    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public boolean isAvailable() { return isAvailable; }
    public LocalDate getDueDate() { return dueDate; }

    public void setAvailable(boolean available) { isAvailable = available; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }

    @Override
    public String toString() {
        return "ID: " + id + " | Title: " + title + " | Author: " + author +
               " | Status: " + (isAvailable ? "Available" : "Checked Out" +
               (dueDate != null ? " (Due: " + dueDate.format(DateTimeFormatter.ISO_DATE) + ")" : ""));
    }
}