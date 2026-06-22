public class Instructor extends Person {
    private static final long serialVersionUID = 1L;

    public Instructor(String name, String contactNumber) {
        super(name, contactNumber);
    }

    @Override
    public void displayDetails() {
        System.out.println("Instructor: " + getName() + " | Contact: " + getContactNumber());
    }
}