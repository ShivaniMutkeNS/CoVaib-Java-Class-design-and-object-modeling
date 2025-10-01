public class Button extends UIComponent {
    private String label;

    public Button() {
        this("btn", "Click Me"); // chain
    }

    public Button(String id, String label) {
        this(id, label, 0, 0, 120, 35); // chain to full
    }

    public Button(String id, String label, int x, int y, int w, int h) {
        super(id, x, y, w, h); // call to super
        this.label = label;
    }

    @Override public String toString() { return super.toString() + " label='" + label + "'"; }
}
