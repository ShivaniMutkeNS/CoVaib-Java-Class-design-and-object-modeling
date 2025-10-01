// Simulates a resource that must be closed in a finally block
public class DummyResource {
    private boolean open = false;
    private final String name;

    public DummyResource(String name) {
        this.name = name;
    }

    public void open() {
        if (open) throw new IllegalStateException("Already open");
        open = true;
        System.out.println(name + " opened");
    }

    public void use() {
        if (!open) throw new IllegalStateException("Not open");
        System.out.println(name + " using...");
    }

    public void close() {
        if (open) {
            open = false;
            System.out.println(name + " closed");
        }
    }
}
