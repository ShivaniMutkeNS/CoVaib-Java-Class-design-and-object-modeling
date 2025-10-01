public class StringPoolDemo {
    public static void main(String[] args) {
        StringPool pool = new StringPool();
        String a1 = pool.intern(new String("hello"));
        String a2 = pool.intern(new String("hello"));
        String b1 = pool.intern("world");
        String b2 = pool.intern("world");

        System.out.println("a1 == a2: " + (a1 == a2));
        System.out.println("b1 == b2: " + (b1 == b2));
        System.out.println("pool size: " + pool.size());
    }
}
