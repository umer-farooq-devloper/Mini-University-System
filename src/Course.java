import java.io.Serializable;

public class Course implements Serializable {
    private static final long serialVersionUID = 1L;
    private String courseCode;
    private String courseTitle;
    private int creditHours;
    private Instructor instructor;

    public Course(String courseCode, String courseTitle, int creditHours) {
        this.courseCode = courseCode;
        this.courseTitle = courseTitle;
        this.creditHours = creditHours;
        this.instructor = null;
    }

    public String getCourseCode() { return courseCode; }
    public String getCourseTitle() { return courseTitle; }
    public int getCreditHours() { return creditHours; }
    public Instructor getInstructor() { return instructor; }
    public void setInstructor(Instructor instructor) { this.instructor = instructor; }

    public void displayCourse() {
        String instName = (instructor != null) ? instructor.getName() : "Not Assigned";
        System.out.println("Code: " + courseCode + " | Title: " + courseTitle + 
                           " | Cr. Hours: " + creditHours + " | Instructor: " + instName);
    }
}