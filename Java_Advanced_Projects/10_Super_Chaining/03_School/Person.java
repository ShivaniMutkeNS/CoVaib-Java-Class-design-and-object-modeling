public class Person {
    protected String name;

    public Person() {
        this("Unknown");
    }

    public Person(String name) {
        this.name = name;
    }

    @Override public String toString() { return "Person{" + name + '}'; }
}
