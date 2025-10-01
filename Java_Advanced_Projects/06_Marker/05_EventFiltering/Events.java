// Marker interfaces for events
interface CriticalEvent {}
interface InfoEvent {}

abstract class Event {
    private final String message;
    public Event(String message) { this.message = message; }
    public String getMessage() { return message; }
}

class SystemDownEvent extends Event implements CriticalEvent {
    public SystemDownEvent(String message) { super(message); }
}

class UserLoginEvent extends Event implements InfoEvent {
    public UserLoginEvent(String message) { super(message); }
}
