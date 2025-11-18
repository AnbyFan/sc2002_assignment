/**
 * Controller class for company representative-related operations in the internship placement system.
 * Handles company rep authentication, registration, internship creation, and application management.
 * Manages the business logic for company representatives managing internship opportunities.
 * 
 * @author SCEC Group 2
 * @version 1.67👐
 */
//control class for company representative
//same thing as student/cc staff controller

import java.time.LocalDate;
import java.util.ArrayList;

public class CompanyRepController {
    private DataManager dataManager;

    /**
     * Constructs a CompanyRepController with a DataManager.
     * 
     * @param dataManager the DataManager instance for accessing data
     */
    public CompanyRepController(DataManager dataManager) {
        this.dataManager = dataManager;
    }

    /**
     * Authenticates a company representative by checking email and password.
     * 
     * @param userID the company representative's user ID (email)
     * @param password the company representative's password
     * @return the authenticated CompanyRep object, or null if authentication fails
     */
    public CompanyRep authenticate(String userID, String password) {
        for (CompanyRep rep : dataManager.getCompanyReps()) {
            if (rep.getUserID().equals(userID) && rep.getPassword().equals(password)) {
                return rep;
            }
        }
        return null;
    }

    /**
     * Registers a new company representative in the system.
     * The representative starts in unapproved status pending Career Center Staff review.
     * 
     * @param email the representative's email (used as user ID)
     * @param name the representative's full name
     * @param password the representative's password
     * @param company the company name
     * @param dept the department within the company
     * @param position the representative's job position
     * @return a message indicating success or failure
     */
    public String registerCompanyRep(String email, String name, String password, 
                                     String company, String dept, String position) {
        for (CompanyRep rep : dataManager.getCompanyReps()) {
            if (rep.getUserID().equals(email)) {
                return "This email is already registered!";
            }
        }
        
        CompanyRep rep = new CompanyRep(email, name, password, company, dept, position);
        dataManager.getCompanyReps().add(rep);
        return "Registration successful! Pending approval from Career Center Staff.";
    }

    /**
     * Creates a new internship opportunity for a company representative.
     * Validates internship details and enforces business rules (max 5 per rep, etc.).
     * 
     * @param rep the company representative creating the internship
     * @param title the internship title
     * @param desc the internship description
     * @param level the difficulty level (Basic, Intermediate, Advanced)
     * @param major the preferred major for applicants
     * @param openingDate the date when applications open
     * @param closingDate the date when applications close
     * @param slots the total number of available slots
     * @return a message indicating success or failure
     */
    public String createInternship(CompanyRep rep, String title, String desc, String level, 
                                   String major, LocalDate openingDate, LocalDate closingDate, int slots) {
        long myInternshipsCount = dataManager.getInternships().stream()
            .filter(i -> i.getCompanyRepID().equals(rep.getUserID()))
            .count();
        
        if (myInternshipsCount >= 5) {
            return "You have reached the maximum of 5 internship opportunities!";
        }
        
        if (!level.equals("Basic") && !level.equals("Intermediate") && !level.equals("Advanced")) {
            return "Invalid level! Must be Basic, Intermediate, or Advanced.";
        }
        
        if (slots < 1 || slots > 10) {
            return "Slots must be between 1 and 10!";
        }
        
        String internshipID = "I" + String.format("%04d", dataManager.getNextInternshipID());
        Internship internship = new Internship(internshipID, title, desc, level, major, 
                                              openingDate, closingDate, rep.getCompanyName(), 
                                              rep.getUserID(), slots);
        dataManager.getInternships().add(internship);
         // Save data after creating internship so it's persisted to CSV
         dataManager.saveAllData();

         return "Internship opportunity created! Internship ID: " + internshipID + 
             "\nPending approval from Career Center Staff.";
    }

    /**
     * Gets all internships created by a specific company representative.
     * 
     * @param rep the company representative
     * @return ArrayList of Internship objects created by the rep
     */
    public ArrayList<Internship> getMyInternships(CompanyRep rep) {
        ArrayList<Internship> myInternships = new ArrayList<>();
        for (Internship internship : dataManager.getInternships()) {
            if (internship.getCompanyRepID().equals(rep.getUserID())) {
                myInternships.add(internship);
            }
        }
        return myInternships;
    }

