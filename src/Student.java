public class Student extends Person {
    private static final long serialVersionUID = 1L;
    private String studentId;
    private String program;
    private int semester;

    public Student(String studentId, String name, String program, int semester, String contactNumber) {
        super(name, contactNumber);
        this.studentId = studentId;
        this.program = program;
        this.semester = semester;
    }

    public String getStudentId() { return studentId; }
    public String getProgram() { return program; }
    public void setProgram(String program) { this.program = program; }
    public int getSemester() { return semester; }
    public void setSemester(int semester) { this.semester = semester; }

    @Override
    public void displayDetails() {
        System.out.println("ID: " + studentId + " | Name: " + getName() + 
                           " | Program: " + program + " | Semester: " + semester + 
                           " | Contact: " + getContactNumber());
    }
}