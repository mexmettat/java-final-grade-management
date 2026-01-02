import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * This class is my data model for representing students.
 * It keeps track of their personal info and the grades they get from courses.
 */
public class Student {
    private String fname; // Student first name 
    private String lname; // Student last name 
    private int idNo; // Unique student ID number 
    private Date bDay; // Birthday object 
    private Department myDept; // The department they belong to 
    private Map<Course, Double> gradesMap; // Store results for each course 
    private double overallGpa; // Calculated GPA value 

    /**
     * Creating a student with basic details.
     * @param fname First name string
     * @param lname Last name string
     * @param idNo Integer identification
     * @param bDay Date of birth
     * @param myDept Department object reference
     */
    public Student(String fname, String lname, int idNo, Date bDay, Department myDept) {
        this.fname = fname;
        this.lname = lname;
        this.idNo = idNo;
        this.bDay = bDay;
        this.myDept = myDept;
        this.gradesMap = new HashMap<>();
    }

    /**
     * I use this method to link a course with a grade value.
     * @param c The course object
     * @param g Numerical grade (like 4.0 for AA)
     */
    public void recordGrade(Course c, double g) {
        gradesMap.put(c, g);
    }

    /** @return Full name combined */
    public String showName() { 
        return fname + " " + lname; 
    }

    // Getters and setters for the logic
    public Map<Course, Double> getGradesMap() { 
        return gradesMap; 
    }

    public double getOverallGpa() { 
        return overallGpa; 
    }
    
    public void updateGpa(double val) { 
        this.overallGpa = val; 
    }

    public int getIdNo() { return idNo; }
    public Date getBDay() { return bDay; }
    public Department getMyDept() { return myDept; }
}