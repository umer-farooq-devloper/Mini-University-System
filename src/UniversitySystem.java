import java.io.*;
import java.util.ArrayList;

public class UniversitySystem implements Serializable {
    private static final long serialVersionUID = 1L;
    private ArrayList<Student> students = new ArrayList<>();
    private ArrayList<Course> courses = new ArrayList<>();
    private ArrayList<Registration> registrations = new ArrayList<>();

    private static final String FILE_NAME = "university_data.dat";

    public static UniversitySystem loadData() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            return (UniversitySystem) ois.readObject();
        } catch (Exception e) {
            UniversitySystem sys = new UniversitySystem();
            sys.addMockData();
            return sys;
        }
    }

    public void saveData() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(this);
            System.out.println("--> Data successfully saved!");
        } catch (IOException e) {
            System.out.println("--> Error saving data: " + e.getMessage());
        }
    }

    private void addMockData() {
        students.add(new Student("S001", "Ali Khan", "BS(CS)", 3, "03001234567"));
        students.add(new Student("S002", "Zainab Ahmed", "BS(CS)", 3, "03112233445"));
        students.add(new Student("S003", "Bilal Mustafa", "BS(CS)", 2, "03215556667"));
        students.add(new Student("S004", "Sana Yousuf", "BS(SE)", 4, "03337778889"));
        students.add(new Student("S005", "Hamza Tariq", "BS(CS)", 1, "03459990001"));

        courses.add(new Course("CS201", "OOP", 4));
        courses.add(new Course("CS101", "Programming Fundamentals", 4));
        courses.add(new Course("CS302", "Data Structures", 3));
    }

    public void addStudent(Student s) {
        students.add(s);
        System.out.println("Student added successfully!");
    }

    public Student findStudent(String id) {
        for (Student s : students) {
            if (s.getStudentId().equalsIgnoreCase(id)) return s;
        }
        return null;
    }

    public void registerCourse(String studentId, String courseCode) {
        Student s = findStudent(studentId);
        Course c = null;
        for (Course crs : courses) {
            if (crs.getCourseCode().equalsIgnoreCase(courseCode)) c = crs;
        }

        if (s == null || c == null) {
            System.out.println("Error: Student ya Course nahi mila!");
            return;
        }

        for (Registration r : registrations) {
            if (r.getStudent().getStudentId().equalsIgnoreCase(studentId) && 
                r.getCourse().getCourseCode().equalsIgnoreCase(courseCode)) {
                System.out.println("Error: Duplicate Registration allowed nahi hai!");
                return;
            }
        }

        registrations.add(new Registration(s, c));
        System.out.println("Registration successful!");
    }

    public Registration findRegistration(String studentId, String courseCode) {
        for (Registration r : registrations) {
            if (r.getStudent().getStudentId().equalsIgnoreCase(studentId) && 
                r.getCourse().getCourseCode().equalsIgnoreCase(courseCode)) {
                return r;
            }
        }
        return null;
    }

    public void generateStudentList() {
        System.out.println("\n--- ALL STUDENTS ---");
        for (Student s : students) s.displayDetails();
    }

    public void generateCourseList() {
        System.out.println("\n--- ALL COURSES ---");
        for (Course c : courses) c.displayCourse();
    }

    public void generateResultReport() {
        System.out.println("\n--- RESULT REPORT ---");
        for (Registration r : registrations) {
            System.out.println("Student: " + r.getStudent().getName() + " | Course: " + r.getCourse().getCourseTitle() +
                               " | Total: " + r.getResult().calculateTotal() + " | Grade: " + r.getResult().calculateGrade());
        }
    }

    public void generateFailedReport() {
        System.out.println("\n--- FAILED STUDENTS REPORT ---");
        for (Registration r : registrations) {
            if (r.getResult().calculateGrade().equals("F")) {
                System.out.println(r.getStudent().getName() + " failed in " + r.getCourse().getCourseTitle());
            }
        }
    }
}