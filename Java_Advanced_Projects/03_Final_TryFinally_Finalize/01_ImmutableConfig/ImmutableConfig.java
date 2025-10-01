import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

// Immutable configuration object using final fields and defensive copies
public final class ImmutableConfig {
    private final String appName;
    private final int maxConnections;
    private final Map<String, String> properties; // unmodifiable view

    public ImmutableConfig(String appName, int maxConnections, Map<String, String> properties) {
        this.appName = appName;
        this.maxConnections = maxConnections;
        // defensive copy + wrap unmodifiable
        this.properties = Collections.unmodifiableMap(new HashMap<>(properties));
    }

    public String getAppName() { return appName; }
    public int getMaxConnections() { return maxConnections; }
    public Map<String, String> getProperties() { return properties; }
}
