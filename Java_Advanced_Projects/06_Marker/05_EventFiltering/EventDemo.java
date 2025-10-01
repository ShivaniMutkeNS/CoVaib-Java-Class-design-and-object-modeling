public class EventDemo {
    public static void main(String[] args) {
        EventFilter f = new EventFilter();
        f.handle(new SystemDownEvent("Database unreachable"));
        f.handle(new UserLoginEvent("User bob logged in"));
        f.handle(new Event("Generic message") {});
    }
}
