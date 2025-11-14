/**
 * Represents a student user in the internship placement system.
 * Extends the User class and includes student-specific information such as year of study and major.
 * Students can apply for internships and track their applications.
 * 
 * @author SCEC Group 2
 * @version 1.67👐
 */
public class Student extends User {
    private int yearOfStudy;
    private String major;

    /**
     * Default constructor for Student.
     */
    public Student() {
        super();
    }

    /**
     * Constructs a Student with specified details.
     * 
     * @param userID the student's unique identifier
     * @param name the student's name
     * @param password the student's password
     * @param yearOfStudy the student's year of study (1-4)
     * @param major the student's major field of study
     */
    public Student(String userID, String name, String password, int yearOfStudy, String major) {
        super(userID, name, password);
        this.yearOfStudy = yearOfStudy;
        this.major = major;
    }

    /**
     * Gets the student's year of study.
     * 
     * @return the year of study
     */
    public int getYearOfStudy() {
        return yearOfStudy;
    }

    /**
     * Sets the student's year of study.
     * 
     * @param yearOfStudy the year of study to set
     */
    public void setYearOfStudy(int yearOfStudy) {
        this.yearOfStudy = yearOfStudy;
    }

    /**
     * Gets the student's major.
     * 
     * @return the major field of study
     */
    public String getMajor() {
        return major;
    }

    /**
     * Sets the student's major.
     * 
     * @param major the major to set
     */
    public void setMajor(String major) {
        this.major = major;
    }
}
