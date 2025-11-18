/**
 * Controller class for Career Center Staff-related operations in the internship placement system.
 * Handles staff authentication, approval workflows, and report generation.
 * Manages the business logic for Career Center Staff approving company reps, internships, and withdrawal requests.
 * 
 * @author SCEC Group 2
 * @version 1.67👐
 */
//control class again for cc staff
//same as other 2 idk graceful handling bbabaabababb

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;

public class CCStaffController {
    private DataManager dataManager;

    /**
     * Constructs a CCStaffController with a DataManager.
     * 
     * @param dataManager the DataManager instance for accessing data
     */
    public CCStaffController(DataManager dataManager) {
        this.dataManager = dataManager;
    }

    /**
     * Authenticates a Career Center Staff member by checking staff ID and password.
     * 
     * @param userID the staff member's user ID
     * @param password the staff member's password
     * @return the authenticated CCStaff object, or null if authentication fails
     */
    public CCStaff authenticate(String userID, String password) {
        for (CCStaff staff : dataManager.getCCStaff()) {
            if (staff.getUserID().equals(userID) && staff.getPassword().equals(password)) {
                return staff;
            }
        }
        return null;
    }

    /**
     * Gets all company representatives pending approval.
     * 
     * @return ArrayList of unapproved CompanyRep objects
     */
    public ArrayList<CompanyRep> getPendingCompanyReps() {
        ArrayList<CompanyRep> pending = new ArrayList<>();
        for (CompanyRep rep : dataManager.getCompanyReps()) {
            if (!rep.isApproved()) {
                pending.add(rep);
            }
        }
        return pending;
    }

    /**
     * Approves a company representative registration.
     * 
     * @param repID the ID of the company representative to approve
     * @return a message indicating success or failure
     */
    public String approveCompanyRep(String repID) {
        CompanyRep rep = findCompanyRep(repID);
        if (rep == null) {
            return "Company Representative not found!";
        }
        
        rep.setApproved(true);
        return "Company Representative approved!";
    }

    /**
     * Rejects a company representative registration and removes the account.
     * 
     * @param repID the ID of the company representative to reject
     * @return a message indicating success or failure
     */
    public String rejectCompanyRep(String repID) {
        CompanyRep rep = findCompanyRep(repID);
        if (rep == null) {
            return "Company Representative not found!";
        }
        
        dataManager.getCompanyReps().remove(rep);
        return "Company Representative rejected and removed.";
    }

    /**
     * Gets all internships pending approval.
     * 
     * @return ArrayList of Internship objects in Pending status
     */
    public ArrayList<Internship> getPendingInternships() {
        ArrayList<Internship> pending = new ArrayList<>();
        for (Internship internship : dataManager.getInternships()) {
            if (internship.getStatus().equals("Pending")) {
                pending.add(internship);
            }
        }
        return pending;
    }

    /**
     * Approves an internship opportunity.
     * 
     * @param internshipID the ID of the internship to approve
     * @return a message indicating success or failure
     */
    public String approveInternship(String internshipID) {
        Internship internship = findInternship(internshipID);
        if (internship == null) {
            return "Internship not found!";
        }
        
        internship.setStatus("Approved");
        // Persist internship status change
        dataManager.saveAllData();
        return "Internship approved!";
    }

    /**
     * Rejects an internship opportunity.
     * 
     * @param internshipID the ID of the internship to reject
     * @return a message indicating success or failure
     */
    public String rejectInternship(String internshipID) {
        Internship internship = findInternship(internshipID);
        if (internship == null) {
            return "Internship not found!";
        }
        
        internship.setStatus("Rejected");
        return "Internship rejected!";
    }

    /**
     * Gets all withdrawal requests pending approval.
     * 
     * @return ArrayList of WithdrawalRequest objects in Pending status
     */
    public ArrayList<WithdrawalRequest> getPendingWithdrawals() {
        ArrayList<WithdrawalRequest> pending = new ArrayList<>();
        for (WithdrawalRequest wr : dataManager.getWithdrawalRequests()) {
            if (wr.getStatus().equals("Pending")) {
                pending.add(wr);
            }
        }
        return pending;
    }

