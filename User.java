//generic user class for all user types
//student, company_rep, cc_staff

public class User {
    protected String userID;
    protected String name;
    protected String password;

    public User() {
    }

    public User(String userID, String name, String password) {
        this.userID = userID;
        this.name = name;
        this.password = password;
    }

    public String getUserID() {
        return userID; 
    }
    
    public void setUserID(String userID) {
        this.userID = userID;
    }

    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }

    public String getPassword() {
        return password;
    }
    
    public void setPassword(String password) {
        this.password = password;
    }
}
