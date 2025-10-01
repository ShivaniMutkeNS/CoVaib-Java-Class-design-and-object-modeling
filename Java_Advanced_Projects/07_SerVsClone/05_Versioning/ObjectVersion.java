import java.io.*;
import java.time.Instant;

// A serialized snapshot of an object at a point in time
public class ObjectVersion implements Serializable {
    private static final long serialVersionUID = 1L;
    private final int version;
    private final long createdAt;
    private final byte[] payload; // serialized form of the object

    public ObjectVersion(int version, Serializable obj) {
        this.version = version;
        this.createdAt = Instant.now().toEpochMilli();
        this.payload = serialize(obj);
    }

    public int getVersion() { return version; }
    public long getCreatedAt() { return createdAt; }

    public <T> T restore() {
        try (ObjectInputStream ois = new ObjectInputStream(new ByteArrayInputStream(payload))) {
            @SuppressWarnings("unchecked")
            T obj = (T) ois.readObject();
            return obj;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private static byte[] serialize(Serializable obj) {
        try {
            ByteArrayOutputStream bos = new ByteArrayOutputStream();
            try (ObjectOutputStream oos = new ObjectOutputStream(bos)) { oos.writeObject(obj); }
            return bos.toByteArray();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
