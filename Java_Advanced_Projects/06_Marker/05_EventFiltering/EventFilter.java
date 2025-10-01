public class EventFilter {
    public void handle(Event e) {
        if (e instanceof CriticalEvent) {
            System.out.println("[CRITICAL] " + e.getMessage());
            // escalate, alert, etc.
        } else if (e instanceof InfoEvent) {
            System.out.println("[INFO] " + e.getMessage());
        } else {
            System.out.println("[UNKNOWN] " + e.getMessage());
        }
    }
}
