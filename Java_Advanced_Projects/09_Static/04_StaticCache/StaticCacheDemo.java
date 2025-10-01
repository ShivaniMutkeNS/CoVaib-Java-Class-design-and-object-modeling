public class StaticCacheDemo {
    public static void main(String[] args) {
        StaticCache.put("k1", "v1");
        StaticCache.put("k2", "v2");
        System.out.println("size=" + StaticCache.size());
        System.out.println("k1=" + StaticCache.get("k1"));
    }
}
