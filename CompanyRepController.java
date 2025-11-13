//control class for company representative
//same thing as student/cc staff controller

import java.time.LocalDate;
import java.util.ArrayList;

public class CompanyRepController {
    private DataManager dataManager;

    public CompanyRepController(DataManager dataManager) {
        this.dataManager = dataManager;
    }

    public CompanyRep authenticate(String userID, String password) {
        for (CompanyRep rep : dataManager.getCompanyReps()) {
            if (rep.getUserID().equals(userID) && rep.getPassword().equals(password)) {
                return rep;
            }
        }
        return null;
    }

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
        
        return "Internship opportunity created! Internship ID: " + internshipID + 
               "\nPending approval from Career Center Staff.";
    }

    public ArrayList<Internship> getMyInternships(CompanyRep rep) {
        ArrayList<Internship> myInternships = new ArrayList<>();
        for (Internship internship : dataManager.getInternships()) {
            if (internship.getCompanyRepID().equals(rep.getUserID())) {
                myInternships.add(internship);
            }
        }
        return myInternships;
    }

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
            return "Application approved!";
        } else {
            app.setStatus("Unsuccessful");
            return "Application rejected!";
        }
    }

    public String toggleInternshipVisibility(CompanyRep rep, String internshipID) {
        Internship internship = findInternship(internshipID);
        if (internship == null || !internship.getCompanyRepID().equals(rep.getUserID())) {
            return "Invalid Internship ID!";
        }
        
        internship.setVisible(!internship.isVisible());
        return "Visibility toggled! Now " + (internship.isVisible() ? "visible" : "hidden");
    }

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

    public String deleteInternship(CompanyRep rep, String internshipID) {
        Internship internship = findInternship(internshipID);
        if (internship == null || !internship.getCompanyRepID().equals(rep.getUserID())) {
            return "Invalid Internship ID!";
        }
        
        dataManager.getInternships().remove(internship);
        dataManager.getApplications().removeIf(app -> app.getInternshipID().equals(internshipID));
        
        return "Internship deleted successfully!";
    }

    public void changePassword(CompanyRep rep, String newPassword) {
        rep.setPassword(newPassword);
    }

    private Internship findInternship(String internshipID) {
        for (Internship i : dataManager.getInternships()) {
            if (i.getInternshipID().equals(internshipID)) return i;
        }
        return null;
    }

    private Application findApplication(String applicationID) {
        for (Application a : dataManager.getApplications()) {
            if (a.getApplicationID().equals(applicationID)) return a;
        }
        return null;
    }
}
