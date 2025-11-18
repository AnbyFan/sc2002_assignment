/**
 * Test Case 24: Generate and Filter Internship Opportunities
 * 
 * Test: Generate reports with various filters (placement status, major, company, level, etc.).
 * Expected Behavior: Accurate report generation with options to filter by placement status, 
 *                    major, company, level, and other specified categories.
 * Failure Indicators: Reports are inaccurate, incomplete, or filtering does not work as expected.
 */

import java.time.LocalDate;
import java.util.ArrayList;

public class TestCase24 {
    private DataManager dataManager;
    private CCStaffController ccStaffController;
    private int passedTests = 0;
    private int failedTests = 0;
    private int totalTests = 0;

    public TestCase24() {
        dataManager = new DataManager();
        ccStaffController = new CCStaffController(dataManager);
    }

    public static void main(String[] args) {
        TestCase24 test = new TestCase24();
        test.runAllTests();
    }

    public void runAllTests() {
        System.out.println("===========================================");
        System.out.println("Test Case 24: Generate and Filter Internship Opportunities");
        System.out.println("===========================================\n");

        // Setup test data
        setupTestData();

        // Run all filter tests
        testFilterByStatus();
        testFilterByMajor();
        testFilterByCompany();
        testFilterByLevel();
        testFilterByClosingDate();
        testFilterAll();
        
        // Edge case tests
        testFilterEmptyResult();
        testFilterCaseInsensitive();
        testFilterInvalidDate();
        testFilterMultipleResults();

        // Print summary
        printTestSummary();
    }

    private void setupTestData() {
        System.out.println("Setting up test data...");
        
        // Create test internships with various attributes
        Internship i1 = new Internship("I001", "Software Engineer Intern", 
            "Develop web applications", "Intermediate", "Computer Science",
            LocalDate.of(2024, 1, 1), LocalDate.of(2024, 6, 30),
            "TechCorp Singapore", "john.smith@techcorp.com", 5);
        i1.setStatus("Approved");
        i1.setFilledSlots(2);
        
        Internship i2 = new Internship("I002", "Data Analyst Intern",
            "Analyze business data", "Basic", "Data Science & AI",
            LocalDate.of(2024, 2, 1), LocalDate.of(2024, 7, 31),
            "DataInsights Ltd", "rep@datainsights.com", 3);
        i2.setStatus("Pending");
        
        Internship i3 = new Internship("I003", "AI Research Intern",
            "Research machine learning", "Advanced", "Data Science & AI",
            LocalDate.of(2024, 3, 1), LocalDate.of(2024, 6, 30),
            "TechCorp Singapore", "john.smith@techcorp.com", 2);
        i3.setStatus("Approved");
        i3.setFilledSlots(2);
        i3.setStatus("Filled");
        
        Internship i4 = new Internship("I004", "Network Engineer Intern",
            "Network infrastructure", "Intermediate", "Computer Engineering",
            LocalDate.of(2024, 1, 15), LocalDate.of(2024, 8, 15),
            "NetSolutions Inc", "hr@netsolutions.com", 4);
        i4.setStatus("Rejected");
        
        Internship i5 = new Internship("I005", "Mobile App Developer",
            "Develop mobile applications", "Basic", "Computer Science",
            LocalDate.of(2024, 2, 15), LocalDate.of(2024, 7, 31),
            "AppDev Studio", "jobs@appdev.com", 3);
        i5.setStatus("Approved");
        i5.setFilledSlots(1);
        
        Internship i6 = new Internship("I006", "Backend Developer",
            "Server-side development", "Advanced", "Computer Science",
            LocalDate.of(2024, 4, 1), LocalDate.of(2024, 9, 30),
            "TechCorp Singapore", "john.smith@techcorp.com", 2);
        i6.setStatus("Pending");

        // Add all internships to data manager
        dataManager.getInternships().add(i1);
        dataManager.getInternships().add(i2);
        dataManager.getInternships().add(i3);
        dataManager.getInternships().add(i4);
        dataManager.getInternships().add(i5);
        dataManager.getInternships().add(i6);
        
        System.out.println("Created " + dataManager.getInternships().size() + " test internships.\n");
    }

    private void testFilterByStatus() {
        System.out.println("TEST: Filter by Status (Placement Status)");
        System.out.println("------------------------------------------");
        
        // Test Approved status
        ArrayList<Internship> approved = ccStaffController.generateReport("Status", "Approved");
        assertTrue("Filter by Status='Approved' should return 2 internships", approved.size() == 2);
        for (Internship i : approved) {
            assertTrue("All filtered internships should have 'Approved' status", 
                      i.getStatus().equals("Approved"));
        }
        
        // Test Pending status
        ArrayList<Internship> pending = ccStaffController.generateReport("Status", "Pending");
        assertTrue("Filter by Status='Pending' should return 2 internships", pending.size() == 2);
        for (Internship i : pending) {
            assertTrue("All filtered internships should have 'Pending' status", 
                      i.getStatus().equals("Pending"));
        }
        
        // Test Rejected status
        ArrayList<Internship> rejected = ccStaffController.generateReport("Status", "Rejected");
        assertTrue("Filter by Status='Rejected' should return 1 internship", rejected.size() == 1);
        
        // Test Filled status
        ArrayList<Internship> filled = ccStaffController.generateReport("Status", "Filled");
        assertTrue("Filter by Status='Filled' should return 1 internship", filled.size() == 1);
        
        System.out.println();
    }

