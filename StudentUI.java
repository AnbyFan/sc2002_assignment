/**
 * User interface class for student interactions in the internship placement system.
 * Displays login screen, menus, and handles all student-related user interactions.
 * Provides students with a command-line interface to manage their internship applications.
 * 
 * @author SCEC Group 2
 * @version 1.67👐
 */
//CLI just for student, easier to manage if modification needed

import java.util.ArrayList;
import java.util.Scanner;

public class StudentUI {
    private Scanner sc;
    private StudentController studentController;
    private DataManager dataManager;

    /**
     * Constructs a StudentUI with a Scanner, StudentController, and DataManager.
     * 
     * @param sc the Scanner for user input
     * @param studentController the StudentController for business logic
     * @param dataManager the DataManager for data access
     */
    public StudentUI(Scanner sc, StudentController studentController, DataManager dataManager) {
        this.sc = sc;
        this.studentController = studentController;
        this.dataManager = dataManager;
    }

    /**
     * Displays the student login screen and handles authentication.
     */
    public void displayLoginScreen() {
        System.out.println("\nStudent Portal");
        System.out.println("--------------");
        System.out.print("Enter Student ID (e.g., U1234567A): ");
        String userID = sc.nextLine();
        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        Student student = studentController.authenticate(userID, password);
        if (student == null) {
            System.out.println("Invalid credentials!");
            return;
        }

        System.out.println("Login successful! Welcome, " + student.getName());
        displayStudentMenu(student);
    }

    /**
     * Displays the main student menu and handles menu navigation.
     * 
     * @param student the logged-in student
     */
    private void displayStudentMenu(Student student) {
        boolean loggedIn = true;
        while (loggedIn) {
            System.out.println("\nStudent Menu");
            System.out.println("------------");
            System.out.println("(1) View Available Internships");
            System.out.println("(2) Apply for Internship");
            System.out.println("(3) View My Applications");
            System.out.println("(4) Accept Internship Placement");
            System.out.println("(5) Request Withdrawal");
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
                        viewAvailableInternships(student);
                        break;
                    case 2:
                        applyForInternship(student);
                        break;
                    case 3:
                        viewMyApplications(student);
                        break;
                    case 4:
                        acceptPlacement(student);
                        break;
                    case 5:
                        requestWithdrawal(student);
                        break;
                    case 6:
                        changePassword(student);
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
     * Displays available internships that the student can apply for.
     * 
     * @param student the student viewing internships
     */
    private void viewAvailableInternships(Student student) {
        System.out.println("\nAvailable Internships");
        System.out.println("---------------------");
        
        ArrayList<Internship> available = studentController.getAvailableInternships(student);
        
        if (available.isEmpty()) {
            System.out.println("No available internships found.");
        } else {
            for (Internship internship : available) {
                System.out.println(internship.toString());
            }
        }
    }

    /**
     * Handles the student applying for an internship.
     * 
     * @param student the student applying
     */
    private void applyForInternship(Student student) {
        System.out.println("\nApply for Internship");
        System.out.println("--------------------");
        System.out.print("Enter Internship ID: ");
        String internshipID = sc.nextLine();
        
        String result = studentController.applyForInternship(student, internshipID);
        System.out.println(result);
    }

    /**
     * Displays all applications for the student.
     * 
     * @param student the student viewing applications
     */
    private void viewMyApplications(Student student) {
        System.out.println("\nMy Applications");
        System.out.println("---------------");
        
        ArrayList<Application> myApps = studentController.getMyApplications(student);
        
        if (myApps.isEmpty()) {
            System.out.println("You have no applications.");
        } else {
            for (Application app : myApps) {
                Internship internship = findInternship(app.getInternshipID());
                if (internship != null) {
                    System.out.println(app.toString() + " | " + internship.getTitle());
                }
            }
        }
    }

    /**
     * Handles the student accepting a successful internship placement.
     * 
     * @param student the student accepting placement
     */
    private void acceptPlacement(Student student) {
        System.out.println("\nAccept Internship Placement");
        System.out.println("---------------------------");
        
        ArrayList<Application> successfulApps = new ArrayList<>();
        for (Application app : studentController.getMyApplications(student)) {
            if (app.getStatus().equals("Successful")) {
                successfulApps.add(app);
            }
        }
        
        if (successfulApps.isEmpty()) {
            System.out.println("You have no successful applications to accept.");
            return;
        }
        
        System.out.println("Your successful applications:");
        for (Application app : successfulApps) {
            Internship internship = findInternship(app.getInternshipID());
            System.out.println(app.getApplicationID() + " - " + internship.getTitle());
        }
        
        System.out.print("Enter Application ID to accept: ");
        String appID = sc.nextLine();
        
        String result = studentController.acceptPlacement(student, appID);
        System.out.println(result);
    }

    /**
     * Handles the student requesting withdrawal from an internship.
     * 
     * @param student the student requesting withdrawal
     */
    private void requestWithdrawal(Student student) {
        System.out.println("\nRequest Withdrawal");
        System.out.println("------------------");
        
        viewMyApplications(student);
        
        System.out.print("Enter Application ID to withdraw: ");
        String appID = sc.nextLine();
        
        String result = studentController.requestWithdrawal(student, appID);
        System.out.println(result);
    }

    /**
     * Handles the student changing their password.
     * 
     * @param student the student changing password
     */
    private void changePassword(Student student) {
        System.out.println("\nChange Password");
        System.out.println("---------------");
        System.out.print("Enter current password: ");
        String currentPwd = sc.nextLine();
        if (!student.getPassword().equals(currentPwd)) {
            System.out.println("Incorrect current password!");
            return;
        }
        System.out.print("Enter new password: ");
        String newPwd = sc.nextLine();
        System.out.print("Confirm new password: ");
        String confirmPwd = sc.nextLine();
        
        if (newPwd.equals(confirmPwd)) {
            studentController.changePassword(student, newPwd);
            System.out.println("Password changed successfully!");
        } else {
            System.out.println("Passwords do not match!");
        }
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
