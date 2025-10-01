public class Employee {
    protected String name;
    protected int id;

    public Employee() {
        this("Unknown", 0);
    }

    public Employee(String name, int id) {
        this.name = name;
        this.id = id;
    }

    @Override public String toString() { return "Employee{" + name + ", id=" + id + '}'; }
}
