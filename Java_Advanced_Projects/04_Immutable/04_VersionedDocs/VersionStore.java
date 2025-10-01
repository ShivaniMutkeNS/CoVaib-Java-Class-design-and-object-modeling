import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Immutable store of document versions
public final class VersionStore {
    private final Map<String, List<DocumentVersion>> store; // unmodifiable map + lists

    public VersionStore() {
        this.store = Collections.emptyMap();
    }

    private VersionStore(Map<String, List<DocumentVersion>> store) {
        // wrap inner lists as unmodifiable
        Map<String, List<DocumentVersion>> wrapped = new HashMap<>();
        for (Map.Entry<String, List<DocumentVersion>> e : store.entrySet()) {
            wrapped.put(e.getKey(), Collections.unmodifiableList(e.getValue()));
        }
        this.store = Collections.unmodifiableMap(wrapped);
    }

    public List<DocumentVersion> versions(String id) {
        return store.getOrDefault(id, Collections.emptyList());
    }

    public VersionStore add(DocumentVersion v) {
        Map<String, List<DocumentVersion>> copy = new HashMap<>();
        // deep copy lists
        for (Map.Entry<String, List<DocumentVersion>> e : store.entrySet()) {
            copy.put(e.getKey(), new ArrayList<>(e.getValue()));
        }
        List<DocumentVersion> list = copy.computeIfAbsent(v.getId(), k -> new ArrayList<>());
        list.add(v);
        return new VersionStore(copy);
    }
}
