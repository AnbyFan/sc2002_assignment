/**
 * Represents a Career Center Staff member in the internship placement system.
 * Extends the User class and includes staff-specific information such as department.
 * Career Center Staff members approve internships and manage system workflows.
 * 
 * @author SCEC Group 2
 * @version 1.67👐
 */
public class CCStaff extends User {
    private String staffDepartment;

    /**
     * Default constructor for CCStaff.
     */
    public CCStaff() {
        super();
    }

    /**
     * Constructs a CCStaff with specified details.
     * 
     * @param userID the staff member's unique identifier
     * @param name the staff member's name
     * @param password the staff member's password
     * @param staffDepartment the staff member's department
     */
    public CCStaff(String userID, String name, String password, String staffDepartment) {
        super(userID, name, password);
        this.staffDepartment = staffDepartment;
    }

    /**
     * Gets the staff department.
     * 
     * @return the staff department
     */
    public String getStaffDepartment() {
        return staffDepartment;
    }

    /**
     * Sets the staff department.
     * 
     * @param staffDepartment the staff department to set
     */
    public void setStaffDepartment(String staffDepartment) {
        this.staffDepartment = staffDepartment;
    }
}
