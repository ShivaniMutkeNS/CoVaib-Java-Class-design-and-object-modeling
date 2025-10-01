import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

// Base event types
class BaseEvent { private final String msg; public BaseEvent(String m){this.msg=m;} public String getMsg(){return msg;} }
class ClickEvent extends BaseEvent { public ClickEvent(String m){super(m);} }
class KeyEvent extends BaseEvent { public KeyEvent(String m){super(m);} }

// EventBus using contravariant Consumers: Consumer<? super ClickEvent>
public class EventBus {
    private final Map<Class<?>, List<Consumer<? super BaseEvent>>> listeners = new HashMap<>();

    public <E extends BaseEvent> void on(Class<E> type, Consumer<? super E> listener) {
        // store as Consumer<? super BaseEvent> safely via raw capture
        @SuppressWarnings("unchecked")
        Consumer<? super BaseEvent> l = (Consumer<? super BaseEvent>) listener;
        listeners.computeIfAbsent(type, k -> new ArrayList<>()).add(l);
    }

    public void emit(BaseEvent e) {
        Class<?> type = e.getClass();
        List<Consumer<? super BaseEvent>> ls = listeners.get(type);
        if (ls != null) for (Consumer<? super BaseEvent> l : ls) l.accept(e);
    }
}
