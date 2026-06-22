import java.io.Serializable;

public class Registration implements Serializable {
    private static final long serialVersionUID = 1L;
    private Student student;
    private Course course;
    private Result result;

    public Registration(Student student, Course course) {
        this.student = student;
        this.course = course;
        this.result = new Result();
    }

    public Student getStudent() { return student; }
    public Course getCourse() { return course; }
    public Result getResult() { return result; }
}