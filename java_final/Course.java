/**
 * I created this class to hold the basic details of each lesson.
 * It stores the title, the unique code, and the ECTS value needed for calculation.
 */
public class Course {
    private String lessonTitle; // Course name 
    private String lessonCode;  // Course code like CE445 
    private int creditValue;    // ECTS value of the course 

    /**
     * Constructor to set up the course details quickly.
     * @param lessonTitle Name of the lesson
     * @param lessonCode Code of the lesson
     * @param creditValue AKTS / ECTS points
     */
    public Course(String lessonTitle, String lessonCode, int creditValue) {
        this.lessonTitle = lessonTitle;
        this.lessonCode = lessonCode;
        this.creditValue = creditValue;
    }

    // Standard methods to access the data fields
    public String getLessonTitle() { 
        return lessonTitle; 
    }

    public void setLessonTitle(String lessonTitle) {
        this.lessonTitle = lessonTitle;
    }

    public String getLessonCode() {
        return lessonCode;
    }

    public void setLessonCode(String lessonCode) {
        this.lessonCode = lessonCode;
    }
    
    public int getCreditValue() { 
        return creditValue; 
    }

    public void setCreditValue(int creditValue) {
        this.creditValue = creditValue;
    }
}