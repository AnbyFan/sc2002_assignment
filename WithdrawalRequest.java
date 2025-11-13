//withdraw internship req for students

import java.time.LocalDate;

public class WithdrawalRequest {
    private String requestID;
    private String applicationID;
    private String studentID;
    private String status;
    private LocalDate requestDate;

    public WithdrawalRequest() {
        this.status = "Pending";
        this.requestDate = LocalDate.now();
    }

    public WithdrawalRequest(String requestID, String applicationID, String studentID) {
        this.requestID = requestID;
        this.applicationID = applicationID;
        this.studentID = studentID;
        this.status = "Pending";
        this.requestDate = LocalDate.now();
    }

    public WithdrawalRequest(String requestID, String applicationID, String studentID, String status,
            LocalDate requestDate) {
        this.requestID = requestID;
        this.applicationID = applicationID;
        this.studentID = studentID;
        this.status = status;
        this.requestDate = requestDate;
    }

    public String getRequestID() {
        return requestID;
    }

    public void setRequestID(String requestID) {
        this.requestID = requestID;
    }

    public String getApplicationID() {
        return applicationID;
    }

    public void setApplicationID(String applicationID) {
        this.applicationID = applicationID;
    }

    public String getStudentID() {
        return studentID;
    }

    public void setStudentID(String studentID) {
        this.studentID = studentID;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDate getRequestDate() {
        return requestDate;
    }

    public void setRequestDate(LocalDate requestDate) {
        this.requestDate = requestDate;
    }

    @Override
    public String toString() {
        return "Request ID: " + requestID +
                " | Application: " + applicationID +
                " | Student: " + studentID +
                " | Status: " + status +
                " | Date: " + requestDate;
    }
}
