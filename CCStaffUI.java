/**
 * User interface class for Career Center Staff interactions in the internship placement system.
 * Displays login screen, menus, and handles all CC staff-related user interactions.
 * Provides Career Center Staff with a command-line interface to manage approvals and generate reports.
 * 
 * @author SCEC Group 2
 * @version 1.67👐
 */
//UI for cc staff
//same as other 2

import java.util.ArrayList;
import java.util.Scanner;

public class CCStaffUI {
    private Scanner sc;
    private CCStaffController ccStaffController;
    private StudentController studentController;
    private DataManager dataManager;

    /**
     * Constructs a CCStaffUI with a Scanner, CCStaffController, StudentController, and DataManager.
     * 
     * @param sc the Scanner for user input
     * @param ccStaffController the CCStaffController for business logic
     * @param studentController the StudentController for accessing student information
     * @param dataManager the DataManager for data access
     */
    public CCStaffUI(Scanner sc, CCStaffController ccStaffController, 
                     StudentController studentController, DataManager dataManager) {
        this.sc = sc;
        this.ccStaffController = ccStaffController;
        this.studentController = studentController;
        this.dataManager = dataManager;
    }

    /**
     * Displays the Career Center Staff login screen and handles authentication.
     */
    public void displayLoginScreen() {
        System.out.println("\nCareer Center Staff Portal");
        System.out.println("--------------------------");
        System.out.print("Enter Staff ID (NTU account): ");
        String userID = sc.nextLine();
        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        CCStaff staff = ccStaffController.authenticate(userID, password);
        if (staff == null) {
            System.out.println("Invalid credentials!");
            return;
        }

        System.out.println("Login successful! Welcome, " + staff.getName());
        displayCCStaffMenu(staff);
    }

