/**
 * Represents a company representative user in the internship placement system.
 * Extends the User class and includes company-specific information.
 * Company representatives can create and manage internship opportunities and review applications.
 * 
 * @author SCEC Group 2
 * @version 1.67👐
 */
public class CompanyRep extends User {
    private String companyName;
    private String department;
    private String position;
    private boolean isApproved;

    /**
     * Default constructor for CompanyRep.
     * Initializes isApproved to false by default.
     */
    public CompanyRep() {
        super();
        this.isApproved = false;
    }

    /**
     * Constructs a CompanyRep with specified details.
     * 
     * @param userID the representative's unique identifier (email)
     * @param name the representative's name
     * @param password the representative's password
     * @param companyName the company name
     * @param department the department within the company
     * @param position the representative's job position
     */
    public CompanyRep(String userID, String name, String password, 
                      String companyName, String department, String position) {
        super(userID, name, password);
        this.companyName = companyName;
        this.department = department;
        this.position = position;
        this.isApproved = false;
    }

    /**
     * Gets the company name.
     * 
     * @return the company name
     */
    public String getCompanyName() {
        return companyName;
    }

    /**
     * Sets the company name.
     * 
     * @param companyName the company name to set
     */
    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    /**
     * Gets the department.
     * 
     * @return the department
     */
    public String getDepartment() {
        return department;
    }

    /**
     * Sets the department.
     * 
     * @param department the department to set
     */
    public void setDepartment(String department) {
        this.department = department;
    }

    /**
     * Gets the position.
     * 
     * @return the position
     */
    public String getPosition() {
        return position;
    }

    /**
     * Sets the position.
     * 
     * @param position the position to set
     */
    public void setPosition(String position) {
        this.position = position;
    }

    /**
     * Checks if the company representative is approved.
     * 
     * @return true if approved, false otherwise
     */
    public boolean isApproved() {
        return isApproved;
    }

    /**
     * Sets the approval status of the company representative.
     * 
     * @param approved true to approve, false otherwise
     */
    public void setApproved(boolean approved) {
        isApproved = approved;
    }
}
