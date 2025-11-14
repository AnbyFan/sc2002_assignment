/**
 * Generic user class that serves as the base class for all user types in the system.
 * Contains common user information such as user ID, name, and password.
 * Extended by Student, CompanyRep, and CCStaff classes.
 * 
 * @author SCEC Group 2
 * @version 1.67👐
 */
public class User {
    protected String userID;
    protected String name;
    protected String password;

    /**
     * Default constructor for User.
     */
    public User() {
    }

    /**
     * Constructs a User with specified user ID, name, and password.
     * 
     * @param userID the unique identifier for the user
     * @param name the user's full name
     * @param password the user's password
     */
    public User(String userID, String name, String password) {
        this.userID = userID;
        this.name = name;
        this.password = password;
    }

    /**
     * Gets the user ID.
     * 
     * @return the user ID
     */
    public String getUserID() {
        return userID; 
    }
    
    /**
     * Sets the user ID.
     * 
     * @param userID the user ID to set
     */
    public void setUserID(String userID) {
        this.userID = userID;
    }

    /**
     * Gets the user's name.
     * 
     * @return the user's name
     */
    public String getName() {
        return name;
    }
    
    /**
     * Sets the user's name.
     * 
     * @param name the name to set
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the user's password.
     * 
     * @return the user's password
     */
    public String getPassword() {
        return password;
    }
    
    /**
     * Sets the user's password.
     * 
     * @param password the password to set
     */
    public void setPassword(String password) {
        this.password = password;
    }
}
