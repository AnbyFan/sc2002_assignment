/**
 * Central data management class for the Internship Placement Management System.
 * Handles loading and saving of all user accounts, internships, applications, and withdrawal requests.
 * Manages CSV file I/O with graceful error handling and directory creation.
 * Maintains counters for generating unique IDs for applications, internships, and withdrawal requests.
 * 
 * @author SCEC Group 2
 * @version 1.67👐
 */

//control class to help with data loading
//graceful handling & stuff

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class DataManager {
    private ArrayList<Student> students;
    private ArrayList<CompanyRep> companyReps;
    private ArrayList<CCStaff> ccStaff;
    private ArrayList<Internship> internships;
    private ArrayList<Application> applications;
    private ArrayList<WithdrawalRequest> withdrawalRequests;

    private int applicationCounter;
    private int internshipCounter;
    private int withdrawalCounter;

    /**
     * Constructs a DataManager and initializes all ArrayLists and ID counters.
     * Automatically creates required directories (accounts and data).
     */
    public DataManager() {
        students = new ArrayList<>();
        companyReps = new ArrayList<>();
        ccStaff = new ArrayList<>();
        internships = new ArrayList<>();
        applications = new ArrayList<>();
        withdrawalRequests = new ArrayList<>();
        applicationCounter = 1;
        internshipCounter = 1;
        withdrawalCounter = 1;

        createDirectories();
    }

    /**
     * Creates the required directory structure (accounts and data folders) if they don't exist.
     */
    private void createDirectories() {
        File accountsDir = new File("accounts");
        File dataDir = new File("data");

        if (!accountsDir.exists()) {
            accountsDir.mkdir();
            System.out.println("Created accounts directory");
        }

        if (!dataDir.exists()) {
            dataDir.mkdir();
            System.out.println("Created data directory");
        }
    }

    /**
     * Loads all data from CSV files into memory.
     * Calls individual load methods for each data type in proper order.
     */
    public void loadAllData() {
        loadStudents();
        loadCCStaff();
        loadCompanyReps();
        loadInternships();
        loadApplications();
        loadWithdrawalRequests();
    }

    /**
     * Saves all data to CSV files on disk.
     * Calls individual save methods for each data type.
     */
    public void saveAllData() {
        saveStudents();
        saveCCStaff();
        saveCompanyReps();
        saveInternships();
        saveApplications();
        saveWithdrawalRequests();
    }

    /**
     * Loads student accounts from the studentAccounts.csv file.
     * Parses CSV data and creates Student objects. Handles missing files gracefully.
     */
    private void loadStudents() {
        String fileName = "accounts/studentAccounts.csv";
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            boolean isFirstLine = true;

            while ((line = br.readLine()) != null) {
                if (isFirstLine) {
                    isFirstLine = false;
                    continue;
                }

                String[] data = line.split(",");
                if (data.length >= 6) {
                    String studentID = data[0].trim();
                    String name = data[1].trim();
                    String major = data[2].trim();
                    int year = Integer.parseInt(data[3].trim());
                    String password = data[5].trim();

                    Student student = new Student(studentID, name, password, year, major);
                    students.add(student);
                }
            }
            System.out.println("Loaded " + students.size() + " student accounts");
        } catch (IOException e) {
            System.out.println("Error getting " + fileName + ": " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Error getting student data: " + e.getMessage());
        }
    }

    /**
     * Saves all student accounts to studentAccounts.csv file.
     */
    private void saveStudents() {
        String fileName = "accounts/studentAccounts.csv";
        try (PrintWriter pw = new PrintWriter(new FileWriter(fileName))) {
            pw.println("StudentID,Name,Major,Year,Email,Password");
            for (Student s : students) {
                pw.println(s.getUserID() + "," + s.getName() + "," + s.getMajor() + "," +
                        s.getYearOfStudy() + "," + s.getUserID().toLowerCase() + "@e.ntu.edu.sg," +
                        s.getPassword());
            }
        } catch (IOException e) {
            System.out.println("Error writing " + fileName + ": " + e.getMessage());
        }
    }

    /**
     * Loads Career Center Staff accounts from the CCStaffAccounts.csv file.
     */
    private void loadCCStaff() {
        String fileName = "accounts/CCStaffAccounts.csv";
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            boolean isFirstLine = true;

            while ((line = br.readLine()) != null) {
                if (isFirstLine) {
                    isFirstLine = false;
                    continue;
                }

                String[] data = line.split(",");
                if (data.length >= 6) {
                    String staffID = data[0].trim();
                    String name = data[1].trim();
                    String department = data[3].trim();
                    String password = data[5].trim();

                    CCStaff staff = new CCStaff(staffID, name, password, department);
                    ccStaff.add(staff);
                }
            }
            System.out.println("Loaded " + ccStaff.size() + " CC staff accounts.");
        } catch (IOException e) {
            System.out.println("Error getting " + fileName + ": " + e.getMessage());
        }
    }

    /**
     * Saves all Career Center Staff accounts to CCStaffAccounts.csv file.
     */
    private void saveCCStaff() {
        String fileName = "accounts/CCStaffAccounts.csv";
        try (PrintWriter pw = new PrintWriter(new FileWriter(fileName))) {
            pw.println("StaffID,Name,Role,Department,Email,Password");
            for (CCStaff s : ccStaff) {
                pw.println(s.getUserID() + "," + s.getName() + ",Career Center Staff," +
                        s.getStaffDepartment() + "," + s.getUserID() + "@ntu.edu.sg," +
                        s.getPassword());
            }
        } catch (IOException e) {
            System.out.println("Error writing " + fileName + ": " + e.getMessage());
        }
    }

    /**
     * Loads company representative accounts from the CompRepAccounts.csv file.
     */
    private void loadCompanyReps() {
        String fileName = "accounts/CompRepAccounts.csv";
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            boolean isFirstLine = true;

            while ((line = br.readLine()) != null) {
                if (isFirstLine) {
                    isFirstLine = false;
                    continue;
                }

                if (line.trim().isEmpty())
                    continue;

                String[] data = line.split(",");
                if (data.length >= 8) {
                    String companyRepID = data[0].trim();
                    String name = data[1].trim();
                    String companyName = data[2].trim();
                    String department = data[3].trim();
                    String position = data[4].trim();
                    String status = data[6].trim();
                    String password = data[7].trim();

                    CompanyRep rep = new CompanyRep(companyRepID, name, password, companyName, department, position);
                    rep.setApproved(status.equalsIgnoreCase("Approved"));
                    companyReps.add(rep);
                }
            }
            System.out.println("Loaded " + companyReps.size() + " company rep. accounts");
        } catch (IOException e) {
            System.out.println("Error getting " + fileName + ": " + e.getMessage());
        }
    }

    /**
     * Saves all company representative accounts to CompRepAccounts.csv file.
     */
    private void saveCompanyReps() {
        String fileName = "accounts/CompRepAccounts.csv";
        try (PrintWriter pw = new PrintWriter(new FileWriter(fileName))) {
            pw.println("CompanyRepID,Name,CompanyName,Department,Position,Email,Status,Password");
            for (CompanyRep r : companyReps) {
                pw.println(r.getUserID() + "," + r.getName() + "," + r.getCompanyName() + "," +
                        r.getDepartment() + "," + r.getPosition() + "," + r.getUserID() + "," +
                        (r.isApproved() ? "Approved" : "Pending") + "," + r.getPassword());
            }
        } catch (IOException e) {
            System.out.println("Error writing " + fileName + ": " + e.getMessage());
        }
    }

    /**
     * Loads internship opportunities from the internships.csv file.
     */
    private void loadInternships() {
        String fileName = "data/internships.csv";
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            boolean isFirstLine = true;

            while ((line = br.readLine()) != null) {
                if (isFirstLine) {
                    isFirstLine = false;
                    continue;
                }

                if (line.trim().isEmpty())
                    continue;

                String[] data = line.split(",");
                if (data.length >= 11) {
                    String internshipID = data[0].trim();
                    String title = data[1].trim();
                    String description = data[2].trim();
                    String level = data[3].trim();
                    String preferredMajor = data[4].trim();
                    LocalDate openingDate = LocalDate.parse(data[5].trim());
                    LocalDate closingDate = LocalDate.parse(data[6].trim());
                    String companyName = data[7].trim();
                    String companyRepID = data[8].trim();
                    int slots = Integer.parseInt(data[9].trim());
                    String status = data[10].trim();
                    boolean visible = data.length > 11 ? Boolean.parseBoolean(data[11].trim()) : true;
                    int filledSlots = data.length > 12 ? Integer.parseInt(data[12].trim()) : 0;

                    Internship internship = new Internship(internshipID, title, description, level,
                            preferredMajor, openingDate, closingDate,
                            companyName, companyRepID, slots);
                    internship.setStatus(status);
                    internship.setVisible(visible);
                    internship.setFilledSlots(filledSlots);
                    internships.add(internship);

                    int idNum = Integer.parseInt(internshipID.substring(1));
                    if (idNum >= internshipCounter) {
                        internshipCounter = idNum + 1;
                    }
                }
            }
            System.out.println("Loaded " + internships.size() + " internships.");
        } catch (IOException e) {
            System.out.println("Creating internships file");
        }
    }

    /**
     * Saves all internship opportunities to internships.csv file.
     */
    private void saveInternships() {
        String fileName = "data/internships.csv";
        try (PrintWriter pw = new PrintWriter(new FileWriter(fileName))) {
            pw.println(
                    "InternshipID,Title,Description,Level,PreferredMajor,OpeningDate,ClosingDate,CompanyName,CompanyRepID,Slots,Status,Visible,FilledSlots");
            for (Internship i : internships) {
                pw.println(i.getInternshipID() + "," + i.getTitle() + "," + i.getDescription() + "," +
                        i.getLevel() + "," + i.getPreferredMajor() + "," + i.getOpeningDate() + "," +
                        i.getClosingDate() + "," + i.getCompanyName() + "," + i.getCompanyRepID() + "," +
                        i.getSlots() + "," + i.getStatus() + "," + i.isVisible() + "," + i.getFilledSlots());
            }
        } catch (IOException e) {
            System.out.println("Error writing " + fileName + ": " + e.getMessage());
        }
    }

    /**
     * Loads internship applications from the applications.csv file.
     */
    private void loadApplications() {
        String fileName = "data/applications.csv";
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            boolean isFirstLine = true;

            while ((line = br.readLine()) != null) {
                if (isFirstLine) {
                    isFirstLine = false;
                    continue;
                }

                if (line.trim().isEmpty())
                    continue;

                String[] data = line.split(",");
                if (data.length >= 5) {
                    String applicationID = data[0].trim();
                    String studentID = data[1].trim();
                    String internshipID = data[2].trim();
                    String status = data[3].trim();
                    LocalDate applicationDate = LocalDate.parse(data[4].trim());

                    Application app = new Application(applicationID, studentID, internshipID, status, applicationDate);
                    applications.add(app);

                    int idNum = Integer.parseInt(applicationID.substring(1));
                    if (idNum >= applicationCounter) {
                        applicationCounter = idNum + 1;
                    }
                }
            }
            System.out.println("Loaded " + applications.size() + " applications.");
        } catch (IOException e) {
            System.out.println("No applications file found or error reading file. Starting fresh.");
        }
    }

    /**
     * Saves all internship applications to applications.csv file.
     */
    private void saveApplications() {
        String fileName = "data/applications.csv";
        try (PrintWriter pw = new PrintWriter(new FileWriter(fileName))) {
            pw.println("ApplicationID,StudentID,InternshipID,Status,ApplicationDate");
            for (Application a : applications) {
                pw.println(a.getApplicationID() + "," + a.getStudentID() + "," +
                        a.getInternshipID() + "," + a.getStatus() + "," + a.getApplicationDate());
            }
        } catch (IOException e) {
            System.out.println("Error writing " + fileName + ": " + e.getMessage());
        }
    }

    /**
     * Loads withdrawal requests from the withdrawalRequests.csv file.
     */
    private void loadWithdrawalRequests() {
        String fileName = "data/withdrawalRequests.csv";
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            boolean isFirstLine = true;

            while ((line = br.readLine()) != null) {
                if (isFirstLine) {
                    isFirstLine = false;
                    continue;
                }

                if (line.trim().isEmpty())
                    continue;

                String[] data = line.split(",");
                if (data.length >= 5) {
                    String requestID = data[0].trim();
                    String applicationID = data[1].trim();
                    String studentID = data[2].trim();
                    String status = data[3].trim();
                    LocalDate requestDate = LocalDate.parse(data[4].trim());

                    WithdrawalRequest wr = new WithdrawalRequest(requestID, applicationID, studentID, status,
                            requestDate);
                    withdrawalRequests.add(wr);

                    int idNum = Integer.parseInt(requestID.substring(1));
                    if (idNum >= withdrawalCounter) {
                        withdrawalCounter = idNum + 1;
                    }
                }
            }
            System.out.println("Loaded " + withdrawalRequests.size() + " withdrawal requests.");
        } catch (IOException e) {
            System.out.println("Created withdrawal requests file");
        }
    }

    /**
     * Saves all withdrawal requests to withdrawalRequests.csv file.
     */
    private void saveWithdrawalRequests() {
        String fileName = "data/withdrawalRequests.csv";
        try (PrintWriter pw = new PrintWriter(new FileWriter(fileName))) {
            pw.println("RequestID,ApplicationID,StudentID,Status,RequestDate");
            for (WithdrawalRequest w : withdrawalRequests) {
                pw.println(w.getRequestID() + "," + w.getApplicationID() + "," +
                        w.getStudentID() + "," + w.getStatus() + "," + w.getRequestDate());
            }
        } catch (IOException e) {
            System.out.println("Error writing " + fileName + ": " + e.getMessage());
        }
    }

    /**
     * Gets all students.
     * 
     * @return ArrayList of all Student objects
     */
    public ArrayList<Student> getStudents() {
        return students;
    }

    /**
     * Gets all company representatives.
     * 
     * @return ArrayList of all CompanyRep objects
     */
    public ArrayList<CompanyRep> getCompanyReps() {
        return companyReps;
    }

    /**
     * Gets all Career Center Staff members.
     * 
     * @return ArrayList of all CCStaff objects
     */
    public ArrayList<CCStaff> getCCStaff() {
        return ccStaff;
    }

    /**
     * Gets all internships.
     * 
     * @return ArrayList of all Internship objects
     */
    public ArrayList<Internship> getInternships() {
        return internships;
    }

    /**
     * Gets all applications.
     * 
     * @return ArrayList of all Application objects
     */
    public ArrayList<Application> getApplications() {
        return applications;
    }

    /**
     * Gets all withdrawal requests.
     * 
     * @return ArrayList of all WithdrawalRequest objects
     */
    public ArrayList<WithdrawalRequest> getWithdrawalRequests() {
        return withdrawalRequests;
    }

    /**
     * Gets the next application ID and increments the counter.
     * 
     * @return the next application ID number
     */
    public int getNextApplicationID() {
        return applicationCounter++;
    }

    /**
     * Gets the next internship ID and increments the counter.
     * 
     * @return the next internship ID number
     */
    public int getNextInternshipID() {
        return internshipCounter++;
    }

    /**
     * Gets the next withdrawal request ID and increments the counter.
     * 
     * @return the next withdrawal ID number
     */
    public int getNextWithdrawalID() {
        return withdrawalCounter++;
    }
}
