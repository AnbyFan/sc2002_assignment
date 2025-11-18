//control class again for cc staff
//same as other 2 idk graceful handling bbabaabababb

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;

public class CCStaffController {
    private DataManager dataManager;

    public CCStaffController(DataManager dataManager) {
        this.dataManager = dataManager;
    }

    public CCStaff authenticate(String userID, String password) {
        for (CCStaff staff : dataManager.getCCStaff()) {
            if (staff.getUserID().equals(userID) && staff.getPassword().equals(password)) {
                return staff;
            }
        }
        return null;
    }

    public ArrayList<CompanyRep> getPendingCompanyReps() {
        ArrayList<CompanyRep> pending = new ArrayList<>();
        for (CompanyRep rep : dataManager.getCompanyReps()) {
            if (!rep.isApproved()) {
                pending.add(rep);
            }
        }
        return pending;
    }

    public String approveCompanyRep(String repID) {
        CompanyRep rep = findCompanyRep(repID);
        if (rep == null) {
            return "Company Representative not found!";
        }
        
        rep.setApproved(true);
        return "Company Representative approved!";
    }

    public String rejectCompanyRep(String repID) {
        CompanyRep rep = findCompanyRep(repID);
        if (rep == null) {
            return "Company Representative not found!";
        }
        
        dataManager.getCompanyReps().remove(rep);
        return "Company Representative rejected and removed.";
    }

    public ArrayList<Internship> getPendingInternships() {
        ArrayList<Internship> pending = new ArrayList<>();
        for (Internship internship : dataManager.getInternships()) {
            if (internship.getStatus().equals("Pending")) {
                pending.add(internship);
            }
        }
        return pending;
    }

    public String approveInternship(String internshipID) {
        Internship internship = findInternship(internshipID);
        if (internship == null) {
            return "Internship not found!";
        }
        
        internship.setStatus("Approved");
        return "Internship approved!";
    }

    public String rejectInternship(String internshipID) {
        Internship internship = findInternship(internshipID);
        if (internship == null) {
            return "Internship not found!";
        }
        
        internship.setStatus("Rejected");
        return "Internship rejected!";
    }

    public ArrayList<WithdrawalRequest> getPendingWithdrawals() {
        ArrayList<WithdrawalRequest> pending = new ArrayList<>();
        for (WithdrawalRequest wr : dataManager.getWithdrawalRequests()) {
            if (wr.getStatus().equals("Pending")) {
                pending.add(wr);
            }
        }
        return pending;
    }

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

    public String rejectWithdrawal(String reqID) {
        WithdrawalRequest wr = findWithdrawalRequest(reqID);
        if (wr == null) {
            return "Withdrawal request not found!";
        }
        
        wr.setStatus("Rejected");
        return "Withdrawal request rejected!";
    }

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
            case "Company":
                for (Internship i : dataManager.getInternships()) {
                    if (i.getCompanyName().equalsIgnoreCase(filterValue)) {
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

    public ArrayList<Internship> getAllInternships() {
        ArrayList<Internship> all = new ArrayList<>(dataManager.getInternships());
        all.sort(Comparator.comparing(Internship::getTitle));
        return all;
    }

    public void changePassword(CCStaff staff, String newPassword) {
        staff.setPassword(newPassword);
    }

    private CompanyRep findCompanyRep(String userID) {
        for (CompanyRep rep : dataManager.getCompanyReps()) {
            if (rep.getUserID().equals(userID)) return rep;
        }
        return null;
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

    private WithdrawalRequest findWithdrawalRequest(String requestID) {
        for (WithdrawalRequest w : dataManager.getWithdrawalRequests()) {
            if (w.getRequestID().equals(requestID)) return w;
        }
        return null;
    }
}
