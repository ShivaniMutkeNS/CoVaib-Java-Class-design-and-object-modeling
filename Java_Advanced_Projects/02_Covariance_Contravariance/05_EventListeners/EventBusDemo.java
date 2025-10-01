public class EventBusDemo {
    public static void main(String[] args) {
        EventBus bus = new EventBus();
        // Register contravariant listeners
        bus.on(ClickEvent.class, (BaseEvent e) -> System.out.println("Click: " + e.getMsg()));
        bus.on(KeyEvent.class, (BaseEvent e) -> System.out.println("Key  : " + e.getMsg()));

        bus.emit(new ClickEvent("button#ok"));
        bus.emit(new KeyEvent("ENTER"));
    }
}
