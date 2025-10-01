public class Student extends Person {
    private int grade;

    public Student() {
        this("Unknown", 1); // chain to own constructor
    }

    public Student(String name, int grade) {
        super(name); // chain to parent
        this.grade = grade;
    }

    @Override public String toString() { return "Student{" + name + ", grade=" + grade + '}'; }
}
