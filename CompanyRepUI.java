/**
 * User interface class for company representative interactions in the internship placement system.
 * Displays login/registration screen, menus, and handles all company rep-related user interactions.
 * Provides company representatives with a command-line interface to manage internships and applications.
 * 
 * @author SCEC Group 2
 * @version 1.67👐
 */
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class CompanyRepUI {
    private Scanner sc;
    private CompanyRepController companyRepController;
    private StudentController studentController;

    /**
     * Constructs a CompanyRepUI with a Scanner, CompanyRepController, and StudentController.
     * 
     * @param sc the Scanner for user input
     * @param companyRepController the CompanyRepController for business logic
     * @param studentController the StudentController for accessing student information
     */
    public CompanyRepUI(Scanner sc, CompanyRepController companyRepController, 
                        StudentController studentController) {
        this.sc = sc;
        this.companyRepController = companyRepController;
        this.studentController = studentController;
    }

    /**
     * Displays the company representative login/registration screen.
     */
    public void displayLoginScreen() {
        System.out.println("\nCompany Representative Portal");
        System.out.println("-----------------------------");
        System.out.println("(1) Login");
        System.out.println("(2) Register");
        System.out.print("Enter option: ");
        
        try {
            int choice = Integer.parseInt(sc.nextLine());

            if (choice == 2) {
                registerCompanyRep();
                return;
            }

            System.out.print("Enter Email (Company Rep ID): ");
            String userID = sc.nextLine();
            System.out.print("Enter Password: ");
            String password = sc.nextLine();

            CompanyRep rep = companyRepController.authenticate(userID, password);
            if (rep == null) {
                System.out.println("Invalid credentials!");
                return;
            }

            if (!rep.isApproved()) {
                System.out.println("Your account is pending approval from Career Center Staff.");
                return;
            }

            System.out.println("Login successful! Welcome, " + rep.getName());
            displayCompanyRepMenu(rep);
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a number.");
        }
    }

    /**
     * Handles the company representative registration process.
     */
    private void registerCompanyRep() {
        System.out.println("\nRegister Company Representative");
        System.out.println("-------------------------------");
        System.out.print("Enter Email (will be your ID): ");
        String email = sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Password: ");
        String password = sc.nextLine();
        System.out.print("Enter Company Name: ");
        String company = sc.nextLine();
        System.out.print("Enter Department: ");
        String dept = sc.nextLine();
        System.out.print("Enter Position: ");
        String position = sc.nextLine();

        String result = companyRepController.registerCompanyRep(email, name, password, company, dept, position);
        System.out.println(result);
    }

    /**
     * Displays the main company representative menu and handles menu navigation.
     * 
     * @param rep the logged-in company representative
     */
    private void displayCompanyRepMenu(CompanyRep rep) {
        boolean loggedIn = true;
        while (loggedIn) {
            System.out.println("\nCompany Representative Menu");
            System.out.println("---------------------------");
            System.out.println("(1) Create Internship Opportunity");
            System.out.println("(2) View My Internship Opportunities");
            System.out.println("(3) View Applications for My Internships");
            System.out.println("(4) Approve/Reject Applications");
            System.out.println("(5) Toggle Internship Visibility");
            System.out.println("(6) Edit Internship Opportunity");
            System.out.println("(7) Delete Internship Opportunity");
            System.out.println("(8) Change Password");
            System.out.println("(9) Logout");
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
                        createInternship(rep);
                        break;
                    case 2:
                        viewMyInternships(rep);
                        break;
                    case 3:
                        viewApplicationsForInternships(rep);
                        break;
                    case 4:
                        approveRejectApplications(rep);
                        break;
                    case 5:
                        toggleInternshipVisibility(rep);
                        break;
                    case 6:
                        editInternship(rep);
                        break;
                    case 7:
                        deleteInternship(rep);
                        break;
                    case 8:
                        changePassword(rep);
                        break;
                    case 9:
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
     * Handles the creation of a new internship opportunity.
     * 
     * @param rep the company representative creating the internship
     */
    private void createInternship(CompanyRep rep) {
        System.out.println("\nCreate Internship Opportunity");
        System.out.println("-----------------------------");
        System.out.print("Enter Internship Title: ");
        String title = sc.nextLine();
        System.out.print("Enter Description: ");
        String desc = sc.nextLine();
        System.out.print("Enter Level (Basic/Intermediate/Advanced): ");
        String level = sc.nextLine();
        System.out.print("Enter Preferred Major: ");
        String major = sc.nextLine();
        System.out.print("Enter Opening Date (YYYY-MM-DD): ");
        LocalDate openingDate = LocalDate.parse(sc.nextLine());
        System.out.print("Enter Closing Date (YYYY-MM-DD): ");
        LocalDate closingDate = LocalDate.parse(sc.nextLine());
        System.out.print("Enter Number of Slots (max 10): ");
        int slots = sc.nextInt();
        sc.nextLine();
        
        String result = companyRepController.createInternship(rep, title, desc, level, major, 
                                                              openingDate, closingDate, slots);
        System.out.println(result);
    }

    /**
     * Displays all internship opportunities created by the company representative.
     * 
     * @param rep the company representative viewing their internships
     */
    private void viewMyInternships(CompanyRep rep) {
        System.out.println("\nMy Internship Opportunities");
        System.out.println("---------------------------");
        
        ArrayList<Internship> myInternships = companyRepController.getMyInternships(rep);
        
        if (myInternships.isEmpty()) {
            System.out.println("You have no internship opportunities.");
        } else {
            for (Internship internship : myInternships) {
                System.out.println(internship.toString());
            }
        }
    }

    /**
     * Displays all applications for the company representative's internships.
     * 
     * @param rep the company representative viewing applications
     */
    private void viewApplicationsForInternships(CompanyRep rep) {
        System.out.println("\nApplications for My Internships");
        System.out.println("-------------------------------");
        
        boolean found = false;
        for (Internship internship : companyRepController.getMyInternships(rep)) {
            System.out.println("\nInternship: " + internship.getTitle() + " (" + internship.getInternshipID() + ")");
            
            boolean hasApps = false;
            for (Application app : companyRepController.getApplicationsForMyInternships(rep)) {
                if (app.getInternshipID().equals(internship.getInternshipID())) {
                    Student student = studentController.findStudent(app.getStudentID());
                    System.out.println("  " + app.toString() + " | " + student.getName() + 
                                     " (Year " + student.getYearOfStudy() + ", " + student.getMajor() + ")");
                    hasApps = true;
                    found = true;
                }
            }
            
            if (!hasApps) {
                System.out.println("  No applications yet.");
            }
        }
        
        if (!found) {
            System.out.println("No applications found for your internships.");
        }
    }

    /**
     * Handles the company representative approving or rejecting applications.
     * 
     * @param rep the company representative making the decision
     */
    private void approveRejectApplications(CompanyRep rep) {
        System.out.println("\nApprove/Reject Applications");
        System.out.println("---------------------------");
        
        viewApplicationsForInternships(rep);
        
        System.out.print("\nEnter Application ID: ");
        String appID = sc.nextLine();
        System.out.print("Approve (A) or Reject (R): ");
        String decision = sc.nextLine();
        
        String result = companyRepController.approveRejectApplication(rep, appID, decision.equalsIgnoreCase("A"));
        System.out.println(result);
    }

    /**
     * Handles toggling the visibility of an internship opportunity.
     * 
     * @param rep the company representative toggling visibility
     */
    private void toggleInternshipVisibility(CompanyRep rep) {
        System.out.println("\nToggle Internship Visibility");
        System.out.println("----------------------------");
        
        viewMyInternships(rep);
        
        System.out.print("\nEnter Internship ID: ");
        String internshipID = sc.nextLine();
        
        String result = companyRepController.toggleInternshipVisibility(rep, internshipID);
        System.out.println(result);
    }

    /**
     * Handles editing an internship opportunity.
     * 
     * @param rep the company representative editing the internship
     */
    private void editInternship(CompanyRep rep) {
        System.out.println("\nEdit Internship Opportunity");
        System.out.println("---------------------------");
        
        viewMyInternships(rep);
        
        System.out.print("\nEnter Internship ID: ");
        String internshipID = sc.nextLine();
        System.out.print("Enter new Title (or press Enter to keep current): ");
        String title = sc.nextLine();
        System.out.print("Enter new Description (or press Enter to keep current): ");
        String desc = sc.nextLine();
        
        String result = companyRepController.editInternship(rep, internshipID, title, desc);
        System.out.println(result);
    }

    /**
     * Handles deleting an internship opportunity.
     * 
     * @param rep the company representative deleting the internship
     */
    private void deleteInternship(CompanyRep rep) {
        System.out.println("\nDelete Internship Opportunity");
        System.out.println("-----------------------------");
        
        viewMyInternships(rep);
        
        System.out.print("\nEnter Internship ID: ");
        String internshipID = sc.nextLine();
        System.out.print("Are you sure you want to delete this internship? (Y/N): ");
        String confirm = sc.nextLine();
        
        if (confirm.equalsIgnoreCase("Y")) {
            String result = companyRepController.deleteInternship(rep, internshipID);
            System.out.println(result);
        } else {
            System.out.println("Deletion cancelled.");
        }
    }

    /**
     * Handles the company representative changing their password.
     * 
     * @param rep the company representative changing password
     */
    private void changePassword(CompanyRep rep) {
        System.out.println("\nChange Password");
        System.out.println("---------------");
        System.out.print("Enter current password: ");
        String currentPwd = sc.nextLine();
        if (!rep.getPassword().equals(currentPwd)) {
            System.out.println("Incorrect current password!");
            return;
        }
        System.out.print("Enter new password: ");
        String newPwd = sc.nextLine();
        System.out.print("Confirm new password: ");
        String confirmPwd = sc.nextLine();
        
        if (newPwd.equals(confirmPwd)) {
            companyRepController.changePassword(rep, newPwd);
            System.out.println("Password changed successfully!");
        } else {
            System.out.println("Passwords do not match!");
        }
    }
}
