import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public final class AppConfig {
    private final String name;
    private final Map<String, String> entries; // unmodifiable

    public AppConfig(String name, Map<String, String> entries) {
        this.name = Objects.requireNonNull(name);
        this.entries = Collections.unmodifiableMap(new HashMap<>(entries));
    }

    public String getName() { return name; }
    public Map<String, String> getEntries() { return entries; }

    public String get(String key) { return entries.get(key); }

    public AppConfig withEntry(String key, String value) {
        Map<String, String> copy = new HashMap<>(entries);
        copy.put(key, value);
        return new AppConfig(name, copy);
    }

    public AppConfig without(String key) {
        Map<String, String> copy = new HashMap<>(entries);
        copy.remove(key);
        return new AppConfig(name, copy);
    }

    @Override public String toString() { return name + " " + entries; }
}
