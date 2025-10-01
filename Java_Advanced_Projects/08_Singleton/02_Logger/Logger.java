// Thread-safe lazy Logger Singleton
public final class Logger {
    private static volatile Logger INSTANCE;
    private Logger() {}

    public static Logger getInstance() {
        Logger local = INSTANCE;
        if (local == null) {
            synchronized (Logger.class) {
                local = INSTANCE;
                if (local == null) INSTANCE = local = new Logger();
            }
        }
        return local;
    }

    public synchronized void info(String msg) { System.out.println("[INFO] " + msg); }
    public synchronized void error(String msg) { System.err.println("[ERROR] " + msg); }
}
