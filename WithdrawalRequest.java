/**
 * Represents a student's request to withdraw from a confirmed internship placement.
 * Allows students to formally request withdrawal from internships they have accepted,
 * which must then be approved by Career Center Staff.
 * 
 * @author SCEC Group 2
 * @version 1.67👐
 */
import java.time.LocalDate;

public class WithdrawalRequest {
    private String requestID;
    private String applicationID;
    private String studentID;
    private String status;
    private LocalDate requestDate;

    /**
     * Default constructor for WithdrawalRequest.
     * Initializes status to "Pending" and requestDate to today.
     */
    public WithdrawalRequest() {
        this.status = "Pending";
        this.requestDate = LocalDate.now();
    }

    /**
     * Constructs a WithdrawalRequest with specified ID, application ID, and student ID.
     * 
     * @param requestID the unique identifier for the withdrawal request
     * @param applicationID the ID of the application being withdrawn from
     * @param studentID the ID of the student making the request
     */
    public WithdrawalRequest(String requestID, String applicationID, String studentID) {
        this.requestID = requestID;
        this.applicationID = applicationID;
        this.studentID = studentID;
        this.status = "Pending";
        this.requestDate = LocalDate.now();
    }

    /**
     * Constructs a WithdrawalRequest with all specified fields.
     * 
     * @param requestID the unique identifier for the withdrawal request
     * @param applicationID the ID of the application being withdrawn from
     * @param studentID the ID of the student making the request
     * @param status the request status (Pending, Approved, Rejected)
     * @param requestDate the date the withdrawal request was submitted
     */
    public WithdrawalRequest(String requestID, String applicationID, String studentID, String status,
            LocalDate requestDate) {
        this.requestID = requestID;
        this.applicationID = applicationID;
        this.studentID = studentID;
        this.status = status;
        this.requestDate = requestDate;
    }

    /**
     * Gets the request ID.
     * 
     * @return the request ID
     */
    public String getRequestID() {
        return requestID;
    }

    /**
     * Sets the request ID.
     * 
     * @param requestID the request ID to set
     */
    public void setRequestID(String requestID) {
        this.requestID = requestID;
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
     * Gets the request status.
     * 
     * @return the status
     */
    public String getStatus() {
        return status;
    }

    /**
     * Sets the request status.
     * 
     * @param status the status to set
     */
    public void setStatus(String status) {
        this.status = status;
    }

    /**
     * Gets the request submission date.
     * 
     * @return the request date
     */
    public LocalDate getRequestDate() {
        return requestDate;
    }

    /**
     * Sets the request submission date.
     * 
     * @param requestDate the date to set
     */
    public void setRequestDate(LocalDate requestDate) {
        this.requestDate = requestDate;
    }

    /**
     * Returns a string representation of the withdrawal request.
     * 
     * @return a formatted string with request details
     */
    @Override
    public String toString() {
        return "Request ID: " + requestID +
                " | Application: " + applicationID +
                " | Student: " + studentID +
                " | Status: " + status +
                " | Date: " + requestDate;
    }
}
