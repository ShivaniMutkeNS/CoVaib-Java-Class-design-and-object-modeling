import java.util.ArrayDeque;
import java.util.Deque;

// Thread-safe Singleton DB connection pool (simulated)
public final class DbPool {
    private static volatile DbPool INSTANCE;

    private final Deque<String> pool = new ArrayDeque<>();

    private DbPool() {
        // preload 3 fake connections
        pool.push("conn-1");
        pool.push("conn-2");
        pool.push("conn-3");
    }

    public static DbPool getInstance() {
        DbPool local = INSTANCE;
        if (local == null) {
            synchronized (DbPool.class) {
                local = INSTANCE;
                if (local == null) INSTANCE = local = new DbPool();
            }
        }
        return local;
    }

    public synchronized String acquire() {
        return pool.isEmpty() ? null : pool.pop();
    }

    public synchronized void release(String conn) {
        if (conn != null) pool.push(conn);
    }

    public synchronized int size() { return pool.size(); }
}
