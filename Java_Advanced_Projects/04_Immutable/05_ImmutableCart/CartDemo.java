public class CartDemo {
    public static void main(String[] args) {
        Cart c0 = new Cart();
        Cart c1 = c0.add(new CartItem("S1", "USB Cable", 599, 2));
        Cart c2 = c1.add(new CartItem("S2", "Charger", 1999, 1));
        Cart c3 = c2.updateQty("S1", 3);
        Cart c4 = c3.remove("S2");

        System.out.println(c0);
        System.out.println(c1);
        System.out.println(c2);
        System.out.println(c3);
        System.out.println(c4);

        // Prove immutability
        try {
            c4.getItems().add(new CartItem("X","Hack",1,1));
        } catch (UnsupportedOperationException e) {
            System.out.println("Items immutable: " + e.getClass().getSimpleName());
        }
    }
}
