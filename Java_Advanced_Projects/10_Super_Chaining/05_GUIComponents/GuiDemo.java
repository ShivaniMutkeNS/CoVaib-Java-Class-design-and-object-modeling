public class GuiDemo {
    public static void main(String[] args) {
        UIComponent base = new UIComponent();
        Button b1 = new Button();
        Button b2 = new Button("submit", "Submit", 10, 20, 140, 40);
        System.out.println(base);
        System.out.println(b1);
        System.out.println(b2);
    }
}
