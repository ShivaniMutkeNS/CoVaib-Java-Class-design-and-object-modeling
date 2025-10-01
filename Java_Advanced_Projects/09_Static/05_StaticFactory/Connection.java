public class Connection {
    private final String host;
    private final int port;

    private Connection(String host, int port) {
        this.host = host; this.port = port;
    }

    // Static factory methods
    public static Connection localDefault() { return new Connection("localhost", 8080); }
    public static Connection ofHost(String host) { return new Connection(host, 8080); }
    public static Connection of(String host, int port) { return new Connection(host, port); }

    @Override public String toString() { return host + ":" + port; }
}
