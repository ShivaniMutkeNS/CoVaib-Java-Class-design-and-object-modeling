public class CacheManagerDemo {
    public static void main(String[] args) {
        CacheManager cm = CacheManager.getInstance();
        cm.put("user:1", "Alice");
        cm.put("user:2", "Bob");
        System.out.println("Cache size: " + cm.size());
        System.out.println("user:1 -> " + cm.get("user:1"));
    }
}