    /**
     * Displays the main Career Center Staff menu and handles menu navigation.
     * 
     * @param staff the logged-in Career Center Staff member
     */
    private void displayCCStaffMenu(CCStaff staff) {
        boolean loggedIn = true;
        while (loggedIn) {
            System.out.println("\nCareer Center Staff Menu");
            System.out.println("------------------------");
            System.out.println("(1) Approve/Reject Company Representatives");
            System.out.println("(2) Approve/Reject Internship Opportunities");
            System.out.println("(3) Approve/Reject Withdrawal Requests");
            System.out.println("(4) Generate Reports");
            System.out.println("(5) View All Internships");
            System.out.println("(6) Change Password");
            System.out.println("(7) Logout");
            System.out.print("Enter option: ");

            try {
                if (!sc.hasNextLine()) {
                    System.out.println("\nNo more input available. Logging out...");
                    loggedIn = false;
                    continue;
                }
                int option = Integer.parseInt(sc.nextLine());

                switch (option) {
                    case 1:
                        approveRejectCompanyReps();
                        break;
                    case 2:
                        approveRejectInternships();
                        break;
                    case 3:
                        approveRejectWithdrawals();
                        break;
                    case 4:
                        generateReports();
                        break;
                    case 5:
                        viewAllInternships();
                        break;
                    case 6:
                        changePassword(staff);
                        break;
                    case 7:
                        loggedIn = false;
                        System.out.println("Logged out successfully.");
                        break;
                    default:
                        System.out.println("Invalid option.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            } catch (java.util.NoSuchElementException e) {
                System.out.println("\nNo more input available. Logging out...");
                loggedIn = false;
            }
        }
    }

    /**
     * Handles the approval/rejection of company representative registrations.
     */
    private void approveRejectCompanyReps() {
        System.out.println("\nApprove/Reject Company Representatives");
        System.out.println("--------------------------------------");
        
        ArrayList<CompanyRep> pending = ccStaffController.getPendingCompanyReps();
        
        if (pending.isEmpty()) {
            System.out.println("No pending company representatives.");
            return;
        }
        
        System.out.println("Pending Company Representatives:");
        for (CompanyRep rep : pending) {
            System.out.println(rep.getUserID() + " - " + rep.getName() + " (" + rep.getCompanyName() + ")");
        }
        
        System.out.print("\nEnter Company Rep ID to approve/reject: ");
        String repID = sc.nextLine();
        System.out.print("Approve (A) or Reject (R): ");
        String decision = sc.nextLine();
        
        String result;
        if (decision.equalsIgnoreCase("A")) {
            result = ccStaffController.approveCompanyRep(repID);
        } else if (decision.equalsIgnoreCase("R")) {
            result = ccStaffController.rejectCompanyRep(repID);
        } else {
            result = "Invalid option!";
        }
        
        System.out.println(result);
    }

    /**
     * Handles the approval/rejection of internship opportunities.
     */
    private void approveRejectInternships() {
        System.out.println("\nApprove/Reject Internship Opportunities");
        System.out.println("---------------------------------------");
        
        ArrayList<Internship> pending = ccStaffController.getPendingInternships();
        
        if (pending.isEmpty()) {
            System.out.println("No pending internships.");
            return;
        }
        
        System.out.println("Pending Internships:");
        for (Internship internship : pending) {
            System.out.println(internship.toString());
        }
        
        System.out.print("\nEnter Internship ID: ");
        String internshipID = sc.nextLine();
        System.out.print("Approve (A) or Reject (R): ");
        String decision = sc.nextLine();
        
        String result;
        if (decision.equalsIgnoreCase("A")) {
            result = ccStaffController.approveInternship(internshipID);
        } else if (decision.equalsIgnoreCase("R")) {
            result = ccStaffController.rejectInternship(internshipID);
        } else {
            result = "Invalid option!";
        }
        
        System.out.println(result);
    }

    /**
     * Handles the approval/rejection of student withdrawal requests.
     */
    private void approveRejectWithdrawals() {
        System.out.println("\nApprove/Reject Withdrawal Requests");
        System.out.println("----------------------------------");
        
        ArrayList<WithdrawalRequest> pending = ccStaffController.getPendingWithdrawals();
        
        if (pending.isEmpty()) {
            System.out.println("No pending withdrawal requests.");
            return;
        }
        
        System.out.println("Pending Withdrawal Requests:");
        for (WithdrawalRequest wr : pending) {
            Application app = findApplication(wr.getApplicationID());
            Student student = studentController.findStudent(wr.getStudentID());
            Internship internship = findInternship(app.getInternshipID());
            System.out.println(wr.toString() + " | " + student.getName() + " | " + internship.getTitle());
        }
        
        System.out.print("\nEnter Withdrawal Request ID: ");
        String reqID = sc.nextLine();
        System.out.print("Approve (A) or Reject (R): ");
        String decision = sc.nextLine();
        
        String result;
        if (decision.equalsIgnoreCase("A")) {
            result = ccStaffController.approveWithdrawal(reqID);
        } else if (decision.equalsIgnoreCase("R")) {
            result = ccStaffController.rejectWithdrawal(reqID);
        } else {
            result = "Invalid option!";
        }
        
        System.out.println(result);
    }

    /**
     * Handles the generation of internship reports with various filter options.
     */
    private void generateReports() {
        System.out.println("\nGenerate Reports");
        System.out.println("----------------");
        System.out.println("(1) Filter by Status");
        System.out.println("(2) Filter by Major");
        System.out.println("(3) Filter by Level");
        System.out.println("(4) Filter by Closing Date");
        System.out.println("(5) View All");
        System.out.print("Enter option: ");
        
        try {
            int option = Integer.parseInt(sc.nextLine());
            
            String filterType = "";
            String filterValue = "";
            
            switch (option) {
                case 1:
                    filterType = "Status";
                    System.out.print("Enter status (Pending/Approved/Rejected/Filled): ");
                    filterValue = sc.nextLine();
                    break;
                case 2:
                    filterType = "Major";
                    System.out.print("Enter major: ");
                    filterValue = sc.nextLine();
                    break;
                case 3:
                    filterType = "Level";
                    System.out.print("Enter level (Basic/Intermediate/Advanced): ");
                    filterValue = sc.nextLine();
                    break;
                case 4:
                    filterType = "ClosingDate";
                    System.out.print("Enter closing date (YYYY-MM-DD): ");
                    filterValue = sc.nextLine();
                    break;
                case 5:
                    filterType = "All";
                    break;
                default:
                    System.out.println("Invalid option!");
                    return;
            }
            
            ArrayList<Internship> filtered = ccStaffController.generateReport(filterType, filterValue);
            
            System.out.println("\nFiltered Internships:");
            System.out.println("--------------------");
            if (filtered.isEmpty()) {
                System.out.println("No internships found matching criteria.");
            } else {
                for (Internship i : filtered) {
                    System.out.println(i.toString());
                }
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a number.");
        }
    }

    /**
     * Displays all internships currently in the system.
     */
    private void viewAllInternships() {
        System.out.println("\nAll Internships");
        System.out.println("---------------");
        
        ArrayList<Internship> all = ccStaffController.getAllInternships();
        
        if (all.isEmpty()) {
            System.out.println("No internships in the system.");
        } else {
            for (Internship internship : all) {
                System.out.println(internship.toString());
            }
        }
    }

    /**
     * Handles the Career Center Staff member changing their password.
     * 
     * @param staff the Career Center Staff member changing password
     */
    private void changePassword(CCStaff staff) {
        System.out.println("\nChange Password");
        System.out.println("---------------");
        System.out.print("Enter current password: ");
        String currentPwd = sc.nextLine();
        if (!staff.getPassword().equals(currentPwd)) {
            System.out.println("Incorrect current password!");
            return;
        }
        System.out.print("Enter new password: ");
        String newPwd = sc.nextLine();
        System.out.print("Confirm new password: ");
        String confirmPwd = sc.nextLine();
        
        if (newPwd.equals(confirmPwd)) {
            ccStaffController.changePassword(staff, newPwd);
            System.out.println("Password changed successfully!");
        } else {
            System.out.println("Passwords do not match!");
        }
    }

    /**
     * Finds an application by its ID from the data manager.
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
     * Finds an internship by its ID from the data manager.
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
}
