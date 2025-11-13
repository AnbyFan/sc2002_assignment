import java.util.Scanner;

public class Main {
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
        
        while (true) {
            System.out.println("\n" + appName);
            System.out.println("-----------------------");
            System.out.println("Select your role:");
            System.out.println("(1) Student");
            System.out.println("(2) Company Representative");
            System.out.println("(3) Career Center Staff");
            System.out.println("(4) Quit");
            System.out.print("Enter option: ");

            int option = sc.nextInt();
            sc.nextLine();

            switch (option) {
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
                    // exit
                    dataManager.saveAllData();
                    System.out.println("Thank you for using " + appName + "! Goodbye!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");
                    break;
            }
        }
    }
}
