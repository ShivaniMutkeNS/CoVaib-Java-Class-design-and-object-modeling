import java.util.HashMap;
import java.util.Map;

// Simple in-memory repository that only accepts Persistable
public class SimpleRepo {
    private final Map<String, Persistable> db = new HashMap<>();

    public void save(Persistable p) {
        if (!(p instanceof PersistentEntity)) {
            throw new IllegalArgumentException("Unsupported persistable type: " + p.getClass().getName());
        }
        PersistentEntity e = (PersistentEntity) p;
        db.put(e.getId(), e);
        System.out.println("Saved: " + e);
    }

    public Persistable find(String id) { return db.get(id); }
}
