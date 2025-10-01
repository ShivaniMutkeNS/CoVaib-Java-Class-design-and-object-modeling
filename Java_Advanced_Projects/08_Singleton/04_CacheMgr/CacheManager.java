import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

// Double-checked locking Singleton Cache Manager
public final class CacheManager {
    private static volatile CacheManager INSTANCE;
    private final Map<String, String> cache = Collections.synchronizedMap(new HashMap<>());

    private CacheManager() {}

    public static CacheManager getInstance() {
        CacheManager local = INSTANCE;
        if (local == null) {
            synchronized (CacheManager.class) {
                local = INSTANCE;
                if (local == null) INSTANCE = local = new CacheManager();
            }
        }
        return local;
    }

    public void put(String k, String v) { cache.put(k, v); }
    public String get(String k) { return cache.get(k); }
    public int size() { return cache.size(); }
}
