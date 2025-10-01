import java.io.Serializable;

public class CacheItem implements Serializable, Cloneable {
    private static final long serialVersionUID = 1L;
    private String key;
    private String value;

    public CacheItem(String key, String value) {
        this.key = key; this.value = value;
    }

    public String getKey() { return key; }
    public String getValue() { return value; }
    public void setValue(String v) { this.value = v; }

    @Override protected CacheItem clone() throws CloneNotSupportedException {
        return (CacheItem) super.clone();
    }

    @Override public String toString() { return key + "=" + value; }
}