    /**
     * Gets all applications for internships created by a specific company representative.
     * 
     * @param rep the company representative
     * @return ArrayList of Application objects for the rep's internships
     */
    public ArrayList<Application> getApplicationsForMyInternships(CompanyRep rep) {
        ArrayList<Application> apps = new ArrayList<>();
        for (Internship internship : dataManager.getInternships()) {
            if (internship.getCompanyRepID().equals(rep.getUserID())) {
                for (Application app : dataManager.getApplications()) {
                    if (app.getInternshipID().equals(internship.getInternshipID())) {
                        apps.add(app);
                    }
                }
            }
        }
        return apps;
    }

    /**
     * Approves or rejects an application for one of the representative's internships.
     * 
     * @param rep the company representative making the decision
     * @param appID the application ID to approve/reject
     * @param approve true to approve, false to reject
     * @return a message indicating success or failure
     */
    public String approveRejectApplication(CompanyRep rep, String appID, boolean approve) {
        Application app = findApplication(appID);
        if (app == null) {
            return "Application not found!";
        }
        
        Internship internship = findInternship(app.getInternshipID());
        if (!internship.getCompanyRepID().equals(rep.getUserID())) {
            return "This application is not for your internship!";
        }
        
        if (!app.getStatus().equals("Pending")) {
            return "This application has already been processed!";
        }
        
        if (approve) {
            if (internship.getFilledSlots() >= internship.getSlots()) {
                return "This internship is already filled!";
            }
            app.setStatus("Successful");
            dataManager.saveAllData();
            return "Application approved!";
        } else {
            app.setStatus("Unsuccessful");
            dataManager.saveAllData();
            return "Application rejected!";
        }
    }

    /**
     * Toggles the visibility of an internship opportunity.
     * 
     * @param rep the company representative
     * @param internshipID the internship ID to toggle
     * @return a message indicating the new visibility status
     */
    public String toggleInternshipVisibility(CompanyRep rep, String internshipID) {
        Internship internship = findInternship(internshipID);
        if (internship == null || !internship.getCompanyRepID().equals(rep.getUserID())) {
            return "Invalid Internship ID!";
        }
        
        internship.setVisible(!internship.isVisible());
        return "Visibility toggled! Now " + (internship.isVisible() ? "visible" : "hidden");
    }

    /**
     * Edits an internship opportunity's title and description.
     * Can only edit internships that are still in Pending status.
     * 
     * @param rep the company representative
     * @param internshipID the internship ID to edit
     * @param title the new title (or empty to keep current)
     * @param desc the new description (or empty to keep current)
     * @return a message indicating success or failure
     */
    public String editInternship(CompanyRep rep, String internshipID, String title, String desc) {
        Internship internship = findInternship(internshipID);
        if (internship == null || !internship.getCompanyRepID().equals(rep.getUserID())) {
            return "Invalid Internship ID!";
        }
        
        if (!internship.getStatus().equals("Pending")) {
            return "Cannot edit internship after it has been approved/rejected!";
        }
        
        if (!title.isEmpty()) internship.setTitle(title);
        if (!desc.isEmpty()) internship.setDescription(desc);
        
        return "Internship updated successfully!";
    }

    /**
     * Deletes an internship opportunity and removes all related applications.
     * 
     * @param rep the company representative
     * @param internshipID the internship ID to delete
     * @return a message indicating success or failure
     */
    public String deleteInternship(CompanyRep rep, String internshipID) {
        Internship internship = findInternship(internshipID);
        if (internship == null || !internship.getCompanyRepID().equals(rep.getUserID())) {
            return "Invalid Internship ID!";
        }
        
        dataManager.getInternships().remove(internship);
        dataManager.getApplications().removeIf(app -> app.getInternshipID().equals(internshipID));
        
        return "Internship deleted successfully!";
    }

    /**
     * Changes a company representative's password.
     * 
     * @param rep the company representative whose password to change
     * @param newPassword the new password
     */
    public void changePassword(CompanyRep rep, String newPassword) {
        rep.setPassword(newPassword);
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
}
