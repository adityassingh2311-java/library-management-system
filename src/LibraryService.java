import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Library Service Class
 * Contains business logic for library operations
 */
public class LibraryService {
    
    /**
     * Adds a new book to the library
     * @param book Book object to add
     * @return true if successful, false otherwise
     */
    public boolean addBook(Book book) {
        String query = "INSERT INTO books (title, author, available) VALUES (?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setString(1, book.getTitle());
            pstmt.setString(2, book.getAuthor());
            pstmt.setBoolean(3, true);
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Error adding book: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Retrieves all books from the library
     * @return List of all books
     */
    public List<Book> viewAllBooks() {
        List<Book> books = new ArrayList<>();
        String query = "SELECT * FROM books";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query);
             ResultSet rs = pstmt.executeQuery()) {
            
            while (rs.next()) {
                Book book = new Book(
                    rs.getInt("book_id"),
                    rs.getString("title"),
                    rs.getString("author"),
                    rs.getBoolean("available")
                );
                books.add(book);
            }
            
        } catch (SQLException e) {
            System.err.println("Error retrieving books: " + e.getMessage());
        }
        
        return books;
    }
    
    /**
     * Adds a new user to the system
     * @param user User object to add
     * @return true if successful, false otherwise
     */
    public boolean addUser(User user) {
        String query = "INSERT INTO users (name) VALUES (?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setString(1, user.getName());
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Error adding user: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Issues a book to a user
     * @param bookId ID of the book to issue
     * @param userId ID of the user
     * @return true if successful, false otherwise
     */
    public boolean issueBook(int bookId, int userId) {
        Connection conn = null;
        
        try {
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false);
            
            // Check if book is available
            String checkQuery = "SELECT available FROM books WHERE book_id = ?";
            PreparedStatement checkStmt = conn.prepareStatement(checkQuery);
            checkStmt.setInt(1, bookId);
            ResultSet rs = checkStmt.executeQuery();
            
            if (!rs.next()) {
                System.out.println("Book not found!");
                return false;
            }
            
            if (!rs.getBoolean("available")) {
                System.out.println("Book is not available!");
                return false;
            }
            
            // Insert transaction
            String transQuery = "INSERT INTO transactions (book_id, user_id, issue_date) VALUES (?, ?, ?)";
            PreparedStatement transStmt = conn.prepareStatement(transQuery);
            transStmt.setInt(1, bookId);
            transStmt.setInt(2, userId);
            transStmt.setDate(3, Date.valueOf(LocalDate.now()));
            transStmt.executeUpdate();
            
            // Update book availability
            String updateQuery = "UPDATE books SET available = FALSE WHERE book_id = ?";
            PreparedStatement updateStmt = conn.prepareStatement(updateQuery);
            updateStmt.setInt(1, bookId);
            updateStmt.executeUpdate();
            
            conn.commit();
            return true;
            
        } catch (SQLException e) {
            System.err.println("Error issuing book: " + e.getMessage());
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    System.err.println("Error rolling back: " + ex.getMessage());
                }
            }
            return false;
        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException e) {
                    System.err.println("Error closing connection: " + e.getMessage());
                }
            }
        }
    }
    
    /**
     * Returns a book to the library
     * @param bookId ID of the book to return
     * @return true if successful, false otherwise
     */
    public boolean returnBook(int bookId) {
        Connection conn = null;
        
        try {
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false);
            
            // Update transaction with return date
            String transQuery = "UPDATE transactions SET return_date = ? " +
                              "WHERE book_id = ? AND return_date IS NULL";
            PreparedStatement transStmt = conn.prepareStatement(transQuery);
            transStmt.setDate(1, Date.valueOf(LocalDate.now()));
            transStmt.setInt(2, bookId);
            int transRows = transStmt.executeUpdate();
            
            if (transRows == 0) {
                System.out.println("No active transaction found for this book!");
                return false;
            }
            
            // Update book availability
            String updateQuery = "UPDATE books SET available = TRUE WHERE book_id = ?";
            PreparedStatement updateStmt = conn.prepareStatement(updateQuery);
            updateStmt.setInt(1, bookId);
            updateStmt.executeUpdate();
            
            conn.commit();
            return true;
            
        } catch (SQLException e) {
            System.err.println("Error returning book: " + e.getMessage());
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    System.err.println("Error rolling back: " + ex.getMessage());
                }
            }
            return false;
        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException e) {
                    System.err.println("Error closing connection: " + e.getMessage());
                }
            }
        }
    }
}
