import java.io.Serializable;

public class Result implements Serializable {
    private static final long serialVersionUID = 1L;
    private Quiz quiz = new Quiz();
    private Assignment assignment = new Assignment();
    private Exam midterm = new Exam(30);
    private Exam finalExam = new Exam(45);

    public Quiz getQuiz() { return quiz; }
    public Assignment getAssignment() { return assignment; }
    public Exam getMidterm() { return midterm; }
    public Exam getFinalExam() { return finalExam; }

    public double calculateTotal() {
        return quiz.getMarks() + assignment.getMarks() + midterm.getMarks() + finalExam.getMarks();
    }

    public String calculateGrade() {
        double total = calculateTotal();
        if (total >= 85) return "A";
        else if (total >= 75) return "B";
        else if (total >= 65) return "C";
        else if (total >= 50) return "D";
        else return "F";
    }
}