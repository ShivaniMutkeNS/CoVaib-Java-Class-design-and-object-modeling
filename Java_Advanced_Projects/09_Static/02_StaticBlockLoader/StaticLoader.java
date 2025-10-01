public class StaticLoader {
    public static final String CONFIG;
    public static final long STARTUP_TS;

    static {
        CONFIG = "loaded-from-static-block";
        STARTUP_TS = System.currentTimeMillis();
        System.out.println("StaticLoader initialized: CONFIG=" + CONFIG + ", ts=" + STARTUP_TS);
    }

    public static void touch() { /* trigger class load */ }
}
