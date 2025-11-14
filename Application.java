/**
 * Represents a student's application for an internship position.
 * Tracks the application status and allows students to apply for internships
 * and manage their applications throughout the process.
 * 
 * @author SCEC Group 2
 * @version 1.67👐
 */
import java.time.LocalDate;

public class Application {
    private String applicationID;
    private String studentID;
    private String internshipID;
    private String status;
    private LocalDate applicationDate;

    /**
     * Default constructor for Application.
     * Initializes status to "Pending" and applicationDate to today.
     */
    public Application() {
        this.status = "Pending";
        this.applicationDate = LocalDate.now();
    }

    /**
     * Constructs an Application with specified ID, student ID, and internship ID.
     * 
     * @param applicationID the unique identifier for the application
     * @param studentID the ID of the student applying
     * @param internshipID the ID of the internship being applied for
     */
    public Application(String applicationID, String studentID, String internshipID) {
        this.applicationID = applicationID;
        this.studentID = studentID;
        this.internshipID = internshipID;
        this.status = "Pending";
        this.applicationDate = LocalDate.now();
    }

    /**
     * Constructs an Application with all specified fields.
     * 
     * @param applicationID the unique identifier for the application
     * @param studentID the ID of the student applying
     * @param internshipID the ID of the internship being applied for
     * @param status the application status (Pending, Successful, Withdrawn, Confirmed)
     * @param applicationDate the date the application was submitted
     */
    public Application(String applicationID, String studentID, String internshipID, String status,
            LocalDate applicationDate) {
        this.applicationID = applicationID;
        this.studentID = studentID;
        this.internshipID = internshipID;
        this.status = status;
        this.applicationDate = applicationDate;
    }

    /**
     * Gets the application ID.
     * 
     * @return the application ID
     */
    public String getApplicationID() {
        return applicationID;
    }

    /**
     * Sets the application ID.
     * 
     * @param applicationID the application ID to set
     */
    public void setApplicationID(String applicationID) {
        this.applicationID = applicationID;
    }

    /**
     * Gets the student ID.
     * 
     * @return the student ID
     */
    public String getStudentID() {
        return studentID;
    }

    /**
     * Sets the student ID.
     * 
     * @param studentID the student ID to set
     */
    public void setStudentID(String studentID) {
        this.studentID = studentID;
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
     * Gets the application status.
     * 
     * @return the status
     */
    public String getStatus() {
        return status;
    }

    /**
     * Sets the application status.
     * 
     * @param status the status to set
     */
    public void setStatus(String status) {
        this.status = status;
    }

    /**
     * Gets the application submission date.
     * 
     * @return the application date
     */
    public LocalDate getApplicationDate() {
        return applicationDate;
    }

    /**
     * Sets the application submission date.
     * 
     * @param applicationDate the date to set
     */
    public void setApplicationDate(LocalDate applicationDate) {
        this.applicationDate = applicationDate;
    }

    /**
     * Returns a string representation of the application.
     * 
     * @return a formatted string with application details
     */
    @Override
    public String toString() {
        return "App ID: " + applicationID +
                " | Student: " + studentID +
                " | Internship: " + internshipID +
                " | Status: " + status +
                " | Date: " + applicationDate;
    }
}
