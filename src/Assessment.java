import java.io.Serializable;

public abstract class Assessment implements Serializable {
    private static final long serialVersionUID = 1L;
    private double marks;
    private double maxMarks;

    public Assessment(double maxMarks) {
        this.maxMarks = maxMarks;
        this.marks = 0;
    }

    public double getMarks() { return marks; }
    
    public void setMarks(double marks) throws IllegalArgumentException {
        if (marks < 0 || marks > maxMarks) {
            throw new IllegalArgumentException("Marks limit se bahar hain! (0 se " + maxMarks + ")");
        }
        this.marks = marks;
    }

    public double getMaxMarks() { return maxMarks; }
}