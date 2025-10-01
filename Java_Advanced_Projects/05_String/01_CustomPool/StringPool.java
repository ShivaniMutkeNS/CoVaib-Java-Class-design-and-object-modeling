import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

// Simple custom string pool (demo; not production-ready)
public final class StringPool {
    private final Map<String, String> pool = Collections.synchronizedMap(new HashMap<>());

    public String intern(String s) {
        if (s == null) return null;
        String existing = pool.get(s);
        if (existing != null) return existing;
        pool.put(s, s);
        return s;
    }

    public int size() { return pool.size(); }
}
