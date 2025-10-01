public class LoggerDemo {
    public static void main(String[] args) {
        Logger log = Logger.getInstance();
        log.info("App started");
        log.error("Something went wrong (demo)");
    }
}
