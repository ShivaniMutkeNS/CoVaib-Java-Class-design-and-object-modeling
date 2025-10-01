import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

// Thread-safe immutable catalog: each mutation returns a new instance
public final class ProductCatalog {
    private final Map<String, Product> bySku; // unmodifiable

    public ProductCatalog() {
        this.bySku = Collections.emptyMap();
    }

    private ProductCatalog(Map<String, Product> bySku) {
        this.bySku = Collections.unmodifiableMap(bySku);
    }

    public Product get(String sku) { return bySku.get(sku); }
    public Map<String, Product> view() { return bySku; }

    public ProductCatalog put(Product p) {
        Map<String, Product> copy = new HashMap<>(bySku);
        copy.put(p.getSku(), p);
        return new ProductCatalog(copy);
    }

    public ProductCatalog remove(String sku) {
        Map<String, Product> copy = new HashMap<>(bySku);
        copy.remove(sku);
        return new ProductCatalog(copy);
    }
}
