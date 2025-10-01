import java.security.SecureRandom;
import java.util.Base64;

// Immutable token with final fields
public final class SecureToken {
    private static final SecureRandom RNG = new SecureRandom();
    private final String id;         // immutable id
    private final String value;      // immutable token value
    private final long createdAt;    // epoch millis

    public SecureToken(String id, int bytes) {
        if (id == null || id.isEmpty()) throw new IllegalArgumentException("id required");
        if (bytes <= 0 || bytes > 64) throw new IllegalArgumentException("bytes must be 1..64");
        this.id = id;
        this.value = generate(bytes);
        this.createdAt = System.currentTimeMillis();
    }

    private String generate(int bytes) {
        byte[] buf = new byte[bytes];
        RNG.nextBytes(buf);
        return Base64.getUrlEncoder().withoutPadding().encodeToString(buf);
    }

    public String getId() { return id; }
    public String getValue() { return value; }
    public long getCreatedAt() { return createdAt; }

    @Override
    public String toString() {
        return "SecureToken{" +
                "id='" + id + '\'' +
                ", createdAt=" + createdAt +
                '}';
    }
}
