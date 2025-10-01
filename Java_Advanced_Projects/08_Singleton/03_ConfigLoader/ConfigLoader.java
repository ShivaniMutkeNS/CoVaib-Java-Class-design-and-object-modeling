import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

// Eager Singleton for configuration loading
public final class ConfigLoader {
    private static final ConfigLoader INSTANCE = new ConfigLoader();
    private final Map<String, String> config;

    private ConfigLoader() {
        Map<String, String> m = new HashMap<>();
        m.put("env", "prod");
        m.put("region", "ap-south-1");
        config = Collections.unmodifiableMap(m);
    }

    public static ConfigLoader getInstance() { return INSTANCE; }

    public String get(String key) { return config.get(key); }
    public Map<String,String> view() { return config; }
}
