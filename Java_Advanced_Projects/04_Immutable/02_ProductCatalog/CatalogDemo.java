public class CatalogDemo {
    public static void main(String[] args) {
        ProductCatalog c0 = new ProductCatalog();
        ProductCatalog c1 = c0.put(new Product("SKU1", "Mouse", 1999));
        ProductCatalog c2 = c1.put(new Product("SKU2", "Keyboard", 4999));
        ProductCatalog c3 = c2.remove("SKU1");

        System.out.println("c0 size: " + c0.view().size());
        System.out.println("c1 size: " + c1.view().size());
        System.out.println("c2 size: " + c2.view().size());
        System.out.println("c3 size: " + c3.view().size());
        System.out.println("c2 SKU2: " + c2.get("SKU2"));

        // Prove immutability of view
        try {
            c2.view().put("X", new Product("X","Hack",1));
        } catch (UnsupportedOperationException e) {
            System.out.println("Catalog view immutable: " + e.getClass().getSimpleName());
        }
    }
}
