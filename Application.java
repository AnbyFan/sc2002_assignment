//for applying only for student users

import java.time.LocalDate;

public class Application {
    private String applicationID;
    private String studentID;
    private String internshipID;
    private String status;
    private LocalDate applicationDate;

    public Application() {
        this.status = "Pending";
        this.applicationDate = LocalDate.now();
    }

    public Application(String applicationID, String studentID, String internshipID) {
        this.applicationID = applicationID;
        this.studentID = studentID;
        this.internshipID = internshipID;
        this.status = "Pending";
        this.applicationDate = LocalDate.now();
    }

    public Application(String applicationID, String studentID, String internshipID, String status,
            LocalDate applicationDate) {
        this.applicationID = applicationID;
        this.studentID = studentID;
        this.internshipID = internshipID;
        this.status = status;
        this.applicationDate = applicationDate;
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

    public String getInternshipID() {
        return internshipID;
    }

    public void setInternshipID(String internshipID) {
        this.internshipID = internshipID;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDate getApplicationDate() {
        return applicationDate;
    }

    public void setApplicationDate(LocalDate applicationDate) {
        this.applicationDate = applicationDate;
    }

    @Override
    public String toString() {
        return "App ID: " + applicationID +
                " | Student: " + studentID +
                " | Internship: " + internshipID +
                " | Status: " + status +
                " | Date: " + applicationDate;
    }
}
