//CLI just for student, easier to manage if modification needed

import java.util.ArrayList;
import java.util.Scanner;

public class StudentUI {
    private Scanner sc;
    private StudentController studentController;
    private DataManager dataManager;

    public StudentUI(Scanner sc, StudentController studentController, DataManager dataManager) {
        this.sc = sc;
        this.studentController = studentController;
        this.dataManager = dataManager;
    }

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

            int option = sc.nextInt();
            sc.nextLine();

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
        }
    }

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

    private void applyForInternship(Student student) {
        System.out.println("\nApply for Internship");
        System.out.println("--------------------");
        System.out.print("Enter Internship ID: ");
        String internshipID = sc.nextLine();
        
        String result = studentController.applyForInternship(student, internshipID);
        System.out.println(result);
    }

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

    private void requestWithdrawal(Student student) {
        System.out.println("\nRequest Withdrawal");
        System.out.println("------------------");
        
        viewMyApplications(student);
        
        System.out.print("Enter Application ID to withdraw: ");
        String appID = sc.nextLine();
        
        String result = studentController.requestWithdrawal(student, appID);
        System.out.println(result);
    }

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

    private Internship findInternship(String internshipID) {
        for (Internship i : dataManager.getInternships()) {
            if (i.getInternshipID().equals(internshipID)) return i;
        }
        return null;
    }
}
