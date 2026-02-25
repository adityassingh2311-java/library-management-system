/**
 * User Model Class
 * Represents a library user with encapsulation
 */
public class User {
    private int userId;
    private String name;
    
    // Constructors
    public User() {}
    
    public User(String name) {
        this.name = name;
    }
    
    public User(int userId, String name) {
        this.userId = userId;
        this.name = name;
    }
    
    // Getters and Setters
    public int getUserId() {
        return userId;
    }
    
    public void setUserId(int userId) {
        this.userId = userId;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    @Override
    public String toString() {
        return String.format("User ID: %d | Name: %s", userId, name);
    }
}
