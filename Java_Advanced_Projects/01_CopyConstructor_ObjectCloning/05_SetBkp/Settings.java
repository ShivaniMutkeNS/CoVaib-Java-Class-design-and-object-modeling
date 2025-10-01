import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class Settings implements Cloneable {
    private final Map<String, String> values;

    public Settings() {
        this.values = new HashMap<>();
    }

    // Copy constructor (deep copy)
    public Settings(Settings other) {
        this.values = new HashMap<>(other.values);
    }

    public void put(String k, String v) { values.put(k, v); }
    public String get(String k) { return values.get(k); }
    public Map<String, String> view() { return Collections.unmodifiableMap(values); }

    @Override
    protected Settings clone() throws CloneNotSupportedException {
        Settings s = (Settings) super.clone();
        // deep copy map
        return new Settings(this);
    }

    @Override public String toString() { return values.toString(); }
}
