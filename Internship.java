//for handling internships onlyo obv

import java.time.LocalDate;

public class Internship {
    private String internshipID;
    private String title;
    private String description;
    private String level;
    private String preferredMajor;
    private LocalDate openingDate;
    private LocalDate closingDate;
    private String status;
    private String companyName;
    private String companyRepID;
    private int slots;
    private int filledSlots;
    private boolean isVisible;

    public Internship() {
        this.status = "Pending";
        this.isVisible = true;
        this.filledSlots = 0;
    }

    public Internship(String internshipID, String title, String description, String level,
            String preferredMajor, LocalDate openingDate, LocalDate closingDate,
            String companyName, String companyRepID, int slots) {
        this.internshipID = internshipID;
        this.title = title;
        this.description = description;
        this.level = level;
        this.preferredMajor = preferredMajor;
        this.openingDate = openingDate;
        this.closingDate = closingDate;
        this.status = "Pending";
        this.companyName = companyName;
        this.companyRepID = companyRepID;
        this.slots = slots;
        this.filledSlots = 0;
        this.isVisible = true;
    }

    public String getInternshipID() {
        return internshipID;
    }

    public void setInternshipID(String internshipID) {
        this.internshipID = internshipID;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public String getPreferredMajor() {
        return preferredMajor;
    }

    public void setPreferredMajor(String preferredMajor) {
        this.preferredMajor = preferredMajor;
    }

    public LocalDate getOpeningDate() {
        return openingDate;
    }

    public void setOpeningDate(LocalDate openingDate) {
        this.openingDate = openingDate;
    }

    public LocalDate getClosingDate() {
        return closingDate;
    }

    public void setClosingDate(LocalDate closingDate) {
        this.closingDate = closingDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getCompanyRepID() {
        return companyRepID;
    }

    public void setCompanyRepID(String companyRepID) {
        this.companyRepID = companyRepID;
    }

    public int getSlots() {
        return slots;
    }

    public void setSlots(int slots) {
        this.slots = slots;
    }

    public int getFilledSlots() {
        return filledSlots;
    }

    public void setFilledSlots(int filledSlots) {
        this.filledSlots = filledSlots;
    }

    public boolean isVisible() {
        return isVisible;
    }

    public void setVisible(boolean visible) {
        isVisible = visible;
    }

    @Override
    public String toString() {
        return "ID: " + internshipID +
                " | Title: " + title +
                " | Company: " + companyName +
                " | Level: " + level +
                " | Major: " + preferredMajor +
                " | Slots: " + filledSlots + "/" + slots +
                " | Status: " + status;
    }
}