    private void testFilterByMajor() {
        System.out.println("TEST: Filter by Major");
        System.out.println("---------------------");
        
        // Test Computer Science major
        ArrayList<Internship> cs = ccStaffController.generateReport("Major", "Computer Science");
        assertTrue("Filter by Major='Computer Science' should return 3 internships", cs.size() == 3);
        for (Internship i : cs) {
            assertTrue("All filtered internships should have 'Computer Science' as preferred major", 
                      i.getPreferredMajor().equals("Computer Science"));
        }
        
        // Test Data Science & AI major
        ArrayList<Internship> ds = ccStaffController.generateReport("Major", "Data Science & AI");
        assertTrue("Filter by Major='Data Science & AI' should return 2 internships", ds.size() == 2);
        
        // Test Computer Engineering major
        ArrayList<Internship> ce = ccStaffController.generateReport("Major", "Computer Engineering");
        assertTrue("Filter by Major='Computer Engineering' should return 1 internship", ce.size() == 1);
        
        System.out.println();
    }

    private void testFilterByCompany() {
        System.out.println("TEST: Filter by Company");
        System.out.println("-----------------------");
        
        // Test TechCorp Singapore
        ArrayList<Internship> techcorp = ccStaffController.generateReport("Company", "TechCorp Singapore");
        assertTrue("Filter by Company='TechCorp Singapore' should return 3 internships", 
                  techcorp.size() == 3);
        for (Internship i : techcorp) {
            assertTrue("All filtered internships should be from 'TechCorp Singapore'", 
                      i.getCompanyName().equals("TechCorp Singapore"));
        }
        
        // Test other companies
        ArrayList<Internship> datainsights = ccStaffController.generateReport("Company", "DataInsights Ltd");
        assertTrue("Filter by Company='DataInsights Ltd' should return 1 internship", 
                  datainsights.size() == 1);
        
        ArrayList<Internship> netsolutions = ccStaffController.generateReport("Company", "NetSolutions Inc");
        assertTrue("Filter by Company='NetSolutions Inc' should return 1 internship", 
                  netsolutions.size() == 1);
        
        ArrayList<Internship> appdev = ccStaffController.generateReport("Company", "AppDev Studio");
        assertTrue("Filter by Company='AppDev Studio' should return 1 internship", 
                  appdev.size() == 1);
        
        System.out.println();
    }

    private void testFilterByLevel() {
        System.out.println("TEST: Filter by Level");
        System.out.println("---------------------");
        
        // Test Basic level
        ArrayList<Internship> basic = ccStaffController.generateReport("Level", "Basic");
        assertTrue("Filter by Level='Basic' should return 2 internships", basic.size() == 2);
        for (Internship i : basic) {
            assertTrue("All filtered internships should have 'Basic' level", 
                      i.getLevel().equals("Basic"));
        }
        
        // Test Intermediate level
        ArrayList<Internship> intermediate = ccStaffController.generateReport("Level", "Intermediate");
        assertTrue("Filter by Level='Intermediate' should return 2 internships", 
                  intermediate.size() == 2);
        
        // Test Advanced level
        ArrayList<Internship> advanced = ccStaffController.generateReport("Level", "Advanced");
        assertTrue("Filter by Level='Advanced' should return 2 internships", advanced.size() == 2);
        
        System.out.println();
    }

    private void testFilterByClosingDate() {
        System.out.println("TEST: Filter by Closing Date");
        System.out.println("----------------------------");
        
        // Test specific closing date 2024-06-30
        ArrayList<Internship> june30 = ccStaffController.generateReport("ClosingDate", "2024-06-30");
        assertTrue("Filter by ClosingDate='2024-06-30' should return 2 internships", 
                  june30.size() == 2);
        for (Internship i : june30) {
            assertTrue("All filtered internships should have closing date 2024-06-30", 
                      i.getClosingDate().equals(LocalDate.of(2024, 6, 30)));
        }
        
        // Test another closing date 2024-07-31
        ArrayList<Internship> july31 = ccStaffController.generateReport("ClosingDate", "2024-07-31");
        assertTrue("Filter by ClosingDate='2024-07-31' should return 2 internships", 
                  july31.size() == 2);
        
        System.out.println();
    }

