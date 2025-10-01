// Base GUI component with constructor chaining
public class UIComponent {
    protected int x, y, width, height;
    protected String id;

    public UIComponent() {
        this("comp", 0, 0, 100, 30); // chain to full constructor
    }

    public UIComponent(String id) {
        this(id, 0, 0, 100, 30); // chain with defaults
    }

    public UIComponent(String id, int x, int y, int width, int height) {
        this.id = id; this.x = x; this.y = y; this.width = width; this.height = height;
    }

    @Override public String toString() {
        return id + "[" + x + "," + y + "," + width + "x" + height + "]";
    }
}
