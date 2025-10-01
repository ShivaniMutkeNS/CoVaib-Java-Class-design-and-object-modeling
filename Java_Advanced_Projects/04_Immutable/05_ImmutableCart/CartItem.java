import java.util.Objects;

public final class CartItem {
    private final String sku;
    private final String name;
    private final int priceCents;
    private final int qty;

    public CartItem(String sku, String name, int priceCents, int qty) {
        this.sku = Objects.requireNonNull(sku);
        this.name = Objects.requireNonNull(name);
        if (priceCents < 0) throw new IllegalArgumentException("price >= 0");
        if (qty <= 0) throw new IllegalArgumentException("qty > 0");
        this.priceCents = priceCents;
        this.qty = qty;
    }

    public String getSku() { return sku; }
    public String getName() { return name; }
    public int getPriceCents() { return priceCents; }
    public int getQty() { return qty; }

    public int lineTotal() { return priceCents * qty; }

    public CartItem withQty(int newQty) { return new CartItem(sku, name, priceCents, newQty); }

    @Override public String toString() { return sku+" x"+qty+" @ $"+(priceCents/100.0); }
}
