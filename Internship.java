/**
 * Represents an internship opportunity in the system.
 * Contains all relevant information about an internship posting including
 * dates, requirements, company details, and status.
 * Managed by company representatives and approved by Career Center Staff.
 * 
 * @author SCEC Group 2
 * @version 1.67👐
 */
import java.time.LocalDate;

public class Internship {
    private String internshipID;
    private String title;
    private String description;
    private String level;
    private String preferredMajor;
    private LocalDate openingDate;
    private LocalDate closingDate;
    private String status;
    private String companyName;
    private String companyRepID;
    private int slots;
    private int filledSlots;
    private boolean isVisible;

    /**
     * Default constructor for Internship.
     * Initializes status to "Pending", isVisible to true, and filledSlots to 0.
     */
    public Internship() {
        this.status = "Pending";
        this.isVisible = true;
        this.filledSlots = 0;
    }

    /**
     * Constructs an Internship with specified details.
     * 
     * @param internshipID the unique identifier for the internship
     * @param title the internship title
     * @param description the internship description
     * @param level the difficulty level (Basic, Intermediate, Advanced)
     * @param preferredMajor the preferred major for applicants
     * @param openingDate the date when applications open
     * @param closingDate the date when applications close
     * @param companyName the company name offering the internship
     * @param companyRepID the ID of the company representative
     * @param slots the total number of available slots
     */
    public Internship(String internshipID, String title, String description, String level,
            String preferredMajor, LocalDate openingDate, LocalDate closingDate,
            String companyName, String companyRepID, int slots) {
        this.internshipID = internshipID;
        this.title = title;
        this.description = description;
        this.level = level;
        this.preferredMajor = preferredMajor;
        this.openingDate = openingDate;
        this.closingDate = closingDate;
        this.status = "Pending";
        this.companyName = companyName;
        this.companyRepID = companyRepID;
        this.slots = slots;
        this.filledSlots = 0;
        this.isVisible = true;
    }

    /**
     * Gets the internship ID.
     * 
     * @return the internship ID
     */
    public String getInternshipID() {
        return internshipID;
    }

    /**
     * Sets the internship ID.
     * 
     * @param internshipID the internship ID to set
     */
    public void setInternshipID(String internshipID) {
        this.internshipID = internshipID;
    }

    /**
     * Gets the internship title.
     * 
     * @return the title
     */
    public String getTitle() {
        return title;
    }

    /**
     * Sets the internship title.
     * 
     * @param title the title to set
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Gets the internship description.
     * 
     * @return the description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the internship description.
     * 
     * @param description the description to set
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Gets the difficulty level.
     * 
     * @return the level
     */
    public String getLevel() {
        return level;
    }

    /**
     * Sets the difficulty level.
     * 
     * @param level the level to set
     */
    public void setLevel(String level) {
        this.level = level;
    }

    /**
     * Gets the preferred major.
     * 
     * @return the preferred major
     */
    public String getPreferredMajor() {
        return preferredMajor;
    }

    /**
     * Sets the preferred major.
     * 
     * @param preferredMajor the preferred major to set
     */
    public void setPreferredMajor(String preferredMajor) {
        this.preferredMajor = preferredMajor;
    }

    /**
     * Gets the opening date for applications.
     * 
     * @return the opening date
     */
    public LocalDate getOpeningDate() {
        return openingDate;
    }

    /**
     * Sets the opening date for applications.
     * 
     * @param openingDate the opening date to set
     */
    public void setOpeningDate(LocalDate openingDate) {
        this.openingDate = openingDate;
    }

    /**
     * Gets the closing date for applications.
     * 
     * @return the closing date
     */
    public LocalDate getClosingDate() {
        return closingDate;
    }

    /**
     * Sets the closing date for applications.
     * 
     * @param closingDate the closing date to set
     */
    public void setClosingDate(LocalDate closingDate) {
        this.closingDate = closingDate;
    }

    /**
     * Gets the status of the internship.
     * 
     * @return the status (Pending, Approved, Rejected, Filled)
     */
    public String getStatus() {
        return status;
    }

    /**
     * Sets the status of the internship.
     * 
     * @param status the status to set
     */
    public void setStatus(String status) {
        this.status = status;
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
     * Gets the company representative ID.
     * 
     * @return the company rep ID
     */
    public String getCompanyRepID() {
        return companyRepID;
    }

    /**
     * Sets the company representative ID.
     * 
     * @param companyRepID the company rep ID to set
     */
    public void setCompanyRepID(String companyRepID) {
        this.companyRepID = companyRepID;
    }

    /**
     * Gets the total number of available slots.
     * 
     * @return the number of slots
     */
    public int getSlots() {
        return slots;
    }

    /**
     * Sets the total number of available slots.
     * 
     * @param slots the number of slots to set
     */
    public void setSlots(int slots) {
        this.slots = slots;
    }

    /**
     * Gets the number of filled slots.
     * 
     * @return the number of filled slots
     */
    public int getFilledSlots() {
        return filledSlots;
    }

    /**
     * Sets the number of filled slots.
     * 
     * @param filledSlots the number of filled slots to set
     */
    public void setFilledSlots(int filledSlots) {
        this.filledSlots = filledSlots;
    }

    /**
     * Checks if the internship is visible to students.
     * 
     * @return true if visible, false otherwise
     */
    public boolean isVisible() {
        return isVisible;
    }

    /**
     * Sets the visibility of the internship.
     * 
     * @param visible true to make visible, false otherwise
     */
    public void setVisible(boolean visible) {
        isVisible = visible;
    }

    /**
     * Returns a string representation of the internship.
     * 
     * @return a formatted string with internship details
     */
    @Override
    public String toString() {
        return "ID: " + internshipID +
                " | Title: " + title +
                " | Company: " + companyName +
                " | Level: " + level +
                " | Major: " + preferredMajor +
                " | Slots: " + filledSlots + "/" + slots +
                " | Status: " + status;
    }
}
