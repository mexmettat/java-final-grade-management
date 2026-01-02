import java.util.Date;

/**
 * This class is designed to store the general information about the department.
 * It includes the name, web address, and the date it was founded.
 */
public class Department {
    private String deptName; // The official name of the department
    private String webUrl;   // Department's website address
    private Date foundDate;  // When the department was established

    /**
     * Constructor to initialize department details.
     * @param deptName Name of the department
     * @param webUrl Official website
     * @param foundDate Date of establishment
     */
    public Department(String deptName, String webUrl, Date foundDate) {
        this.deptName = deptName;
        this.webUrl = webUrl;
        this.foundDate = foundDate;
    }

    //getters and setters for department fields
    public String getDeptName() {
        return deptName;
    }

    public void setDeptName(String deptName) {
        this.deptName = deptName;
    }

    public String getWebUrl() {
        return webUrl;
    }

    public void setWebUrl(String webUrl) {
        this.webUrl = webUrl;
    }

    public Date getFoundDate() {
        return foundDate;
    }

    public void setFoundDate(Date foundDate) {
        this.foundDate = foundDate;
    }
}