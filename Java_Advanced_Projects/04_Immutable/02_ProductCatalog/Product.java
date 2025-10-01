import java.util.Objects;

public final class Product {
    private final String sku;
    private final String name;
    private final int priceCents;

    public Product(String sku, String name, int priceCents) {
        this.sku = Objects.requireNonNull(sku);
        this.name = Objects.requireNonNull(name);
        if (priceCents < 0) throw new IllegalArgumentException("price >= 0");
        this.priceCents = priceCents;
    }

    public String getSku() { return sku; }
    public String getName() { return name; }
    public int getPriceCents() { return priceCents; }

    @Override public String toString() { return sku+":"+name+" $"+(priceCents/100.0); }
}
