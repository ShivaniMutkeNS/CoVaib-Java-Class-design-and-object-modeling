public class GlobalCounter {
    private static int count = 0;

    public GlobalCounter() { count++; }

    public static int getCount() { return count; }
}
