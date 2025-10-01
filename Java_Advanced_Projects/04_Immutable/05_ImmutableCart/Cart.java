import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Immutable cart: operations return new instances
public final class Cart {
    private final List<CartItem> items; // unmodifiable

    public Cart() {
        this.items = Collections.emptyList();
    }

    private Cart(List<CartItem> items) {
        this.items = Collections.unmodifiableList(items);
    }

    public List<CartItem> getItems() { return items; }

    public int totalCents() {
        int sum = 0;
        for (CartItem i : items) sum += i.lineTotal();
        return sum;
    }

    public Cart add(CartItem item) {
        List<CartItem> copy = new ArrayList<>(items);
        copy.add(item);
        return new Cart(copy);
    }

    public Cart updateQty(String sku, int qty) {
        List<CartItem> copy = new ArrayList<>();
        for (CartItem i : items) {
            if (i.getSku().equals(sku)) copy.add(i.withQty(qty)); else copy.add(i);
        }
        return new Cart(copy);
    }

    public Cart remove(String sku) {
        List<CartItem> copy = new ArrayList<>();
        for (CartItem i : items) if (!i.getSku().equals(sku)) copy.add(i);
        return new Cart(copy);
    }

    @Override public String toString() { return "Cart(items=" + items.size() + ", total=$" + (totalCents()/100.0) + ")"; }
}
