import java.io.*;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class Config implements Serializable, Cloneable {
    private static final long serialVersionUID = 1L;

    private String name;
    private Map<String, String> entries;

    public Config(String name, Map<String, String> entries) {
        this.name = name;
        this.entries = new HashMap<>(entries);
    }

    public String getName() { return name; }
    public Map<String, String> getEntries() { return Collections.unmodifiableMap(entries); }

    public void put(String k, String v) { entries.put(k, v); }

    @Override protected Config clone() throws CloneNotSupportedException {
        Config c = (Config) super.clone();
        c.entries = new HashMap<>(this.entries);
        return c;
    }

    public byte[] serialize() throws IOException {
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        try (ObjectOutputStream oos = new ObjectOutputStream(bos)) { oos.writeObject(this); }
        return bos.toByteArray();
    }

    public static Config deserialize(byte[] data) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new ByteArrayInputStream(data))) {
            return (Config) ois.readObject();
        }
    }

    @Override public String toString() { return name + " " + entries; }
}
