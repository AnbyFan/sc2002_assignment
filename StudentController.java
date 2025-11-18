/**
 * Controller class for student-related operations in the internship placement system.
 * Handles student authentication, internship browsing, applications, and placement management.
 * Manages the business logic for students applying for and accepting internship placements.
 * 
 * @author SCEC Group 2
 * @version 1.67👐
 */
//when logged in as student
//control class to help graceful handlfign

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;

public class StudentController {
    private DataManager dataManager;

    /**
     * Constructs a StudentController with a DataManager.
     * 
     * @param dataManager the DataManager instance for accessing data
     */
    public StudentController(DataManager dataManager) {
        this.dataManager = dataManager;
    }

    /**
     * Authenticates a student by checking username and password.
     * 
     * @param userID the student's user ID
     * @param password the student's password
     * @return the authenticated Student object, or null if authentication fails
     */
    public Student authenticate(String userID, String password) {
        for (Student s : dataManager.getStudents()) {
            if (s.getUserID().equals(userID) && s.getPassword().equals(password)) {
                return s;
            }
        }
        return null;
    }

    /**
     * Gets a list of available internships that the student can apply for.
     * Filters by visibility, approval status, closing date, and year/level requirements.
     * 
     * @param student the student to get available internships for
     * @return ArrayList of available Internship objects sorted by title
     */
    public ArrayList<Internship> getAvailableInternships(Student student) {
        ArrayList<Internship> available = new ArrayList<>();
        LocalDate today = LocalDate.now();
        
        for (Internship internship : dataManager.getInternships()) {
            if (internship.isVisible() && 
                internship.getStatus().equals("Approved") && 
                internship.getClosingDate().isAfter(today) &&
                !internship.getStatus().equals("Filled")) {
                
                if (student.getYearOfStudy() <= 2 && !internship.getLevel().equals("Basic")) {
                    continue;
                }

                // Restrict available internships by major: only show if preferred major matches student's major
                String preferred = internship.getPreferredMajor();
                if (preferred != null && !preferred.isEmpty()) {
                    if (!preferred.equalsIgnoreCase(student.getMajor())) {
                        continue;
                    }
                }
                
                available.add(internship);
            }
        }
        
        available.sort(Comparator.comparing(Internship::getTitle));
        return available;
    }

    /**
     * Allows a student to apply for an internship.
     * Performs validation on active applications, internship status, and student eligibility.
     * 
     * @param student the student applying
     * @param internshipID the ID of the internship to apply for
     * @return a message indicating success or failure with reason
     */
    public String applyForInternship(Student student, String internshipID) {
        long pendingCount = dataManager.getApplications().stream()
            .filter(a -> a.getStudentID().equals(student.getUserID()))
            .filter(a -> a.getStatus().equals("Pending") || a.getStatus().equals("Successful"))
            .count();
        
        if (pendingCount >= 3) {
            return "You already have 3 active applications. Cannot apply for more.";
        }
        
        Internship internship = findInternship(internshipID);
        if (internship == null) {
            return "Internship not found!";
        }
        
        if (!internship.getStatus().equals("Approved")) {
            return "This internship is not approved yet!";
        }
        
        if (internship.getClosingDate().isBefore(LocalDate.now())) {
            return "This internship application period has closed!";
        }
        
        if (student.getYearOfStudy() <= 2 && !internship.getLevel().equals("Basic")) {
            return "Year 1-2 students can only apply for Basic level internships!";
        }

        // Restrict by major: if internship has a preferred major, enforce it
        String preferred = internship.getPreferredMajor();
        if (preferred != null && !preferred.isEmpty()) {
            if (!preferred.equalsIgnoreCase(student.getMajor())) {
                return "This internship is restricted to students in " + preferred + " major!";
            }
        }
        
        for (Application app : dataManager.getApplications()) {
            if (app.getStudentID().equals(student.getUserID()) && 
                app.getInternshipID().equals(internshipID) &&
                !app.getStatus().equals("Withdrawn")) {
                return "You have already applied for this internship!";
            }
        }
        
        String appID = "A" + String.format("%04d", dataManager.getNextApplicationID());
        Application app = new Application(appID, student.getUserID(), internshipID);
        dataManager.getApplications().add(app);
        dataManager.saveAllData();
        
        return "Application submitted successfully! Application ID: " + appID;
    }