    private void testFilterAll() {
        System.out.println("TEST: Filter All (No Filter)");
        System.out.println("----------------------------");
        
        ArrayList<Internship> all = ccStaffController.generateReport("All", "");
        assertTrue("Filter 'All' should return all 6 internships", all.size() == 6);
        
        // Verify that results are sorted by title
        boolean sorted = true;
        for (int i = 0; i < all.size() - 1; i++) {
            if (all.get(i).getTitle().compareTo(all.get(i + 1).getTitle()) > 0) {
                sorted = false;
                break;
            }
        }
        assertTrue("Results should be sorted by title", sorted);
        
        System.out.println();
    }

    private void testFilterEmptyResult() {
        System.out.println("TEST: Filter with Empty Result");
        System.out.println("-------------------------------");
        
        // Test with non-existent status
        ArrayList<Internship> nonExistent = ccStaffController.generateReport("Status", "NonExistent");
        assertTrue("Filter with non-existent status should return empty list", 
                  nonExistent.isEmpty());
        
        // Test with non-existent company
        ArrayList<Internship> noCompany = ccStaffController.generateReport("Company", "NoSuchCompany");
        assertTrue("Filter with non-existent company should return empty list", 
                  noCompany.isEmpty());
        
        System.out.println();
    }

    private void testFilterCaseInsensitive() {
        System.out.println("TEST: Filter Case Insensitivity");
        System.out.println("-------------------------------");
        
        // Test case insensitive status filter
        ArrayList<Internship> approved1 = ccStaffController.generateReport("Status", "approved");
        ArrayList<Internship> approved2 = ccStaffController.generateReport("Status", "APPROVED");
        ArrayList<Internship> approved3 = ccStaffController.generateReport("Status", "Approved");
        assertTrue("Case insensitive: lowercase 'approved' should return same results", 
                  approved1.size() == approved3.size());
        assertTrue("Case insensitive: uppercase 'APPROVED' should return same results", 
                  approved2.size() == approved3.size());
        
        // Test case insensitive company filter
        ArrayList<Internship> company1 = ccStaffController.generateReport("Company", "techcorp singapore");
        ArrayList<Internship> company2 = ccStaffController.generateReport("Company", "TECHCORP SINGAPORE");
        ArrayList<Internship> company3 = ccStaffController.generateReport("Company", "TechCorp Singapore");
        assertTrue("Case insensitive: lowercase company name should return same results", 
                  company1.size() == company3.size());
        assertTrue("Case insensitive: uppercase company name should return same results", 
                  company2.size() == company3.size());
        
        System.out.println();
    }

    private void testFilterInvalidDate() {
        System.out.println("TEST: Filter with Invalid Date Format");
        System.out.println("-------------------------------------");
        
        boolean exceptionThrown = false;
        try {
            ArrayList<Internship> result = ccStaffController.generateReport("ClosingDate", "invalid-date");
        } catch (Exception e) {
            exceptionThrown = true;
        }
        assertTrue("Invalid date format should throw an exception", exceptionThrown);
        
        System.out.println();
    }

    private void testFilterMultipleResults() {
        System.out.println("TEST: Filter Returning Multiple Results");
        System.out.println("---------------------------------------");
        
        // Test filter that returns multiple internships from same company
        ArrayList<Internship> techcorp = ccStaffController.generateReport("Company", "TechCorp Singapore");
        assertTrue("Multiple internships from same company should all be returned", 
                  techcorp.size() == 3);
        
        // Verify all have different IDs
        boolean allUnique = true;
        for (int i = 0; i < techcorp.size(); i++) {
            for (int j = i + 1; j < techcorp.size(); j++) {
                if (techcorp.get(i).getInternshipID().equals(techcorp.get(j).getInternshipID())) {
                    allUnique = false;
                    break;
                }
            }
        }
        assertTrue("All returned internships should have unique IDs", allUnique);
        
        System.out.println();
    }

    // Helper method to assert conditions
    private void assertTrue(String testName, boolean condition) {
        totalTests++;
        if (condition) {
            passedTests++;
            System.out.println("  ✓ PASS: " + testName);
        } else {
            failedTests++;
            System.out.println("  ✗ FAIL: " + testName);
        }
    }

    private void printTestSummary() {
        System.out.println("===========================================");
        System.out.println("TEST SUMMARY");
        System.out.println("===========================================");
        System.out.println("Total Tests: " + totalTests);
        System.out.println("Passed: " + passedTests);
        System.out.println("Failed: " + failedTests);
        System.out.println("Success Rate: " + 
            String.format("%.2f%%", (passedTests * 100.0 / totalTests)));
        System.out.println("===========================================");
        
        if (failedTests == 0) {
            System.out.println("\n✓ ALL TESTS PASSED!");
            System.out.println("The report generation and filtering functionality works correctly.");
            System.out.println("All filters (Status, Major, Company, Level, ClosingDate) are accurate.");
        } else {
            System.out.println("\n✗ SOME TESTS FAILED!");
            System.out.println("Please review the failures above.");
        }
    }
}
