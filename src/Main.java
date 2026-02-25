import java.util.List;
import java.util.Scanner;

/**
 * Main Class - Entry point for Library Management System
 * Provides menu-driven console interface
 */
public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final LibraryService libraryService = new LibraryService();
    
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("  LIBRARY MANAGEMENT SYSTEM");
        System.out.println("========================================\n");
        
        boolean running = true;
        
        while (running) {
            displayMenu();
            int choice = getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1:
                    addBook();
                    break;
                case 2:
                    viewAllBooks();
                    break;
                case 3:
                    addUser();
                    break;
                case 4:
                    issueBook();
                    break;
                case 5:
                    returnBook();
                    break;
                case 6:
                    System.out.println("\nThank you for using Library Management System!");
                    running = false;
                    break;
                default:
                    System.out.println("\nInvalid choice! Please try again.\n");
            }
        }
        
        scanner.close();
    }
    
    /**
     * Displays the main menu
     */
    private static void displayMenu() {
        System.out.println("========================================");
        System.out.println("           MAIN MENU");
        System.out.println("========================================");
        System.out.println("1. Add Book");
        System.out.println("2. View All Books");
        System.out.println("3. Add User");
        System.out.println("4. Issue Book");
        System.out.println("5. Return Book");
        System.out.println("6. Exit");
        System.out.println("========================================");
    }
    
    /**
     * Handles adding a new book
     */
    private static void addBook() {
        System.out.println("\n--- Add New Book ---");
        scanner.nextLine(); // Clear buffer
        
        System.out.print("Enter book title: ");
        String title = scanner.nextLine();
        
        System.out.print("Enter author name: ");
        String author = scanner.nextLine();
        
        Book book = new Book(title, author);
        
        if (libraryService.addBook(book)) {
            System.out.println("✓ Book added successfully!\n");
        } else {
            System.out.println("✗ Failed to add book.\n");
        }
    }
    
    /**
     * Displays all books in the library
     */
    private static void viewAllBooks() {
        System.out.println("\n--- All Books ---");
        List<Book> books = libraryService.viewAllBooks();
        
        if (books.isEmpty()) {
            System.out.println("No books available in the library.\n");
        } else {
            System.out.println("========================================");
            for (Book book : books) {
                System.out.println(book);
            }
            System.out.println("========================================\n");
        }
    }
    
    /**
     * Handles adding a new user
     */
    private static void addUser() {
        System.out.println("\n--- Add New User ---");
        scanner.nextLine(); // Clear buffer
        
        System.out.print("Enter user name: ");
        String name = scanner.nextLine();
        
        User user = new User(name);
        
        if (libraryService.addUser(user)) {
            System.out.println("✓ User added successfully!\n");
        } else {
            System.out.println("✗ Failed to add user.\n");
        }
    }
    
    /**
     * Handles issuing a book to a user
     */
    private static void issueBook() {
        System.out.println("\n--- Issue Book ---");
        
        int bookId = getIntInput("Enter book ID: ");
        int userId = getIntInput("Enter user ID: ");
        
        if (libraryService.issueBook(bookId, userId)) {
            System.out.println("✓ Book issued successfully!\n");
        } else {
            System.out.println("✗ Failed to issue book.\n");
        }
    }
    
    /**
     * Handles returning a book
     */
    private static void returnBook() {
        System.out.println("\n--- Return Book ---");
        
        int bookId = getIntInput("Enter book ID: ");
        
        if (libraryService.returnBook(bookId)) {
            System.out.println("✓ Book returned successfully!\n");
        } else {
            System.out.println("✗ Failed to return book.\n");
        }
    }
    
    /**
     * Helper method to get integer input with validation
     * @param prompt Message to display
     * @return Valid integer input
     */
    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return scanner.nextInt();
            } catch (Exception e) {
                System.out.println("Invalid input! Please enter a number.");
                scanner.nextLine(); // Clear buffer
            }
        }
    }
}
