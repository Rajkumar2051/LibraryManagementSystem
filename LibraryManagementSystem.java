import java.util.*;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class LibraryManagementSystem {
    private static List<Book> books = new ArrayList<>();
    private static List<Member> members = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        initializeSampleData();
        
        while (true) {
            System.out.println("\n===== Library Management System =====");
            System.out.println("1. Add Book");
            System.out.println("2. Add Member");
            System.out.println("3. Display All Books");
            System.out.println("4. Display All Members");
            System.out.println("5. Borrow Book");
            System.out.println("6. Return Book");
            System.out.println("7. Search Books");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println(" Invalid input. Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1: addBook(); break;
                case 2: addMember(); break;
                case 3: displayAllBooks(); break;
                case 4: displayAllMembers(); break;
                case 5: borrowBook(); break;
                case 6: returnBook(); break;
                case 7: searchBooks(); break;
                case 8:
                    System.out.println("🚪 Exiting system. Goodbye!");
                    scanner.close();
                    System.exit(0);
                default:
                    System.out.println(" Invalid choice. Please try again.");
            }
        }
    }

    private static void initializeSampleData() {
        books.add(new Book("B001", "The Great Gatsby", "F. Scott Fitzgerald"));
        books.add(new Book("B002", "To Kill a Mockingbird", "Harper Lee"));
        books.add(new Book("B003", "1984", "George Orwell"));
        
        members.add(new Member("M001", "Raj Sharma"));
        members.add(new Member("M002", "Sonu Sharma"));
    }


    private static void addBook() {
        System.out.println("\n📖 Add New Book");
        System.out.print("Enter Book ID: ");
        String id = scanner.nextLine();
        
        System.out.print("Enter Title: ");
        String title = scanner.nextLine();
        
        System.out.print("Enter Author: ");
        String author = scanner.nextLine();
        
        books.add(new Book(id, title, author));
        System.out.println(" Book added successfully!");
    }


    private static void addMember() {
        System.out.println("\n👤 Add New Member");
        System.out.print("Enter Member ID: ");
        String id = scanner.nextLine();
        
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        
        members.add(new Member(id, name));
        System.out.println(" Member added successfully!");
    }

   
    private static void displayAllBooks() {
        System.out.println("\n All Books");
        if (books.isEmpty()) {
            System.out.println("No books available.");
        } else {
            books.forEach(System.out::println);
        }
    }

    private static void displayAllMembers() {
        System.out.println("\n👥 All Members");
        if (members.isEmpty()) {
            System.out.println("No members registered.");
        } else {
            members.forEach(member -> {
                System.out.println(member);
                if (!member.getBorrowedBooks().isEmpty()) {
                    System.out.println("  Borrowed Books:");
                    member.getBorrowedBooks().forEach(book -> 
                        System.out.println("  - " + book.getTitle() + " (Due: " + book.getDueDate() + ")"));
                }
            });
        }
    }

    private static void borrowBook() {
        System.out.println("\n Borrow Book");
        System.out.print("Enter Member ID: ");
        String memberId = scanner.nextLine();
        
        System.out.print("Enter Book ID: ");
        String bookId = scanner.nextLine();
        
        Member member = findMember(memberId);
        Book book = findBook(bookId);
        
        if (member == null) {
            System.out.println(" Member not found.");
            return;
        }
        
        if (book == null) {
            System.out.println(" Book not found.");
            return;
        }
        
        if (!book.isAvailable()) {
            System.out.println(" Book is already checked out.");
            return;
        }
        
        LocalDate dueDate = LocalDate.now().plusDays(14);
        book.setAvailable(false);
        book.setDueDate(dueDate);
        member.borrowBook(book);
        
        System.out.println(" Book borrowed successfully!");
        System.out.println(" Due Date: " + dueDate.format(DateTimeFormatter.ISO_DATE));
    }

    
    private static void returnBook() {
        System.out.println("\n Return Book");
        System.out.print("Enter Member ID: ");
        String memberId = scanner.nextLine();
        
        System.out.print("Enter Book ID: ");
        String bookId = scanner.nextLine();
        
        Member member = findMember(memberId);
        Book book = findBook(bookId);
        
        if (member == null || book == null) {
            System.out.println(" Invalid member or book ID.");
            return;
        }
        
        if (book.isAvailable()) {
            System.out.println(" This book is not checked out.");
            return;
        }
        
        if (!member.getBorrowedBooks().contains(book)) {
            System.out.println(" This member didn't borrow this book.");
            return;
        }
        
        if (LocalDate.now().isAfter(book.getDueDate())) {
            long daysLate = ChronoUnit.DAYS.between(book.getDueDate(), LocalDate.now());
            System.out.println(" Book returned " + daysLate + " days late! Fine: $" + (daysLate * 0.50));
        }
        
        book.setAvailable(true);
        book.setDueDate(null);
        member.returnBook(book);
        
        System.out.println("Book returned successfully!");
    }

  
    private static void searchBooks() {
        System.out.println("\n Search Books");
        System.out.print("Enter search term (title/author): ");
        String term = scanner.nextLine().toLowerCase();
        
        List<Book> results = books.stream()
            .filter(book -> book.getTitle().toLowerCase().contains(term) || 
                           book.getAuthor().toLowerCase().contains(term))
            .toList();
        
        if (results.isEmpty()) {
            System.out.println(" No books found.");
        } else {
            System.out.println(" Found " + results.size() + " book(s):");
            results.forEach(System.out::println);
        }
    }

  
    private static Member findMember(String id) {
        return members.stream()
            .filter(member -> member.getId().equalsIgnoreCase(id))
            .findFirst()
            .orElse(null);
    }

    private static Book findBook(String id) {
        return books.stream()
            .filter(book -> book.getId().equalsIgnoreCase(id))
            .findFirst()
            .orElse(null);
    }
}