    /**
     * Gets all applications for a specific student.
     * 
     * @param student the student to get applications for
     * @return ArrayList of Application objects for the student
     */
    public ArrayList<Application> getMyApplications(Student student) {
        ArrayList<Application> myApps = new ArrayList<>();
        for (Application app : dataManager.getApplications()) {
            if (app.getStudentID().equals(student.getUserID())) {
                myApps.add(app);
            }
        }
        return myApps;
    }

    /**
     * Allows a student to accept a successful internship placement.
     * Updates the application status, increments filled slots, and withdraws other applications.
     * 
     * @param student the student accepting the placement
     * @param appID the application ID to accept
     * @return a message indicating success or failure
     */
    public String acceptPlacement(Student student, String appID) {
        Application selectedApp = null;
        for (Application app : dataManager.getApplications()) {
            if (app.getApplicationID().equals(appID) && 
                app.getStudentID().equals(student.getUserID()) &&
                app.getStatus().equals("Successful")) {
                selectedApp = app;
                break;
            }
        }
        
        if (selectedApp == null) {
            return "Invalid Application ID or application not successful!";
        }
        
        selectedApp.setStatus("Confirmed");
        
        Internship internship = findInternship(selectedApp.getInternshipID());
        internship.setFilledSlots(internship.getFilledSlots() + 1);
        if (internship.getFilledSlots() >= internship.getSlots()) {
            internship.setStatus("Filled");
        }
        
        for (Application app : dataManager.getApplications()) {
            if (app.getStudentID().equals(student.getUserID()) && 
                !app.getApplicationID().equals(appID) &&
                !app.getStatus().equals("Withdrawn") &&
                !app.getStatus().equals("Confirmed")) {
                app.setStatus("Withdrawn");
            }
        }
        
        dataManager.saveAllData();
        return "Placement accepted! All other applications have been withdrawn.";
    }

    /**
     * Allows a student to request withdrawal from an internship.
     * For pending applications, withdraws immediately. For confirmed applications, creates a withdrawal request.
     * 
     * @param student the student requesting withdrawal
     * @param appID the application ID to withdraw from
     * @return a message indicating success or failure
     */
    public String requestWithdrawal(Student student, String appID) {
        Application app = findApplication(appID);
        if (app == null || !app.getStudentID().equals(student.getUserID())) {
            return "Invalid Application ID!";
        }
        
        if (app.getStatus().equals("Withdrawn")) {
            return "This application is already withdrawn!";
        }
        
        if (app.getStatus().equals("Confirmed")) {
            for (WithdrawalRequest wr : dataManager.getWithdrawalRequests()) {
                if (wr.getApplicationID().equals(appID) && wr.getStatus().equals("Pending")) {
                    return "You already have a pending withdrawal request for this application!";
                }
            }
            
            String reqID = "W" + String.format("%04d", dataManager.getNextWithdrawalID());
            WithdrawalRequest wr = new WithdrawalRequest(reqID, appID, student.getUserID());
            dataManager.getWithdrawalRequests().add(wr);
            dataManager.saveAllData();
            return "Withdrawal request submitted for approval. Request ID: " + reqID;
        } else {
            app.setStatus("Withdrawn");
            dataManager.saveAllData();
            return "Application withdrawn successfully!";
        }
    }

    /**
     * Changes a student's password.
     * 
     * @param student the student whose password to change
     * @param newPassword the new password
     */
    public void changePassword(Student student, String newPassword) {
        student.setPassword(newPassword);
    }

    /**
     * Finds an internship by its ID.
     * 
     * @param internshipID the ID of the internship to find
     * @return the Internship object, or null if not found
     */
    private Internship findInternship(String internshipID) {
        for (Internship i : dataManager.getInternships()) {
            if (i.getInternshipID().equals(internshipID)) return i;
        }
        return null;
    }

    /**
     * Finds an application by its ID.
     * 
     * @param applicationID the ID of the application to find
     * @return the Application object, or null if not found
     */
    private Application findApplication(String applicationID) {
        for (Application a : dataManager.getApplications()) {
            if (a.getApplicationID().equals(applicationID)) return a;
        }
        return null;
    }

    /**
     * Finds a student by their ID.
     * 
     * @param studentID the ID of the student to find
     * @return the Student object, or null if not found
     */
    public Student findStudent(String studentID) {
        for (Student s : dataManager.getStudents()) {
            if (s.getUserID().equals(studentID)) return s;
        }
        return null;
    }
}
