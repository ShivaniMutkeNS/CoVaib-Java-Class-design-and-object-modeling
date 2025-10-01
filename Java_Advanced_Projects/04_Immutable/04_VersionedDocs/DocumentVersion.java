import java.time.Instant;
import java.util.Objects;

// Immutable document snapshot
public final class DocumentVersion {
    private final String id;
    private final int version;
    private final String content;
    private final Instant createdAt;

    public DocumentVersion(String id, int version, String content) {
        this.id = Objects.requireNonNull(id);
        this.version = version;
        this.content = Objects.requireNonNull(content);
        this.createdAt = Instant.now();
    }

    public String getId() { return id; }
    public int getVersion() { return version; }
    public String getContent() { return content; }
    public Instant getCreatedAt() { return createdAt; }

    @Override public String toString() {
        return id + "@v" + version + " (" + createdAt + ")";
    }
}
