import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        UniversitySystem system = UniversitySystem.loadData();
        Scanner sc = new Scanner(System.in);
        
        while (true) {
            System.out.println("\n=== UNIVERSITY REGISTRATION SYSTEM ===");
            System.out.println("1. Add New Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Register Student in Course");
            System.out.println("4. Enter Assessment Marks");
            System.out.println("5. View Results Report");
            System.out.println("6. View Failed Students Report");
            System.out.println("7. Save and Exit");
            System.out.print("Option (1-7): ");
            
            int choice = sc.nextInt();
            sc.nextLine(); 
            
            switch (choice) {
                case 1:
                    System.out.print("ID: "); String id = sc.nextLine();
                    System.out.print("Name: "); String name = sc.nextLine();
                    System.out.print("Program: "); String prog = sc.nextLine();
                    System.out.print("Semester: "); int sem = sc.nextInt(); sc.nextLine();
                    System.out.print("Contact: "); String con = sc.nextLine();
                    system.addStudent(new Student(id, name, prog, sem, con));
                    break;
                case 2:
                    system.generateStudentList();
                    break;
                case 3:
                    System.out.print("Student ID: "); String sId = sc.nextLine();
                    system.generateCourseList();
                    System.out.print("Course Code: "); String cCode = sc.nextLine();
                    system.registerCourse(sId, cCode);
                    break;
                case 4:
                    System.out.print("Student ID: "); String stId = sc.nextLine();
                    System.out.print("Course Code: "); String coCode = sc.nextLine();
                    Registration reg = system.findRegistration(stId, coCode);
                    if (reg == null) {
                        System.out.println("Registration record nahi mila!");
                        break;
                    }
                    try {
                        System.out.print("Quiz Marks (0-10): "); reg.getResult().getQuiz().setMarks(sc.nextDouble());
                        System.out.print("Assignment Marks (0-15): "); reg.getResult().getAssignment().setMarks(sc.nextDouble());
                        System.out.print("Midterm Marks (0-30): "); reg.getResult().getMidterm().setMarks(sc.nextDouble());
                        System.out.print("Final Marks (0-45): "); reg.getResult().getFinalExam().setMarks(sc.nextDouble());
                        System.out.println("Marks entered successfully!");
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                case 5:
                    system.generateResultReport();
                    break;
                case 6:
                    system.generateFailedReport();
                    break;
                case 7:
                    system.saveData();
                    System.out.println("Exiting...");
                    sc.close();
                    System.exit(0);
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}