    /**
     * Approves a withdrawal request and updates related internship slots.
     * 
     * @param reqID the ID of the withdrawal request to approve
     * @return a message indicating success or failure
     */
    public String approveWithdrawal(String reqID) {
        WithdrawalRequest wr = findWithdrawalRequest(reqID);
        if (wr == null) {
            return "Withdrawal request not found!";
        }
        
        wr.setStatus("Approved");
        Application app = findApplication(wr.getApplicationID());
        app.setStatus("Withdrawn");
        
        Internship internship = findInternship(app.getInternshipID());
        if (internship.getFilledSlots() > 0) {
            internship.setFilledSlots(internship.getFilledSlots() - 1);
            if (internship.getStatus().equals("Filled")) {
                internship.setStatus("Approved");
            }
        }
        
        return "Withdrawal request approved!";
    }

    /**
     * Rejects a withdrawal request.
     * 
     * @param reqID the ID of the withdrawal request to reject
     * @return a message indicating success or failure
     */
    public String rejectWithdrawal(String reqID) {
        WithdrawalRequest wr = findWithdrawalRequest(reqID);
        if (wr == null) {
            return "Withdrawal request not found!";
        }
        
        wr.setStatus("Rejected");
        return "Withdrawal request rejected!";
    }

    /**
     * Generates a report of internships filtered by specified criteria.
     * 
     * @param filterType the type of filter (Status, Major, Level, ClosingDate, All)
     * @param filterValue the value to filter by
     * @return ArrayList of filtered Internship objects sorted by title
     */
    public ArrayList<Internship> generateReport(String filterType, String filterValue) {
        ArrayList<Internship> filtered = new ArrayList<>();
        
        switch (filterType) {
            case "Status":
                for (Internship i : dataManager.getInternships()) {
                    if (i.getStatus().equalsIgnoreCase(filterValue)) {
                        filtered.add(i);
                    }
                }
                break;
            case "Major":
                for (Internship i : dataManager.getInternships()) {
                    if (i.getPreferredMajor().equalsIgnoreCase(filterValue)) {
                        filtered.add(i);
                    }
                }
                break;
            case "Level":
                for (Internship i : dataManager.getInternships()) {
                    if (i.getLevel().equalsIgnoreCase(filterValue)) {
                        filtered.add(i);
                    }
                }
                break;
            case "ClosingDate":
                LocalDate date = LocalDate.parse(filterValue);
                for (Internship i : dataManager.getInternships()) {
                    if (i.getClosingDate().equals(date)) {
                        filtered.add(i);
                    }
                }
                break;
            case "All":
                filtered.addAll(dataManager.getInternships());
                break;
        }
        
        filtered.sort(Comparator.comparing(Internship::getTitle));
        return filtered;
    }

    /**
     * Gets all internships in the system.
     * 
     * @return ArrayList of all Internship objects sorted by title
     */
    public ArrayList<Internship> getAllInternships() {
        ArrayList<Internship> all = new ArrayList<>(dataManager.getInternships());
        all.sort(Comparator.comparing(Internship::getTitle));
        return all;
    }

    /**
     * Changes a Career Center Staff member's password.
     * 
     * @param staff the staff member whose password to change
     * @param newPassword the new password
     */
    public void changePassword(CCStaff staff, String newPassword) {
        staff.setPassword(newPassword);
    }

    /**
     * Finds a company representative by their ID.
     * 
     * @param userID the ID of the company representative to find
     * @return the CompanyRep object, or null if not found
     */
    private CompanyRep findCompanyRep(String userID) {
        for (CompanyRep rep : dataManager.getCompanyReps()) {
            if (rep.getUserID().equals(userID)) return rep;
        }
        return null;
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
     * Finds a withdrawal request by its ID.
     * 
     * @param requestID the ID of the withdrawal request to find
     * @return the WithdrawalRequest object, or null if not found
     */
    private WithdrawalRequest findWithdrawalRequest(String requestID) {
        for (WithdrawalRequest w : dataManager.getWithdrawalRequests()) {
            if (w.getRequestID().equals(requestID)) return w;
        }
        return null;
    }
}
