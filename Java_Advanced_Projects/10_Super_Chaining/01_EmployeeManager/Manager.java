public class Manager extends Employee {
    private String dept;

    public Manager() {
        this("Unknown", 0, "General");
    }

    public Manager(String name, int id, String dept) {
        super(name, id); // call to super constructor
        this.dept = dept;
    }

    @Override public String toString() { return "Manager{" + name + ", id=" + id + ", dept=" + dept + '}'; }
}
