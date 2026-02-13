# Test Case 24: Generate and Filter Internship Opportunities

## Overview
This test case validates the report generation and filtering functionality for internship opportunities in the SC2002 Assignment system.

## Test Objectives
- Verify accurate report generation with various filters
- Test filtering by placement status, major, company, level, and closing date
- Ensure reports are complete and filtering works as expected
- Validate edge cases and error handling

## Filters Tested

### 1. Placement Status (Internship Status)
- Pending
- Approved
- Rejected
- Filled

### 2. Major (Preferred Major)
- Computer Science
- Data Science & AI
- Computer Engineering
- Other majors as available

### 3. Company Name
- Multiple companies with different internship offerings
- Case-insensitive matching

### 4. Level
- Basic
- Intermediate
- Advanced

### 5. Closing Date
- Specific date filtering (YYYY-MM-DD format)
- Invalid date handling

### 6. All (No Filter)
- Returns all internships
- Verifies sorting by title

## How to Run the Test

### Compile the Test
```bash
javac TestCase24.java
```

### Run the Test
```bash
java TestCase24
```

## Test Coverage

The test suite includes:

1. **Basic Filtering Tests** (6 tests)
   - Filter by Status
   - Filter by Major
   - Filter by Company
   - Filter by Level
   - Filter by Closing Date
   - Filter All

2. **Edge Case Tests** (4 tests)
   - Empty result sets
   - Case-insensitive filtering
   - Invalid date format handling
   - Multiple results validation

## Expected Output

When all tests pass, you should see:

```
===========================================
TEST SUMMARY
===========================================
Total Tests: 41
Passed: 41
Failed: 0
Success Rate: 100.00%
===========================================

✓ ALL TESTS PASSED!
The report generation and filtering functionality works correctly.
All filters (Status, Major, Company, Level, ClosingDate) are accurate.
```

## Test Data

The test creates 6 sample internship opportunities with diverse attributes:

1. **Software Engineer Intern** (TechCorp Singapore, Intermediate, Computer Science, Approved)
2. **Data Analyst Intern** (DataInsights Ltd, Basic, Data Science & AI, Pending)
3. **AI Research Intern** (TechCorp Singapore, Advanced, Data Science & AI, Filled)
4. **Network Engineer Intern** (NetSolutions Inc, Intermediate, Computer Engineering, Rejected)
5. **Mobile App Developer** (AppDev Studio, Basic, Computer Science, Approved)
6. **Backend Developer** (TechCorp Singapore, Advanced, Computer Science, Pending)

## Integration with Main System

The filtering functionality is accessible through the Career Center Staff menu:
1. Login as Career Center Staff
2. Select option (4) "Generate Reports"
3. Choose filter type:
   - (1) Filter by Status
   - (2) Filter by Major
   - (3) Filter by Company
   - (4) Filter by Level
   - (5) Filter by Closing Date
   - (6) View All

## Failure Indicators

The test will fail if:
- Reports return incorrect number of internships
- Filtering does not match specified criteria
- Results contain internships that don't match filter
- Case-insensitive matching doesn't work
- Results are not sorted properly
- Exception handling for invalid inputs fails

## Files Modified

1. **CCStaffController.java** - Added Company filter case
2. **CCStaffUI.java** - Added Company filter option in menu
3. **TestCase24.java** - Comprehensive test suite (new file)
4. **.gitignore** - Added *.class to ignore compiled files

## Success Criteria

✓ All 41 automated tests pass
✓ Reports are accurate and complete
✓ All filter types work correctly
✓ Case-insensitive filtering functions properly
✓ Edge cases are handled gracefully
✓ Results are consistently sorted
