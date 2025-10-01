import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public final class StaticCache {
    private static final Map<String, String> CACHE = Collections.synchronizedMap(new HashMap<>());
    private StaticCache() {}

    public static void put(String k, String v) { CACHE.put(k, v); }
    public static String get(String k) { return CACHE.get(k); }
    public static int size() { return CACHE.size(); }
}
