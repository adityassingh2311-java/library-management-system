import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Database Connection class
 * Handles H2 embedded database connectivity using JDBC
 * H2 is used for easy setup without external database installation
 */
public class DBConnection {
    private static final String URL = "jdbc:h2:./library_db";
    private static final String USERNAME = "sa";
    private static final String PASSWORD = "";
    private static boolean initialized = false;
    
    /**
     * Establishes and returns a database connection
     * @return Connection object
     * @throws SQLException if connection fails
     */
    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("org.h2.Driver");
            Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            
            // Initialize database schema on first connection
            if (!initialized) {
                initializeDatabase(conn);
                initialized = true;
            }
            
            return conn;
        } catch (ClassNotFoundException e) {
            throw new SQLException("H2 JDBC Driver not found", e);
        }
    }
    
    /**
     * Creates database tables and inserts sample data
     */
    private static void initializeDatabase(Connection conn) throws SQLException {
        Statement stmt = conn.createStatement();
        
        // Create books table
        stmt.execute("CREATE TABLE IF NOT EXISTS books (" +
                    "book_id INT PRIMARY KEY AUTO_INCREMENT, " +
                    "title VARCHAR(100) NOT NULL, " +
                    "author VARCHAR(100) NOT NULL, " +
                    "available BOOLEAN DEFAULT TRUE)");
        
        // Create users table
        stmt.execute("CREATE TABLE IF NOT EXISTS users (" +
                    "user_id INT PRIMARY KEY AUTO_INCREMENT, " +
                    "name VARCHAR(100) NOT NULL)");
        
        // Create transactions table
        stmt.execute("CREATE TABLE IF NOT EXISTS transactions (" +
                    "transaction_id INT PRIMARY KEY AUTO_INCREMENT, " +
                    "book_id INT NOT NULL, " +
                    "user_id INT NOT NULL, " +
                    "issue_date DATE NOT NULL, " +
                    "return_date DATE, " +
                    "FOREIGN KEY (book_id) REFERENCES books(book_id), " +
                    "FOREIGN KEY (user_id) REFERENCES users(user_id))");
        
        // Check if sample data already exists
        var rs = stmt.executeQuery("SELECT COUNT(*) FROM books");
        rs.next();
        if (rs.getInt(1) == 0) {
            // Insert sample data
            stmt.execute("INSERT INTO books (title, author, available) VALUES " +
                        "('The Great Gatsby', 'F. Scott Fitzgerald', TRUE), " +
                        "('To Kill a Mockingbird', 'Harper Lee', TRUE), " +
                        "('1984', 'George Orwell', TRUE)");
            
            stmt.execute("INSERT INTO users (name) VALUES " +
                        "('John Doe'), " +
                        "('Jane Smith')");
        }
        
        stmt.close();
    }
}
