# Library Management System

A console-based Library Management System built with Core Java and MySQL.

## Features

- Add books to the library
- View all books with availability status
- Add users to the system
- Issue books to users
- Return books to the library
- Transaction tracking

## Project Structure

```
library-management-system/
├── database/
│   └── schema.sql          # Database creation script
├── src/
│   ├── DBConnection.java   # Database connectivity
│   ├── Book.java           # Book model class
│   ├── User.java           # User model class
│   ├── LibraryService.java # Business logic
│   └── Main.java           # Entry point
└── README.md
```

## Prerequisites

- Java Development Kit (JDK) 8 or higher
- MySQL Server 5.7 or higher
- MySQL Connector/J (JDBC Driver)

## Setup Instructions

### 1. Database Setup

Run the SQL script to create the database and tables:

```bash
mysql -u root -p < database/schema.sql
```

Or manually execute the SQL commands in MySQL Workbench/CLI.

### 2. Configure Database Connection

Update the database credentials in `DBConnection.java`:

```java
private static final String URL = "jdbc:mysql://localhost:3306/library_db";
private static final String USERNAME = "root";
private static final String PASSWORD = "your_password";
```

### 3. Add MySQL Connector

Download MySQL Connector/J from:
https://dev.mysql.com/downloads/connector/j/

Add the JAR file to your classpath.

### 4. Compile the Project

```bash
cd library-management-system/src
javac -cp .:mysql-connector-java-x.x.xx.jar *.java
```

### 5. Run the Application

```bash
java -cp .:mysql-connector-java-x.x.xx.jar Main
```

## Usage

### Main Menu Options

1. **Add Book** - Add a new book to the library
2. **View All Books** - Display all books with availability status
3. **Add User** - Register a new user
4. **Issue Book** - Issue an available book to a user
5. **Return Book** - Return a borrowed book
6. **Exit** - Close the application

## Sample Console Output

```
========================================
  LIBRARY MANAGEMENT SYSTEM
========================================

========================================
           MAIN MENU
========================================
1. Add Book
2. View All Books
3. Add User
4. Issue Book
5. Return Book
6. Exit
========================================
Enter your choice: 2

--- All Books ---
========================================
ID: 1 | Title: The Great Gatsby | Author: F. Scott Fitzgerald | Available: Yes
ID: 2 | Title: To Kill a Mockingbird | Author: Harper Lee | Available: Yes
ID: 3 | Title: 1984 | Author: George Orwell | Available: No
========================================

========================================
           MAIN MENU
========================================
1. Add Book
2. View All Books
3. Add User
4. Issue Book
5. Return Book
6. Exit
========================================
Enter your choice: 4

--- Issue Book ---
Enter book ID: 1
Enter user ID: 1
✓ Book issued successfully!

========================================
           MAIN MENU
========================================
1. Add Book
2. View All Books
3. Add User
4. Issue Book
5. Return Book
6. Exit
========================================
Enter your choice: 5

--- Return Book ---
Enter book ID: 1
✓ Book returned successfully!

========================================
           MAIN MENU
========================================
1. Add Book
2. View All Books
3. Add User
4. Issue Book
5. Return Book
6. Exit
========================================
Enter your choice: 6

Thank you for using Library Management System!
```

## Technical Details

### OOP Principles Applied

- **Encapsulation**: Private fields with public getters/setters
- **Abstraction**: Separation of concerns (Model, Service, Main)
- **Modular Design**: Each class has a single responsibility

### Database Design

- **books**: Stores book information
- **users**: Stores user information
- **transactions**: Tracks book issues and returns with foreign keys

### JDBC Best Practices

- PreparedStatement for SQL injection prevention
- Try-with-resources for automatic resource management
- Transaction management for data consistency
- Proper exception handling

## Error Handling

- SQL exceptions are caught and logged
- Input validation for user entries
- Transaction rollback on failures
- Availability checks before issuing books

## Future Enhancements

- Search books by title/author
- View user borrowing history
- Fine calculation for late returns
- Book reservation system
- Admin authentication

## License

This project is created for educational purposes.
