/**
 * Entry point for the Internship Placement Management System.
 * Initializes all controllers, user interfaces, and manages the main application flow.
 * Provides role-based navigation for Students, Company Representatives, and Career Center Staff.
 * 
 * @author SCEC Group 2
 * @version 1.67👐
 */
import java.util.Scanner;

public class Main {
    /**
     * Main method - entry point for the application.
     * Initializes data, controllers, and UIs, then manages the main menu loop.
     * 
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        String appName = "Super Cool Internship Placement Management System"; // lazy
        Scanner sc = new Scanner(System.in);
        
        DataManager dataManager = new DataManager();
        dataManager.loadAllData();
        
        StudentController studentController = new StudentController(dataManager);
        CompanyRepController companyRepController = new CompanyRepController(dataManager);
        CCStaffController ccStaffController = new CCStaffController(dataManager);
        
        StudentUI studentUI = new StudentUI(sc, studentController, dataManager);
        CompanyRepUI companyRepUI = new CompanyRepUI(sc, companyRepController, studentController);
        CCStaffUI ccStaffUI = new CCStaffUI(sc, ccStaffController, studentController, dataManager);
        
        boolean running = true;
        while (running) {
            System.out.println("\n" + appName);
            System.out.println("-----------------------");
            System.out.println("Select your role:");
            System.out.println("(1) Student");
            System.out.println("(2) Company Representative");
            System.out.println("(3) Career Center Staff");
            System.out.println("(4) Quit");
            System.out.print("Enter option: ");

            try {
                int role = Integer.parseInt(sc.nextLine());

                switch (role) {
                    case 1:
                        studentUI.displayLoginScreen();
                        break;
                    case 2:
                        companyRepUI.displayLoginScreen();
                        break;
                    case 3:
                        ccStaffUI.displayLoginScreen();
                        break;
                    case 4:
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid option.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
        // sc.close(); // Keep System.in open for piped input
        System.out.println("Exiting application.");
    }
}
