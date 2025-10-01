public class StaticLoaderDemo {
    public static void main(String[] args) {
        // First touch triggers static block execution
        StaticLoader.touch();
        // Access static fields
        System.out.println("CONFIG=" + StaticLoader.CONFIG);
        System.out.println("STARTUP_TS=" + StaticLoader.STARTUP_TS);
    }
}
