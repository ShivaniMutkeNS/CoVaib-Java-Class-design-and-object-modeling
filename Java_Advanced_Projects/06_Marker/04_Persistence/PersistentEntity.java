// Example domain type that can be persisted
public class PersistentEntity implements Persistable {
    private final String id;
    private final String data;

    public PersistentEntity(String id, String data) {
        this.id = id;
        this.data = data;
    }

    public String getId() { return id; }
    public String getData() { return data; }

    @Override public String toString() { return id + ":" + data; }
}
